class Mahasiswa {
    // ===Atribut(property)===
    //"privat" artinya hanya bisa diakses dari dalam ini saja
    private String nama;
    private int umur;

    // ===Constructor===
    //constructor akan otomatis dipanggil saat objek baru dibuat dengan "new"
    //Parameter di dalam constructor digunakan untuk mengisi nilai awal atribut
    Mahasiswa(String nama, int umur) {
        //Kata kunci "this" digunakan untuk membedakan
        //antara atribut class (this.name) dengan parameter method (namacon)
        this.nama = nama;
        this.umur = umur;
    }

    //===Getter===
    //Getter dipakai untuk "membaca"/mengambil nilai atribut
    public String getNama() {
        return this.nama; //"this.nama" merujuk ke artibut di class
    }

    public int getUmur() {
        return this.umur;
    }

    //===Setter===
    //setter dipakai untuk menggunakan nilai atribut dari luar class
    public void setNama(String nama) {
        //Gunakan "this" agar jelas bahwa yang dikiri adalah atribut,
        //yang di kanan adalah parameter
        this.nama = nama;
    }

    public void setUmur(int umur) {
        //Bisa tambahkan logika sederhana misal (validaasi)
        if (umur > 0) {
            this.umur = umur;
        }
    }

    //Method tambahan untuk menampilkan info mahasiswa
    public void tampilkanInfo() {
        System.out.println("Nama : " + this.nama);
        System.out.println("Umur : " + this.umur + "tahun");
    }
}

//Class utama yang memiliki method main (titik awal program Java)
public class DemoMahasiswa {
    public static void main(String[] args) {
        //===Membuat object===
        //Memanggil constructor: Mahasiswa(String nama, int umur)
        Mahasiswa mhs1 = new Mahasiswa(nama: "Budi", umur: 20);
        Mahasiswa mhs2 = new Mahasiswa(nama: "Siti", umur: 19);
    
    //===Menggunakan getter untuk membaca nilai===
    System.out.println(x: "Data awal:");
    System.out.println("Mahasiswa 1: " + mhs1.getNama()= ", " + mhs1.getUmur() + " tahun");
    System.out.println("Mahasiswa 2: " + mhs2.getNama()= ", " + mhs2.getUmur() + " tahun");

    //===Menggunakan setter untuk mengubah nilai===
    mhs1.setNama(nama: "Budi Santoso");
    mhs1.setUmur(umur: 20)

    mhs2.setNama(nama: "Siti Rahmawati");
    mhs2.setUmur(umur: 19);

    ///===Memanggil method lain di class===
    System.out.println(x:"\nSerelah diubah (menggunakan setter):");
    mhs1.tampilkanInfo();
    mhs2.tampilkanInfo();
    
    }
}