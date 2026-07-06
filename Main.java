import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        String dataAnggota = "data_anggota.txt";
        List<Anggota> daftarAnggota = new ArrayList<>();
        daftarAnggota.add(new Mahasiswa("Raditya Pratama", "M001"));
        daftarAnggota.add(new Dosen("Dr. Budi Santoso", "D001"));
        daftarAnggota.add(new Karyawan("Siti Aminah", "K001"));
        AnggotaFileIO.simpanAnggota(daftarAnggota, dataAnggota);

        List<Anggota> hasilBaca = AnggotaFileIO.bacaAnggota(dataAnggota);

        if (hasilBaca.isEmpty()) {
            System.out.println("Tidak ada data untuk ditampilkan.");
        } else {
            int no = 1;
            for (Anggota a : hasilBaca) {
                System.out.println(no + ". " + a);
                no++;
            }
        }
    }
}
