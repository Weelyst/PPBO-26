# Jobsheet 6 - Inheritance

**Nama:** Averose Arthur Rahman  
**Kelas:** TI-2G

## Ringkasan
Jobsheet ini membahas inheritance, access modifier, `this` dan `super`, multilevel inheritance, konstruktor berparameter, serta overriding.

## Struktur package
- `id.ac.polinema.inheritance.percobaan1` sampai `percobaan5`
- `id.ac.polinema.inheritance.tugas1`
- `id.ac.polinema.inheritance.tugas2`

## Percobaan 1
### Jawaban
1. Langkah 5 gagal karena `ClassB` belum meng-extend `ClassA`, sehingga `x`, `y`, dan `getNilai()` tidak dikenal oleh `ClassB`.
2. Baris yang diubah: `public class ClassB extends ClassA`. `ClassA` menjadi superclass dan `ClassB` menjadi subclass.
3. Dari `ClassA`: atribut `x`, `y` dan method `getNilai()`. Dari `ClassB`: atribut `z` serta method `getNilaiZ()` dan `getJumlah()`.
4. `x` dan `y` diwariskan sebagai bagian objek `ClassB`, meskipun deklarasinya berada di `ClassA`.
5. Atribut `public` dapat diubah sembarang class, sehingga validasi/encapsulation menjadi lemah.
6. Java tidak mendukung deklarasi `extends ClassA, ClassD`. Sintaks ini menyebabkan error dan Java hanya memiliki satu superclass langsung.

## Percobaan 2
### Jawaban
1. Error terjadi pada `ClassB.java` baris ekspresi `x + y + z`: `x has private access in ClassA` dan `y has private access in ClassA`.
2. `private` hanya dapat diakses di class deklarasinya. `protected` dapat diakses subclass, sedangkan private memerlukan getter.
3. Setter `setX()` dan `setY()` adalah method public milik `ClassA`, lalu nilai disimpan pada atribut private milik `ClassA`.
4. Untuk program sungguhan, private + getter/setter lebih baik karena encapsulation tetap terjaga.
5. Di package berbeda, `protected` tetap dapat diakses oleh subclass. Member default/tanpa modifier tidak dapat diakses dari package berbeda.

## Percobaan 3
### Jawaban
1. `super.phi` dan `super.r` merujuk atribut milik `Bangun`.
2. `super` merujuk atribut superclass dan `this.t` merujuk atribut class `Tabung`.
3. `phi` dan `r` diwariskan. Jika keduanya private, `Tabung` tidak dapat mengakses langsung dan perlu getter/protected/private encapsulation.
4. Output tidak berubah karena `this.phi` tanpa shadowing pada `Tabung` tetap mengarah ke `phi` milik superclass.
5. `r = this.r = 5` milik `Tabung`, sedangkan `super.r = 10` milik `Bangun`. `super.` wajib bila perlu membedakan atribut yang namanya sama.

## Percobaan 4
### Jawaban
1. `ClassA` superclass `ClassB`; `ClassB` superclass `ClassC` sekaligus subclass `ClassA`; `ClassC` subclass paling bawah.
2. Pembuatan `ClassC` otomatis memanggil konstruktor `ClassB`, yang kemudian memanggil konstruktor `ClassA`.
3. Pemanggilan `super()` implisit tetap dijalankan meskipun tidak ditulis secara eksplisit.
4. `super()` melanggar aturan karena pemanggilan konstruktor superclass harus menjadi pernyataan pertama.
5. Urutan: (1) konstruktor `ClassC` dipanggil, (2) `super()` memanggil `ClassB`, (3) `super()` implisit/eksplisit memanggil `ClassA`, (4) output A, (5) output B, (6) output C.

## Percobaan 5
### Jawaban
1. `super(merk, memory, cpu)` mengisi `merk`, `kapasitasMemory`, dan `kecepatanCPU`. `this.printer` mengisi atribut Desktop.
2. Jika konstruktor superclass berparameter dan tidak ada konstruktor default, subclass harus memanggil `super(...)`; jika dihapus, compiler menyisipkan `super()` yang tidak tersedia.
3. Kondisi tersebut adalah overriding. Tanpa `super.showInfo()`, informasi dasar Komputer tidak dicetak.
4. Dengan `@Override`, kesalahan nama/tanda tangan ditolak compiler. Tanpa anotasi, method salah nama hanya menjadi method baru.
5. `Workstation` extends `Desktop`, meng-override `showInfo()`, memanggil `super.showInfo()`, lalu mencetak GPU. Konstruktor terpanggil: Workstation, Desktop, Komputer.

## Tugas 1 - Pegawai dan DaftarGaji
Kode berada pada package `tugas1`. Output:
```text
Budi : 1500000
Siti : 2700000
```

Jawaban analisis:
- `Dosen` adalah turunan `Pegawai`, sehingga dapat disimpan dalam `Pegawai[]`.
- Versi `getGaji()` yang dijalankan adalah override milik `Dosen`.

## Tugas 2 - TelevisiModern
Kode berada pada package `tugas2`. Channel hanya berubah pada rentang 1 sampai `jumlahChannel`; channel 150 tidak mengubah channel 20.

## Tugas 4 - Jawaban Singkat
- Is-a: inheritance, contoh Dosen adalah Pegawai. Has-a: aggregasi, DaftarGaji memiliki kumpulan Pegawai.
- `private` hanya dapat diakses class deklarasinya. `protected` dapat diakses subclass dan package yang sama. Konstruktor tidak diwariskan; subclass memanggil konstruktor superclass dengan `super(...)`.
