class Mahasiswa {
    private String nama;
    private int nilai;

    public Mahasiswa(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }

    public String getNama() {
        return nama;
    }

    public int getNilai() {
        return nilai;
    }
}

public class ObjekMahasiswa {
    public static void main(String[] args) {
        Mahasiswa[] daftar = {
            new Mahasiswa("King Zaki", 95),
            new Mahasiswa("Prince Ardi", 85),
            new Mahasiswa("Ajudan Farrash", 60)
        };

        Mahasiswa tertinggi = daftar[0];
        for (Mahasiswa m : daftar) {
            System.out.println("Nama: " + m.getNama() + " - Nilai: " + m.getNilai());
            if (m.getNilai() > tertinggi.getNilai()) {
                tertinggi = m;
            }
        }

        System.out.println("\nMahasiswa dengan nilai tertinggi: " + tertinggi.getNama() + " (" + tertinggi.getNilai() + ")");
    }
}
