
package pawspace;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

public class TesUpload extends JFrame {

    private final JTextField txtNama;
    private final JTextField txtJenis;
    private final JTextArea txtDeskripsi;

    private final JLabel lblFoto;

    private byte[] fotoBytes;
    private String namaFile;

    public TesUpload() {

        setTitle("PawSpace - Uji Input Data");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        JLabel judul = new JLabel(
                "PAWSPACE - FORM DATA HEWAN",
                SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setBorder(BorderFactory.createEmptyBorder(
                20, 10, 10, 10
        ));

        add(judul, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 1, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(
                10, 25, 10, 25
        ));

        txtNama = new JTextField();
        txtJenis = new JTextField();

        txtDeskripsi = new JTextArea(5, 20);
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);

        lblFoto = new JLabel(
                "Belum ada foto dipilih",
                SwingConstants.CENTER
        );

        lblFoto.setPreferredSize(new Dimension(250, 180));
        lblFoto.setBorder(BorderFactory.createEtchedBorder());

        JButton btnPilihFoto = new JButton("Pilih Foto");
        JButton btnSimpan = new JButton("Simpan Data");

        formPanel.add(new JLabel("Nama Hewan"));
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Jenis Hewan"));
        formPanel.add(txtJenis);

        formPanel.add(new JLabel("Deskripsi"));
        formPanel.add(new JScrollPane(txtDeskripsi));

        formPanel.add(new JLabel("Foto Hewan"));
        formPanel.add(lblFoto);
        formPanel.add(btnPilihFoto);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnSimpan);

        add(formPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        btnPilihFoto.addActionListener(e -> pilihFoto());
        btnSimpan.addActionListener(e -> simpanData());
    }

    private void pilihFoto() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Pilih Foto Hewan");

        FileNameExtensionFilter filter =
                new FileNameExtensionFilter(
                        "File Gambar (JPG, JPEG, PNG)",
                        "jpg", "jpeg", "png"
                );

        chooser.setFileFilter(filter);

        int hasil = chooser.showOpenDialog(this);

        if (hasil == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try {

                fotoBytes = Files.readAllBytes(file.toPath());
                namaFile = file.getName();

                Image gambar = ImageIO.read(
                        new ByteArrayInputStream(fotoBytes)
                );

                if (gambar == null) {
                    fotoBytes = null;
                    namaFile = null;

                    JOptionPane.showMessageDialog(
                            this,
                            "File bukan gambar yang valid!"
                    );

                    return;
                }

                Image gambarResize = gambar.getScaledInstance(
                        250,
                        180,
                        Image.SCALE_SMOOTH
                );

                lblFoto.setText("");
                lblFoto.setIcon(
                        new javax.swing.ImageIcon(gambarResize)
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Foto berhasil dipilih!"
                );

            } catch (IOException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Gagal membaca foto: " + e.getMessage()
                );
            }
        }
    }

    private void simpanData() {

        String nama = txtNama.getText().trim();
        String jenis = txtJenis.getText().trim();
        String deskripsi = txtDeskripsi.getText().trim();

        if (nama.isEmpty() || jenis.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nama dan jenis hewan wajib diisi!"
            );

            return;
        }

        if (fotoBytes == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih foto terlebih dahulu!"
            );

            return;
        }

        String sql = "INSERT INTO uji_upload "
                + "(nama_hewan, jenis_hewan, deskripsi, foto, nama_file) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection =
                DBConnection.getConnection()) {

            if (connection == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database belum terhubung!"
                );

                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, nama);
                statement.setString(2, jenis);
                statement.setString(3, deskripsi);
                statement.setBytes(4, fotoBytes);
                statement.setString(5, namaFile);

                int hasil = statement.executeUpdate();

                if (hasil > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Data berhasil disimpan ke database PawSpace!",
                            "Berhasil",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    resetForm();
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan data!\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void resetForm() {

        txtNama.setText("");
        txtJenis.setText("");
        txtDeskripsi.setText("");

        fotoBytes = null;
        namaFile = null;

        lblFoto.setIcon(null);
        lblFoto.setText("Belum ada foto dipilih");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TesUpload aplikasi = new TesUpload();
            aplikasi.setVisible(true);
        });
    }
}
