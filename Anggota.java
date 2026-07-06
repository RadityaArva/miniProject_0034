public abstract class Anggota {
    protected String nama;
    protected String id;

    public Anggota(String nama, String id) {
        this.nama = nama;
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public String getId() {
        return id;
    }

    // Mengembalikan kode jenis anggota (dipakai saat menyimpan ke file): "M" untuk Mahasiswa, "D" untuk Dosen, "K" untuk Karyawan
    public abstract String getKodeJenis();

    // Mengembalikan nama jenis anggota secara lengkap (untuk ditampilkan ke user)
    public abstract String getNamaJenis();

    @Override
    public String toString() {
        return "[" + getNamaJenis() + "] ID: " + id + " | Nama: " + nama;
    }
}
