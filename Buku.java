public class Buku {
    private final String id;
    private final String judul;

    public Buku(String id, String judul) {
        this.id = id;
        this.judul = judul;
    }

    public String getId()    { return id; }
    public String getJudul() { return judul; }
}
