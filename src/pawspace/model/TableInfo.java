
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pawspace.model;

/**
 *
 * @author MyBook Hype AMD
 */
public class TableInfo {

    public final String title;
    public final String table;
    public final String primaryKey;
    public final String[] columns;
    public final String[] labels;

    public TableInfo(String title, String table,
            String primaryKey, String[] columns, String[] labels) {

        this.title = title;
        this.table = table;
        this.primaryKey = primaryKey;
        this.columns = columns;
        this.labels = labels;
    }

    public static TableInfo[] all() {

        return new TableInfo[]{

            new TableInfo("Hewan", "hewan", "id_hewan",
                new String[]{
                    "id_hewan", "nama_hewan", "jenis", "ras",
                    "umur", "jenis_kelamin", "deskripsi", "status",
                    "foto_hewan", "id_kategori_hewan",
                    "riwayat_kesehatan", "catatan_khusus"
                },
                new String[]{
                    "ID", "Nama Hewan", "Jenis", "Ras",
                    "Umur", "Jenis Kelamin", "Deskripsi", "Status",
                    "Foto", "Kategori", "Riwayat Kesehatan",
                    "Catatan Khusus"
                }),

            new TableInfo("Produk", "produk", "id_produk",
                new String[]{
                    "id_produk", "id_kategori", "nama_produk",
                    "deskripsi", "harga", "stok", "foto_produk"
                },
                new String[]{
                    "ID", "Kategori", "Nama Produk",
                    "Deskripsi", "Harga", "Stok", "Foto"
                }),

            new TableInfo("Pengadopsi", "pengadopsi",
                "id_pengadopsi",
                new String[]{
                    "id_pengadopsi", "nama", "alamat",
                    "no_telepon", "email"
                },
                new String[]{
                    "ID", "Nama", "Alamat",
                    "No. Telepon", "Email"
                }),

            new TableInfo("Adopsi", "adopsi", "id_adopsi",
                new String[]{
                    "id_adopsi", "id_hewan", "id_pengadopsi",
                    "tanggal_pengajuan", "status", "catatan"
                },
                new String[]{
                    "ID", "ID Hewan", "ID Pengadopsi",
                    "Tanggal Pengajuan", "Status", "Catatan"
                })
        };
    }
}
