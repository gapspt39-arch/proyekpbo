/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package pawspace;

/**
 *
 * @author Gusti Agung Pratama
 */

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.io.File;
import java.sql.SQLException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

public class HewanView extends JFrame {

    private final HewanController controller;

    private JTextField txtNama;
    private JTextField txtJenis;
    private JTextField txtRas;
    private JTextField txtUmur;

    private JComboBox<String> cbJenisKelamin;
    private JComboBox<HewanController.Kategori> cbKategori;

    private JTextArea txtDeskripsi;

    private JLabel lblFoto;

    private File fileFoto;

    public HewanView() {

        controller = new HewanController();

        setTitle("PawSpace - Tambah Data Hewan");
        setSize(650, 760);
        setMinimumSize(new Dimension(550, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        muatKategori();
    }

    private void initComponents() {

        JPanel utama = new JPanel(new BorderLayout(15, 15));

        utama.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel judul = new JLabel(
                "TAMBAH DATA HEWAN",
                SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subjudul = new JLabel(
                "Masukkan informasi hewan PawSpace",
                SwingConstants.CENTER
        );

        JPanel header = new JPanel(new BorderLayout(5, 5));
        header.add(judul, BorderLayout.CENTER);
        header.add(subjudul, BorderLayout.SOUTH);

        utama.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        txtNama = new JTextField(25);
        txtJenis = new JTextField(25);
        txtRas = new JTextField(25);
        txtUmur = new JTextField(25);

        cbJenisKelamin = new JComboBox<>(
                new String[]{"Jantan", "Betina"}
        );

        cbKategori = new JComboBox<>();

        txtDeskripsi = new JTextArea(4, 25);
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);

        lblFoto = new JLabel(
                "Belum ada foto dipilih",
                SwingConstants.CENTER
        );

        lblFoto.setPreferredSize(new Dimension(280, 170));
        lblFoto.setBorder(BorderFactory.createEtchedBorder());

        JButton btnFoto = new JButton("Pilih Foto");
        JButton btnSimpan = new JButton("Simpan Data");
        JButton btnReset = new JButton("Reset Form");

        int baris = 0;

        tambahBaris(form, gbc, baris++, "Nama Hewan", txtNama);
        tambahBaris(form, gbc, baris++, "Jenis Hewan", txtJenis);
        tambahBaris(form, gbc, baris++, "Ras", txtRas);
        tambahBaris(form, gbc, baris++, "Umur (tahun)", txtUmur);

        tambahBaris(
                form,
                gbc,
                baris++,
                "Jenis Kelamin",
                cbJenisKelamin
        );

        tambahBaris(
                form,
                gbc,
                baris++,
                "Kategori Hewan",
                cbKategori
        );

        tambahBaris(
                form,
                gbc,
                baris++,
                "Deskripsi",
                new JScrollPane(txtDeskripsi)
        );

        tambahBaris(form, gbc, baris++, "Foto Hewan", lblFoto);
        tambahBaris(form, gbc, baris++, "", btnFoto);

        JPanel tombol = new JPanel();
        tombol.add(btnReset);
        tombol.add(btnSimpan);

        gbc.gridx = 0;
        gbc.gridy = baris;
        gbc.gridwidth = 2;
        form.add(tombol, gbc);

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);

        utama.add(scroll, BorderLayout.CENTER);

        add(utama);

        btnFoto.addActionListener(this::pilihFoto);
        btnSimpan.addActionListener(this::simpanData);
        btnReset.addActionListener(e -> resetForm());
    }

    private void tambahBaris(
            JPanel panel,
            GridBagConstraints gbc,
            int baris,
            String label,
            java.awt.Component komponen) {

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = baris;
        gbc.weightx = 0.3;

        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        panel.add(komponen, gbc);
    }

    private void muatKategori() {

        try {

            List<HewanController.Kategori> daftar =
                    controller.getKategori();

            cbKategori.removeAllItems();

            for (HewanController.Kategori kategori : daftar) {
                cbKategori.addItem(kategori);
            }

            if (daftar.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Belum ada kategori hewan di database."
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil kategori:\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void pilihFoto(ActionEvent event) {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Pilih Foto Hewan");

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Gambar JPG, JPEG, PNG",
                        "jpg", "jpeg", "png"
                )
        );

        if (chooser.showOpenDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            File pilihan = chooser.getSelectedFile();

            try {

                Image gambar = ImageIO.read(pilihan);

                if (gambar == null) {
                    JOptionPane.showMessageDialog(
                            this,
                            "File bukan gambar yang valid."
                    );
                    return;
                }

                Image gambarResize = gambar.getScaledInstance(
                        280,
                        170,
                        Image.SCALE_SMOOTH
                );

                lblFoto.setText("");
                lblFoto.setIcon(new ImageIcon(gambarResize));

                fileFoto = pilihan;

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Gagal membuka foto: " + e.getMessage()
                );
            }
        }
    }

    private void simpanData(ActionEvent event) {

        String nama = txtNama.getText().trim();
        String jenis = txtJenis.getText().trim();
        String ras = txtRas.getText().trim();
        String umurText = txtUmur.getText().trim();

        String jenisKelamin =
                (String) cbJenisKelamin.getSelectedItem();

        String deskripsi = txtDeskripsi.getText().trim();

        HewanController.Kategori kategori =
                (HewanController.Kategori)
                cbKategori.getSelectedItem();

        if (nama.isEmpty() || jenis.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nama dan jenis hewan wajib diisi."
            );

            return;
        }

        if (fileFoto == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih foto hewan terlebih dahulu."
            );

            return;
        }

        Integer umur = null;

        if (!umurText.isEmpty()) {

            try {

                umur = Integer.parseInt(umurText);

                if (umur < 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Umur harus berupa angka positif."
                );

                return;
            }
        }

        if (kategori == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih kategori hewan terlebih dahulu."
            );

            return;
        }

        Hewan hewan = new Hewan(
                nama,
                jenis,
                ras.isEmpty() ? null : ras,
                umur,
                jenisKelamin,
                deskripsi,
                "Tersedia",
                kategori.getId()
        );

        try {

            controller.simpanHewan(hewan, fileFoto);

            JOptionPane.showMessageDialog(
                    this,
                    "Data hewan berhasil disimpan!",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE
            );

            resetForm();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan data:\n" + e.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void resetForm() {

        txtNama.setText("");
        txtJenis.setText("");
        txtRas.setText("");
        txtUmur.setText("");
        txtDeskripsi.setText("");

        cbJenisKelamin.setSelectedIndex(0);

        if (cbKategori.getItemCount() > 0) {
            cbKategori.setSelectedIndex(0);
        }

        fileFoto = null;

        lblFoto.setIcon(null);
        lblFoto.setText("Belum ada foto dipilih");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            HewanView aplikasi = new HewanView();

            aplikasi.setVisible(true);
        });
    }
}
