/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */




package pawspace;

/**
 *
 * @author Gusti Agung Pratama
 */

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.util.Scanner;

public class PawSpace {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            boolean running = true;

            System.out.println("====================================");
            System.out.println("          PAWSPACE APPLICATION");
            System.out.println("====================================");
            System.out.println("Aplikasi Manajemen PawSpace");
            System.out.println();

            while (running) {

                System.out.println("========== MENU UTAMA ==========");
                System.out.println("1. Periksa Koneksi Database");
                System.out.println("2. Informasi Database");
                System.out.println("0. Keluar");
                System.out.println("================================");
                System.out.print("Pilih menu: ");

                String pilihan = input.nextLine();

                switch (pilihan) {

                    case "1": {

                        System.out.println();
                        System.out.println("Memeriksa koneksi database...");

                        try (Connection connection =
                                DBConnection.getConnection()) {

                            if (connection != null) {
                                System.out.println(
                                        "Koneksi database PawSpace berhasil!"
                                );

                                System.out.println(
                                        "Status: Database terhubung."
                                );
                            } else {
                                System.out.println(
                                        "Status: Database tidak terhubung."
                                );
                            }

                        } catch (SQLException e) {
                            System.out.println(
                                    "Terjadi kesalahan saat memeriksa koneksi."
                            );
                            System.out.println(e.getMessage());
                        }

                        break;
                    }

                    case "2": {

                        System.out.println();
                        System.out.println("INFORMASI DATABASE");
                        System.out.println("------------------------------");

                        try (Connection dbConnection =
                                DBConnection.getConnection()) {

                            if (dbConnection != null) {

                                DatabaseMetaData metadata =
                                        dbConnection.getMetaData();

                                System.out.println(
                                        "Nama Database: "
                                        + metadata.getDatabaseProductName()
                                );

                                System.out.println(
                                        "Versi Database: "
                                        + metadata.getDatabaseProductVersion()
                                );

                                System.out.println(
                                        "URL Database: "
                                        + metadata.getURL()
                                );

                                System.out.println(
                                        "Username: "
                                        + metadata.getUserName()
                                );

                            } else {
                                System.out.println(
                                        "Tidak dapat mengambil informasi database."
                                );
                            }

                        } catch (SQLException e) {
                            System.out.println(
                                    "Gagal mengambil informasi database."
                            );
                            System.out.println(e.getMessage());
                        }

                        break;
                    }

                    case "0": {

                        running = false;

                        System.out.println();
                        System.out.println(
                                "Terima kasih telah menggunakan PawSpace!"
                        );

                        break;
                    }

                    default: {

                        System.out.println();
                        System.out.println(
                                "Pilihan tidak tersedia. Silakan coba lagi."
                        );

                        break;
                    }
                }

                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan aplikasi: "
                    + e.getMessage());
        }
    }
}