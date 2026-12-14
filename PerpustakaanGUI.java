import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PerpustakaanGUI extends JFrame {
    private final BukuDAO dao = new BukuDAO();
    private final JTextField txtId = new JTextField();
    private final JTextField txtJudul = new JTextField();
    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnMuat = new JButton("Muat Ulang");
    private final JLabel lblStatus = new JLabel(" ");
    private final DefaultTableModel model =
            new DefaultTableModel(new String[]{"ID Buku", "Judul"}, 0) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; }
            };
    private final JTable tabel = new JTable(model);

    // Pekerjaan database yang akan dijalankan di thread
    private interface Aksi {
        void jalankan() throws Exception;
    }

    public PerpustakaanGUI() {
        super("Perpustakaan - Thread dan Database");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(2, 2, 5, 5));
        form.add(new JLabel("ID Buku"));
        form.add(txtId);
        form.add(new JLabel("Judul"));
        form.add(txtJudul);

        JPanel tombol = new JPanel();
        for (JButton b : new JButton[]{btnTambah, btnUbah, btnHapus, btnMuat}) {
            tombol.add(b);
        }

        JPanel atas = new JPanel(new BorderLayout(5, 5));
        atas.add(form, BorderLayout.CENTER);
        atas.add(tombol, BorderLayout.SOUTH);

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        // Click handler
        btnTambah.addActionListener(e -> {
            if (inputKosong()) return;
            Buku b = bacaForm();
            prosesDiThread("Saving...", "Data berhasil ditambah", () -> dao.tambah(b));
        });
        btnUbah.addActionListener(e -> {
            if (inputKosong()) return;
            Buku b = bacaForm();
            prosesDiThread("Saving...", "Data berhasil diubah", () -> dao.ubah(b));
        });
        btnHapus.addActionListener(e -> {
            String id = txtId.getText().trim();
            if (id.isEmpty()) {
                lblStatus.setText("Pilih atau isi ID buku dulu");
                return;
            }
            prosesDiThread("Deleting...", "Data berhasil dihapus", () -> dao.hapus(id));
        });
        btnMuat.addActionListener(e -> muatData());

        tabel.getSelectionModel().addListSelectionListener(e -> {
            int baris = tabel.getSelectedRow();
            if (baris >= 0) {
                txtId.setText((String) model.getValueAt(baris, 0));
                txtJudul.setText((String) model.getValueAt(baris, 1));
            }
        });

        muatData();
    }

    private Buku bacaForm() {
        return new Buku(txtId.getText().trim(), txtJudul.getText().trim());
    }

    private boolean inputKosong() {
        boolean kosong = txtId.getText().trim().isEmpty() || txtJudul.getText().trim().isEmpty();
        if (kosong) lblStatus.setText("ID dan judul wajib diisi");
        return kosong;
    }

    private void muatData() {
        prosesDiThread("Loading...", "Data dimuat", () -> { });
    }

    // Pola: DB di thread -> invokeLater -> update GUI
    private void prosesDiThread(String proses, String sukses, Aksi aksi) {
        aturTombol(false);
        lblStatus.setText(proses);

        new Thread(() -> {
            try {
                Thread.sleep(1000); // jeda agar status terlihat
                aksi.jalankan();
                List<Buku> data = dao.ambilSemua();
                SwingUtilities.invokeLater(() -> {
                    model.setRowCount(0);
                    for (Buku b : data) {
                        model.addRow(new Object[]{b.getId(), b.getJudul()});
                    }
                    lblStatus.setText(sukses);
                    aturTombol(true);
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    lblStatus.setText("Gagal: " + ex.getMessage());
                    aturTombol(true);
                });
            }
        }).start();
    }

    private void aturTombol(boolean aktif) {
        btnTambah.setEnabled(aktif);
        btnUbah.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
        btnMuat.setEnabled(aktif);
    }
}
