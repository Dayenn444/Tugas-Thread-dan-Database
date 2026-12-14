import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BukuDAO {
    // CREATE
    public void tambah(Buku b) throws SQLException {
        eksekusi("INSERT INTO buku (id_buku, judul) VALUES (?, ?)", b.getId(), b.getJudul());
    }

    // READ
    public List<Buku> ambilSemua() throws SQLException {
        List<Buku> daftar = new ArrayList<>();
        String sql = "SELECT id_buku, judul FROM buku ORDER BY id_buku";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new Buku(rs.getString("id_buku"), rs.getString("judul")));
            }
        }
        return daftar;
    }

    // UPDATE
    public void ubah(Buku b) throws SQLException {
        eksekusi("UPDATE buku SET judul = ? WHERE id_buku = ?", b.getJudul(), b.getId());
    }

    // DELETE
    public void hapus(String id) throws SQLException {
        eksekusi("DELETE FROM buku WHERE id_buku = ?", id);
    }

    // Semua perubahan data memakai PreparedStatement di dalam transaction
    private void eksekusi(String sql, String... nilai) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (int i = 0; i < nilai.length; i++) {
                    ps.setString(i + 1, nilai[i]);
                }
                if (ps.executeUpdate() == 0) {
                    throw new SQLException("ID tidak ditemukan");
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
