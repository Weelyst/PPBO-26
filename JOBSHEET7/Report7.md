# Jobsheet 7 - Overloading dan Overriding 09/10/26

**Nama:** Averose Arthur Rahman  
**Kelas:** TI-2G



## Percobaan 1
1. `kali(int,int)` dibedakan dari `kali(int,int,int)` oleh jumlah parameter; `kali(int,int)` dibedakan dari `kali(double,double)` oleh tipe parameter; `tampilkan(int,String)` dibedakan dari `tampilkan(String,int)` oleh urutan tipe.
2. Pemanggilan `kali(25.5,4.0)` memilih `kali(double,double)` karena tipe argument cocok secara tepat.
3. Signature hanya mencakup nama dan daftar parameter. Tipe kembalian serta nama variabel parameter bukan pembeda.
4. `int 5` mengalami widening menjadi `double`, sehingga pemanggilan cocok dengan `kali(double,double)`.

## Percobaan 2
Tabel resolusi:

| Pemanggilan | Hasil |
|---|---|
| `tampil(5)` | `tampil(long)` |
| `tampil(5L)` | `tampil(long)` |
| `tampil(Integer.valueOf(7))` | `tampil(Integer)` |
| `tampil(3.5)` | `tampil(Object)` |
| `tampil("Java")` | `tampil(Object)` |
| `tampil()` | `tampil(int...)` |
| `tampil(1,2,3)` | `tampil(int...)` |

- `tampil(5)` memilih fase widening ke `long` sebelum boxing ke `Integer`.
- Bila `long` dikomentari, argument `int` masuk boxing ke `Integer`; bila juga dikomentari, digunakan `Object`; jika hanya varargs tersisa, digunakan `int...`.
- `tampilLong(5)` gagal karena Java tidak mengizinkan widening `int -> long` lalu boxing `long -> Long`.
- `tampil((short)3)` memilih `tampil(long)`; `tampil('A')` juga memilih `tampil(long)`.

## Percobaan 3
1. Konstruktor dua parameter dijalankan terlebih dahulu karena `this(nama,1)` memanggilnya sebagai delegasi konstruktor.
2. `this(...)` menghindari duplikasi inisialisasi dan memastikan satu tempat pusat untuk pengaturan field.
3. Dengan konstruktor `public Kucing()` yang memanggil `this("Tanpa Nama")`, urutan: konstruktor dua parameter selesai, satu parameter selesai, lalu nol parameter.

## Percobaan 4
1. `a.swim()` menjalankan Ikan, sedangkan `c.swim()` menjalankan override Piranha. `super.swim()` mencetak versi Ikan sebelum tambahan Piranha.
2. Covariant return memungkinkan override mengembalikan tipe yang lebih spesifik. `Piranha anak = a.beranak()` tidak valid karena referensi `a` bertipe Ikan meskipun objeknya Ikan.
3. Menghapus `public` melanggar aturan access modifier; `final` melarang override; parameter tambahan adalah overload bukan override; checked exception baru tidak boleh ditambahkan.
4. Tanpa `@Override`, `swim(int jarak)` menjadi overload baru.
5. Jika `swim()` di Ikan private, method Piranha bukan override melainkan method baru; `@Override` menghasilkan method does not override or implement.

## Percobaan 5
1. Overloading: `Staff.getGaji(int,double)` di Staff. Overriding: `Staff.getGaji()`, `Staff.lihatInfo()`, `Manager.getGaji()`, dan `Manager.lihatInfo()`.
2. `getGaji(int,double)` memakai gaji pokok superclass, sedangkan `getGaji()` mengambil jam lembur dan tarif milik Staff. Isi dengan `return getGaji() + ...` akan rekursif tak terhingga karena `getGaji()` dipanggil tanpa parameter.
3. Jika `getGaji()` Staff hanya mengembalikan lembur, gaji pokok hilang. Gaji Manager tidak berubah karena Manager override sendiri.
4. Manager adalah is-a Karyawan dan has-a Staff. `Manager extends Karyawan`; atribut `bawahan` bertipe `Staff[]`.

## Tugas 1
Kode berada pada `JOBSHEET7/tugas1`.
Output telah dibuktikan menghasilkan 120, 70, 12, 12.0, dan 30.0.
Pembeda overload adalah jumlah parameter; nilai `4.0` tidak cocok dengan overload `(int,int)` maupun `(int,int,int)`, sehingga overload resolution menghasilkan error kompilasi.

## Tugas 2
Kode berada pada `JOBSHEET7/tugas2`. Dosen memakai `super.makan()` sehingga mencetak makanan Manusia lalu tambahan kantin fakultas. Mahasiswa tidak memakai `super.makan()`.

## Tugas 3
| Aspek | Overloading | Overriding |
|---|---|---|
| Lokasi | Satu class atau inheritance | Subclass terhadap superclass |
| Signature | Harus parameter berbeda | Nama dan parameter sama |
| Tipe kembalian | Boleh berbeda | Sama/covariant |
| Access modifier | Bebas relatif | Tidak boleh lebih sempit |
| Peran @Override | Tidak relevan | Mencegah kesalahan signature |
