# Java Thread dan Database: Aplikasi Perpustakaan

Aplikasi Java Swing untuk mengelola data buku dengan database MySQL.

## Fitur
- CRUD data buku (tambah, tampil, ubah, hapus)
- DAO dengan PreparedStatement, transaction, dan ResultSet
- Proses database di thread terpisah, GUI diperbarui lewat `SwingUtilities.invokeLater`
- Tombol nonaktif dan label status (`Saving...`) selama proses berjalan

## Struktur
| File | Fungsi |
|---|---|
| `Main.java` | Menjalankan aplikasi |
| `PerpustakaanGUI.java` | Tampilan, click handler, thread |
| `BukuDAO.java` | Operasi CRUD |
| `Buku.java` | Model data |
| `Koneksi.java` | Koneksi database |
| `database.sql` | Membuat database dan tabel |

## Cara Menjalankan
1. Start MySQL di XAMPP, lalu jalankan `database.sql`.
2. Letakkan MySQL Connector/J (.jar) di folder `J-connector`.
3. Di VS Code, tambahkan JAR ke Java Projects > Referenced Libraries.
4. Jalankan:

```
javac *.java
java -cp ".;J-connector/*" Main
```

## Screenshot
![Tampilan utama](tampilan.png)
![Proses saving](saving.png)
