/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package pawspace;

/**
 *
 * @author Gusti Agung Pratama
 */

public class Hewan {

    private String namaHewan;
    private String jenis;
    private String ras;
    private Integer umur;
    private String jenisKelamin;
    private String deskripsi;
    private String status;
    private Integer idKategoriHewan;

    public Hewan(
            String namaHewan,
            String jenis,
            String ras,
            Integer umur,
            String jenisKelamin,
            String deskripsi,
            String status,
            Integer idKategoriHewan) {

        this.namaHewan = namaHewan;
        this.jenis = jenis;
        this.ras = ras;
        this.umur = umur;
        this.jenisKelamin = jenisKelamin;
        this.deskripsi = deskripsi;
        this.status = status;
        this.idKategoriHewan = idKategoriHewan;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public String getJenis() {
        return jenis;
    }

    public String getRas() {
        return ras;
    }

    public Integer getUmur() {
        return umur;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public Integer getIdKategoriHewan() {
        return idKategoriHewan;
    }
}
