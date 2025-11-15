package org.example;

import org.jdbi.v3.core.Jdbi;
import java.util.List;

public class RemoteJdbiExample {

    private static final String URL =
            "jdbc:mysql://mysql-ef36540-tufanhuy37-7105.g.aivencloud.com:24980/defaultdb"
                    + "?sslMode=REQUIRED&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String USER = "avnadmin";
    private static final String PASSWORD = "CHANGE_ME_PASSWORD";

    public static void main(String[] args) {

        Jdbi jdbi = Jdbi.create(URL, USER, PASSWORD);

        jdbi.useHandle(handle -> {

            // TABLO OLUŞTUR (tufan_huy ad soyad formatında)
            handle.execute("""
                CREATE TABLE IF NOT EXISTS tufan_huy (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    ad VARCHAR(50),
                    soyad VARCHAR(50),
                    maas DECIMAL(10,2)
                )
            """);

            // --- CREATE ---
            handle.createUpdate("INSERT INTO tufan_huy (ad, soyad, maas) VALUES (:ad, :soyad, :maas)")
                    .bind("ad", "Ali")
                    .bind("soyad", "Yılmaz")
                    .bind("maas", 11000)
                    .execute();

            handle.createUpdate("INSERT INTO tufan_huy (ad, soyad, maas) VALUES (:ad, :soyad, :maas)")
                    .bind("ad", "Ayşe")
                    .bind("soyad", "Demir")
                    .bind("maas", 13000)
                    .execute();

            handle.createUpdate("INSERT INTO tufan_huy (ad, soyad, maas) VALUES (:ad, :soyad, :maas)")
                    .bind("ad", "Mehmet")
                    .bind("soyad", "Kaya")
                    .bind("maas", 9000)
                    .execute();

            // --- READ ---
            List<Personel> list = handle.createQuery("SELECT * FROM tufan_huy")
                    .mapToBean(Personel.class)
                    .list();

            System.out.println("Kayıtlar:");
            list.forEach(System.out::println);

            // --- UPDATE ---
            handle.createUpdate("UPDATE tufan_huy SET maas = :maas WHERE ad = :ad")
                    .bind("maas", 15000)
                    .bind("ad", "Ali")
                    .execute();

            // --- DELETE ---
            handle.createUpdate("DELETE FROM tufan_huy WHERE ad = :ad")
                    .bind("ad", "Mehmet")
                    .execute();

            System.out.println("\nSilme sonrası:");
            List<Personel> sonListe = handle.createQuery("SELECT * FROM tufan_huy")
                    .mapToBean(Personel.class)
                    .list();

            sonListe.forEach(System.out::println);
        });
    }
}
