// 1.Class Kendaraan = Class ini untuk memberikan atribut seperti nomorPolisi,merek lalu method getter,setter ini merupakan superClass 
//   Class mobil = kita bisa melakukan inheritance pada Class mobil lalu kita menambahkan aribut tambahan seeperti Jumlahpintu dan Tipetransmisi 
//   Class motor = kita bisa melakukan inheritance pada Class motor lalu kita menambahkan atribut Jenismesin dan Kapasitastangko
//   Class main  = di class main semua kode yang kita buat di class kendaraan, motor,mobil kita panggil untuk menampilkan hasil output

// 2.class induk atrbut = nomorPolisi,merek,tahunProduksi,statusServis
//   Class turunan atribut = jumlahPintu,tipeTransmisi,jenisMesin,kapasitasTangki
//   method induk = method untuk tampilkan info
//   method turunan = method jumlahPintu,tipeTransmisi,jenisMesin,kapasitasTangki

// 3.Constructor digunakan untuk mengisi nilai awal pada atribut menggunakan parameter lalu diisi oleh argumen saat di main class

// 4.pada atrbut statusServis kita bisa menambahkan syntax private gunanya agar atribut statusServis tidak sembarang digunakan didalam Class kita bisa memakai getter untuk 
//   mengakses atribut tersebut

// 5.pada kasus ini inheritance tepat digunakan agar memudahkan penulisan kode dikarenakan sifatnya sendiri yaitu mewarisi yang artinya apa yang kita tulis pada superclass kita
//   cukup menggunakan extend pada  class seperti mobil untuk membantu penulisan kode.

// 6.public Motor(String nomorPolisi, String merek, int tahunProduksi, String statusServis){
        // super(nomorPolisi, merek, tahunProduksi, statusServis);
        // this.jenisMesin = jenisMesin; untuk menentukan jenis mesin
        // this.kapasitasTangki = kapasitasTangki;
    // 