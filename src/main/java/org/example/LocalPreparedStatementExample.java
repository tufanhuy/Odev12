package org.example;

import java.sql.*;

public class LocalPreparedStatementExample {

    public static void main(String[] args) {
        try {
            createTableIfNotExists();
            insertPersonel("Ali", "Yılmaz", 10000);
            insertPersonel("Ayşe", "Demir", 12000);
            insertPersonel("Mehmet", "Kaya", 9000);

            System.out.println("İlk kayıtlar:");
            selectAllPersonel();

            deletePersonelById(2); // id=2 olan kaydı sil

            System.out.println("Silme sonrası kayıtlar:");
            selectAllPersonel();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void createTableIfNotExists() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS tufan_huy (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    ad VARCHAR(50),
                    soyad VARCHAR(50),
                    maas DECIMAL(10,2)
                )
                """;

        try (Connection conn = LocalDbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.execute();
        }
    }

    private static void insertPersonel(String ad, String soyad, double maas) throws SQLException {
        String sql = "INSERT INTO tufan_huy (ad, soyad, maas) VALUES (?, ?, ?)";

        try (Connection conn = LocalDbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ad);
            ps.setString(2, soyad);
            ps.setDouble(3, maas);

            ps.executeUpdate();
        }
    }

    private static void selectAllPersonel() throws SQLException {
        String sql = "SELECT id, ad, soyad, maas FROM tufan_huy";

        try (Connection conn = LocalDbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String ad = rs.getString("ad");
                String soyad = rs.getString("soyad");
                double maas = rs.getDouble("maas");

                System.out.printf("ID: %d | Ad: %s | Soyad: %s | Maaş: %.2f%n",
                        id, ad, soyad, maas);
            }
        }
    }

    private static void deletePersonelById(int id) throws SQLException {
        String sql = "DELETE FROM tufan_huy WHERE id = ?";

        try (Connection conn = LocalDbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
