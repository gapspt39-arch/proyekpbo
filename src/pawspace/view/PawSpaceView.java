
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pawspace.view;

import pawspace.controller.PawSpaceController;
import pawspace.model.TableInfo;
import pawspace.config.DBConnector;

import java.awt.*;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author MyBook Hype AMD
 */
public class PawSpaceView extends JFrame {

    private PawSpaceController controller = new PawSpaceController();
    private TableInfo[] tables = TableInfo.all();
    private JTable[] grids = new JTable[tables.length];

    private Color navy = new Color(35, 55, 75);
    private Color teal = new Color(35, 125, 110);
    private Color pale = new Color(242, 245, 248);

    public PawSpaceView() {

        setTitle("PawSpace - Sistem Pendataan Hewan dan Adopsi");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1250, 780);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        getContentPane().setBackground(pale);

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel("PawSpace");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(navy);

        JLabel subtitle = new JLabel("Sistem Pendataan Hewan dan Adopsi");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(95, 105, 115));

        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // Tab data
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));

        for (int i = 0; i < tables.length; i++) {
            tabs.addTab(tables[i].title, createPanel(i));
        }

        add(tabs, BorderLayout.CENTER);

        reloadAll();
    }

    // Panel data
    private JPanel createPanel(final int index) {

        TableInfo info = tables[index];

        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(pale);
        panel.setBorder(new EmptyBorder(15, 18, 15, 18));

        grids[index] = new JTable();
        styleTable(grids[index]);

        JScrollPane tableScroll = new JScrollPane(grids[index]);
        tableScroll.getViewport().setBackground(Color.WHITE);
        tableScroll.setBorder(
                BorderFactory.createLineBorder(new Color(205, 215, 225))
        );

        JPanel center = new JPanel(new BorderLayout(12, 0));
        center.setOpaque(false);
        center.add(tableScroll, BorderLayout.CENTER);

        // Pratinjau foto hewan dan produk
        if (info.table.equals("hewan") || info.table.equals("produk")) {

            JPanel photo = new JPanel(new BorderLayout(8, 8));
            photo.setBackground(Color.WHITE);
            photo.setPreferredSize(new Dimension(260, 300));
            photo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(205, 215, 225)),
                    new EmptyBorder(12, 12, 12, 12)
            ));

            JLabel heading = new JLabel(
                    "Pratinjau Foto", SwingConstants.CENTER
            );
            heading.setFont(new Font("SansSerif", Font.BOLD, 15));
            heading.setForeground(navy);

            JLabel preview = new JLabel(
                    "Pilih data pada tabel", SwingConstants.CENTER
            );
            preview.setOpaque(true);
            preview.setBackground(new Color(240, 244, 247));
            preview.setForeground(new Color(70, 80, 90));

            JLabel name = new JLabel(" ", SwingConstants.CENTER);
            name.setFont(new Font("SansSerif", Font.BOLD, 14));
            name.setForeground(navy);

            photo.add(heading, BorderLayout.NORTH);
            photo.add(preview, BorderLayout.CENTER);
            photo.add(name, BorderLayout.SOUTH);

            center.add(photo, BorderLayout.EAST);

            grids[index].getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    showPhoto(index, preview, name);
                }
            });
        }

        panel.add(center, BorderLayout.CENTER);

        // Tombol
        JPanel actions = new JPanel(new GridLayout(1, 4, 12, 0));
        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(0, 45));

        JButton add = new JButton("Tambah");
        JButton edit = new JButton("Edit");
        JButton delete = new JButton("Hapus");
        JButton refresh = new JButton("Muat Ulang");

        styleButton(add, teal);
        styleButton(edit, new Color(48, 105, 160));
        styleButton(delete, new Color(185, 65, 65));
        styleButton(refresh, new Color(65, 80, 100));

        actions.add(add);
        actions.add(edit);
        actions.add(delete);
        actions.add(refresh);

        panel.add(actions, BorderLayout.SOUTH);

        add.addActionListener(e -> showForm(index, -1));

        edit.addActionListener(e -> {

            int row = grids[index].getSelectedRow();

            if (row == -1) {
                msg("Pilih data yang ingin diedit.");
            } else {
                showForm(index, grids[index].convertRowIndexToModel(row));
            }
        });

        delete.addActionListener(e -> deleteRow(index));
        refresh.addActionListener(e -> reload(index));

        return panel;
    }

    // Tampilan tombol
    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Tampilan tabel
    private void styleTable(JTable table) {

        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setForeground(new Color(35, 45, 55));
        table.setBackground(Color.WHITE);
        table.setRowHeight(38);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(190, 220, 225));
        table.setSelectionForeground(new Color(25, 45, 60));
        table.setGridColor(new Color(215, 222, 228));
        table.setShowGrid(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        // Header tabel
        DefaultTableCellRenderer header = new DefaultTableCellRenderer();

        header.setBackground(navy);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setOpaque(true);

        table.getTableHeader().setDefaultRenderer(header);
        table.getTableHeader().setPreferredSize(new Dimension(0, 42));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setBackground(navy);
        table.getTableHeader().setForeground(Color.WHITE);
    }

    // Tampilan input teks
    private void styleTextField(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setForeground(new Color(35, 45, 55));
        field.setBackground(Color.WHITE);
        field.setCaretColor(navy);
        field.setPreferredSize(new Dimension(400, 32));
    }

    // Tampilan dropdown
    private void styleCombo(JComboBox combo) {

        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setForeground(new Color(35, 45, 55));
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(400, 32));
    }

    // Form tambah dan edit
    private void showForm(int index, int selectedRow) {

        TableInfo info = tables[index];
        boolean edit = selectedRow >= 0;

        DefaultTableModel model =
                (DefaultTableModel) grids[index].getModel();

        String[] values = new String[info.columns.length];

        if (edit) {
            for (int i = 0; i < values.length; i++) {
                Object value = model.getValueAt(selectedRow, i);
                values[i] = value == null ? "" : value.toString();
            }
        }

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(12, 15, 12, 15));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(7, 7, 7, 7);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        JComponent[] inputs = new JComponent[info.columns.length];

        for (int i = 1; i < info.columns.length; i++) {

            String col = info.columns[i];

            g.gridy = i - 1;
            g.gridx = 0;
            g.weightx = 0;

            JLabel label = new JLabel(info.labels[i] + ":");
            label.setFont(new Font("SansSerif", Font.BOLD, 13));
            label.setForeground(navy);

            form.add(label, g);

            g.gridx = 1;
            g.weightx = 1;

            // Pilihan hewan untuk adopsi
            if (col.equals("id_hewan") && info.table.equals("adopsi")) {

                JComboBox<Choice> combo = new JComboBox<>();

                loadRelationChoices(
                        combo, "hewan", "id_hewan", "nama_hewan"
                );

                selectChoice(combo, values[i]);
                styleCombo(combo);

                inputs[i] = combo;
                form.add(combo, g);

            // Pilihan pengadopsi untuk adopsi
            } else if (col.equals("id_pengadopsi")
                    && info.table.equals("adopsi")) {

                JComboBox<Choice> combo = new JComboBox<>();

                loadRelationChoices(
                        combo, "pengadopsi", "id_pengadopsi", "nama"
                );

                selectChoice(combo, values[i]);
                styleCombo(combo);

                inputs[i] = combo;
                form.add(combo, g);

            // Pilihan kategori
            } else if (col.equals("id_kategori_hewan")
                    || col.equals("id_kategori")) {

                JComboBox<Choice> combo = new JComboBox<>();

                String categoryTable;
                String idColumn;

                if (col.equals("id_kategori_hewan")) {
                    categoryTable = "kategori_hewan";
                    idColumn = "id_kategori_hewan";
                } else {
                    categoryTable = "kategori_produk";
                    idColumn = "id_kategori";
                }

                loadChoices(combo, categoryTable, idColumn);
                selectChoice(combo, values[i]);
                styleCombo(combo);

                inputs[i] = combo;
                form.add(combo, g);

            // Jenis kelamin
            } else if (col.equals("jenis_kelamin")) {

                JComboBox<String> combo = new JComboBox<>();
                combo.addItem("Jantan");
                combo.addItem("Betina");

                if (edit) {
                    combo.setSelectedItem(values[i]);
                }

                styleCombo(combo);
                inputs[i] = combo;
                form.add(combo, g);

            // Status
            } else if (col.equals("status")) {

                JComboBox<String> combo = new JComboBox<>();

                if (info.table.equals("hewan")) {
                    combo.addItem("Tersedia");
                    combo.addItem("Dalam Proses");
                    combo.addItem("Sudah Diadopsi");
                } else if (info.table.equals("adopsi")) {
                    combo.addItem("Menunggu");
                    combo.addItem("Disetujui");
                    combo.addItem("Ditolak");
                }

                if (edit) {
                    combo.setSelectedItem(values[i]);
                }

                styleCombo(combo);
                inputs[i] = combo;
                form.add(combo, g);

            // Kolom teks panjang
            } else if (col.equals("riwayat_kesehatan")
                    || col.equals("catatan_khusus")
                    || col.equals("deskripsi")
                    || col.equals("alamat")
                    || col.equals("catatan")) {

                JTextArea area = new JTextArea(
                        values[i] == null ? "" : values[i], 3, 30
                );

                area.setLineWrap(true);
                area.setWrapStyleWord(true);
                area.setFont(new Font("SansSerif", Font.PLAIN, 13));
                area.setForeground(new Color(35, 45, 55));
                area.setBackground(Color.WHITE);

                JScrollPane scroll = new JScrollPane(area);
                scroll.setPreferredSize(new Dimension(400, 75));

                inputs[i] = scroll;
                form.add(scroll, g);

            // Foto hewan dan produk
            } else if (col.equals("foto_hewan")
                    || col.equals("foto_produk")) {

                JPanel row = new JPanel(new BorderLayout(8, 0));
                row.setBackground(Color.WHITE);

                JTextField field = new JTextField(
                        values[i] == null ? "" : values[i]
                );

                styleTextField(field);
                inputs[i] = field;

                JButton browse = new JButton("Pilih Foto");
                styleButton(browse, new Color(48, 105, 160));

                row.add(field, BorderLayout.CENTER);
                row.add(browse, BorderLayout.EAST);

                browse.addActionListener(e -> {

                    JFileChooser chooser = new JFileChooser(
                            new File("assets")
                    );

                    chooser.setFileFilter(
                            new FileNameExtensionFilter(
                                    "File gambar", "jpg", "jpeg", "png"
                            )
                    );

                    if (chooser.showOpenDialog(this)
                            == JFileChooser.APPROVE_OPTION) {

                        field.setText(
                                relativePath(chooser.getSelectedFile())
                        );
                    }
                });

                form.add(row, g);

            // Input biasa
            } else {

                JTextField field = new JTextField(
                        values[i] == null ? "" : values[i]
                );

                styleTextField(field);
                inputs[i] = field;
                form.add(field, g);
            }
        }

        JScrollPane scroll = new JScrollPane(form);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setPreferredSize(new Dimension(
                650, Math.min(600, 55 * info.columns.length + 30)
        ));

        int result = JOptionPane.showConfirmDialog(
                this,
                scroll,
                (edit ? "Edit " : "Tambah ") + info.title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String[] data = new String[info.columns.length];
        data[0] = edit ? values[0] : "";

        for (int i = 1; i < inputs.length; i++) {

            JComponent c = inputs[i];

            if (c instanceof JComboBox) {

                Object selected = ((JComboBox) c).getSelectedItem();

                if (selected instanceof Choice) {
                    data[i] = ((Choice) selected).id;
                } else {
                    data[i] = selected == null ? "" : selected.toString();
                }

            } else if (c instanceof JScrollPane) {

                JTextArea area = (JTextArea) ((JViewport)
                        ((JScrollPane) c).getViewport()).getView();

                data[i] = area.getText().trim();

            } else if (c instanceof JTextField) {

                data[i] = ((JTextField) c).getText().trim();
            }
        }

        try {

            if (!validateNumber(info, data)) {
                return;
            }

            if (edit) {
                controller.edit(info, data);
            } else {
                controller.add(info, data);
            }

            reload(index);
            msg("Data berhasil disimpan.");

        } catch (SQLException e) {
            error(e);
        }
    }

    // Pilihan ID dan nama
    private class Choice {

        String id;
        String name;

        Choice(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    // Mengambil kategori dari database
    private void loadChoices(
            JComboBox<Choice> combo,
            String table,
            String idColumn) {

        try {

            Connection c = DBConnector.getConnection();

            String sql = "SELECT " + idColumn
                    + ", nama_kategori FROM " + table
                    + " ORDER BY " + idColumn;

            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                combo.addItem(new Choice(
                        rs.getString(1),
                        rs.getString(2)
                ));
            }

            rs.close();
            ps.close();
            c.close();

        } catch (SQLException e) {
            error(e);
        }
    }

    // Mengambil nama hewan dan pengadopsi
    private void loadRelationChoices(
            JComboBox<Choice> combo,
            String table,
            String idColumn,
            String nameColumn) {

        try {

            Connection c = DBConnector.getConnection();

            String sql = "SELECT " + idColumn + ", " + nameColumn
                    + " FROM " + table
                    + " ORDER BY " + idColumn;

            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                combo.addItem(new Choice(
                        rs.getString(1),
                        rs.getString(2)
                ));
            }

            rs.close();
            ps.close();
            c.close();

        } catch (SQLException e) {
            error(e);
        }
    }

    // Memilih data berdasarkan ID
    private void selectChoice(JComboBox<Choice> combo, String id) {

        if (id == null) {
            return;
        }

        for (int i = 0; i < combo.getItemCount(); i++) {

            if (combo.getItemAt(i).id.equals(id)) {
                combo.setSelectedIndex(i);
                break;
            }
        }
    }

    // Lokasi foto
    private String relativePath(File file) {

        String path = file.getPath().replace('\\', '/');
        int position = path.indexOf("/assets/");

        if (position >= 0) {
            return path.substring(position + 1);
        }

        return path;
    }

    // Validasi angka
    private boolean validateNumber(TableInfo info, String[] data) {

        try {

            for (int i = 1; i < info.columns.length; i++) {

                String col = info.columns[i];

                if (col.equals("umur") || col.equals("stok")) {
                    if (!data[i].isEmpty()) {
                        Integer.parseInt(data[i]);
                    }
                }

                if (col.equals("harga")) {
                    if (!data[i].isEmpty()) {
                        Double.parseDouble(data[i]);
                    }
                }
            }

            return true;

        } catch (NumberFormatException e) {

            msg("Umur dan stok harus berupa angka bulat. "
                    + "Harga harus berupa angka.");

            return false;
        }
    }

    // Menghapus data
    private void deleteRow(int index) {

        int row = grids[index].getSelectedRow();

        if (row == -1) {
            msg("Pilih data yang ingin dihapus.");
            return;
        }

        int modelRow = grids[index].convertRowIndexToModel(row);

        String id = String.valueOf(
                grids[index].getModel().getValueAt(modelRow, 0)
        );

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data ID " + id + "?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            try {

                controller.remove(tables[index], id);
                reload(index);
                msg("Data berhasil dihapus.");

            } catch (SQLException e) {
                error(e);
            }
        }
    }

    // Memuat ulang seluruh tabel
    private void reloadAll() {

        for (int i = 0; i < tables.length; i++) {
            reload(i);
        }
    }

    // Memuat ulang tabel
    private void reload(int index) {

        try {

            grids[index].setModel(controller.load(tables[index]));
            styleTable(grids[index]);

        } catch (SQLException e) {
            error(e);
        }
    }

    // Menampilkan foto
    private void showPhoto(
            int index,
            JLabel preview,
            JLabel name) {

        int row = grids[index].getSelectedRow();

        if (row == -1) {
            return;
        }

        row = grids[index].convertRowIndexToModel(row);

        int photoColumn;
        int nameColumn;

        if (tables[index].table.equals("hewan")) {
            photoColumn = 8;
            nameColumn = 1;
        } else {
            photoColumn = 6;
            nameColumn = 2;
        }

        String path = String.valueOf(
                grids[index].getModel().getValueAt(row, photoColumn)
        );

        name.setText(String.valueOf(
                grids[index].getModel().getValueAt(row, nameColumn)
        ));

        ImageIcon icon = readImage(path, 220, 240);
        preview.setIcon(icon);

        if (icon == null) {
            preview.setText("Foto tidak ditemukan");
        } else {
            preview.setText("");
        }
    }

    // Membaca foto dan menyesuaikan ukurannya
    private ImageIcon readImage(String path, int width, int height) {

        if (path == null || path.trim().isEmpty()
                || "null".equals(path)) {
            return null;
        }

        File file = new File(path.replace('\\', '/'));

        if (!file.exists()) {
            file = new File(
                    System.getProperty("user.dir"), path
            );
        }

        if (!file.exists()) {
            return null;
        }

        ImageIcon original = new ImageIcon(file.getAbsolutePath());

        int imageWidth = original.getIconWidth();
        int imageHeight = original.getIconHeight();

        if (imageWidth <= 0 || imageHeight <= 0) {
            return null;
        }

        double scale = Math.min(
                (double) width / imageWidth,
                (double) height / imageHeight
        );

        Image image = original.getImage().getScaledInstance(
                Math.max(1, (int) (imageWidth * scale)),
                Math.max(1, (int) (imageHeight * scale)),
                Image.SCALE_SMOOTH
        );

        return new ImageIcon(image);
    }

    // Pesan
    private void msg(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    // Pesan kesalahan
    private void error(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Operasi gagal:\n" + e.getMessage(),
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
