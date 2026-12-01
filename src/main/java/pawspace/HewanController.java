/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package pawspace;

/**
 *
 * @author Gusti Agung Pratama
 */

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class HewanController {

    private static final String FOLDER_FOTO =
            "database/assets/hewan";

    public static class Kategori {

        private final int id;
        private final String nama;

        public Kategori(int id, String nama) {
            this.id = id;
            this.nama = nama;
        }

        public int getId() {
            return id;
        }

        public String getNama() {
            return nama;
        }

        @Override
        public String toString() {
            return nama;
        }
    }

    public List<Kategori> getKategori() throws SQLException {

        List<Kategori> daftarKategori = new ArrayList<>();

        String sql = "SELECT id_kategori_hewan, nama_kategori "
                + "FROM kategori_hewan ORDER BY nama_kategori";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                throw new SQLException("Database tidak terhubung.");
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Kategori kategori = new Kategori(
                            result.getInt("id_kategori_hewan"),
                            result.getString("nama_kategori")
                    );

                    daftarKategori.add(kategori);
                }
            }
        }

        return daftarKategori;
    }

    public void simpanHewan(
            Hewan hewan,
            File fileFoto) throws SQLException, IOException {

        if (fileFoto == null || !fileFoto.isFile()) {
            throw new IOException("Foto hewan belum dipilih.");
        }

        String namaFile = fileFoto.getName();
        String ekstensi = getEkstensi(namaFile);

        if (!ekstensi.equals("jpg")
                && !ekstensi.equals("jpeg")
                && !ekstensi.equals("png")) {

            throw new IOException(
                    "Format foto harus JPG, JPEG, atau PNG."
            );
        }

        String folderJenis = hewan.getJenis()
                .trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9_-]", "_");

        Path folder = Paths.get(
                FOLDER_FOTO,
                folderJenis
        );

        Files.createDirectories(folder);

        String namaFileBaru = UUID.randomUUID()
                + "." + ekstensi;

        Path tujuan = folder.resolve(namaFileBaru);

        Files.copy(fileFoto.toPath(), tujuan);

        String lokasiFoto = FOLDER_FOTO.replace("\\", "/")
                + "/" + folderJenis
                + "/" + namaFileBaru;

        String sql = "INSERT INTO hewan "
                + "(nama_hewan, jenis, ras, umur, jenis_kelamin, "
                + "deskripsi, status, foto_hewan, id_kategori_hewan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                throw new SQLException("Database tidak terhubung.");
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, hewan.getNamaHewan());
                statement.setString(2, hewan.getJenis());

                if (hewan.getRas() == null
                        || hewan.getRas().isBlank()) {
                    statement.setNull(3, java.sql.Types.VARCHAR);
                } else {
                    statement.setString(3, hewan.getRas());
                }

                if (hewan.getUmur() == null) {
                    statement.setNull(4, java.sql.Types.INTEGER);
                } else {
                    statement.setInt(4, hewan.getUmur());
                }

                statement.setString(5, hewan.getJenisKelamin());

                if (hewan.getDeskripsi() == null
                        || hewan.getDeskripsi().isBlank()) {
                    statement.setNull(6, java.sql.Types.VARCHAR);
                } else {
                    statement.setString(6, hewan.getDeskripsi());
                }

                statement.setString(7, "Tersedia");
                statement.setString(8, lokasiFoto);

                if (hewan.getIdKategoriHewan() == null) {
                    statement.setNull(9, java.sql.Types.INTEGER);
                } else {
                    statement.setInt(
                            9,
                            hewan.getIdKategoriHewan()
                    );
                }

                statement.executeUpdate();
            }
        }
    }

    private String getEkstensi(String namaFile) {

        int posisi = namaFile.lastIndexOf('.');

        if (posisi < 0) {
            return "";
        }

        return namaFile.substring(posisi + 1).toLowerCase();
    }
}
