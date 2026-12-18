# Jobsheet 9 - Abstract Class dan Interface

**Nama:** Averose Arthur Rahman  
**Kelas:** TI-2G

## Percobaan 1 - Abstract Class
1. `hewanPeliharaan` bertipe `Hewan`, tetapi objek sebenarnya bisa berupa `Kucing` atau `Ikan`. Pemanggilan `bergerak()` dispatch ke override objek sebenarnya.
2. `Hewan hewan = new Hewan();` error: `Hewan is abstract; cannot be instantiated`.
3. Ikan yang menghapus `bergerak()` harus dideklarasikan abstract atau meng-override method abstract. Jika tidak, kompiler melaporkan Ikan bukan abstract dan tidak mengimplementasi `bergerak()`.
4. Menambahkan abstract method pada Ikan tanpa membuat Ikan abstract melanggar aturan bahwa concrete class wajib mengimplementasi semua abstract method.

## Percobaan 2 - Interface
1. Error awal muncul karena `Mahasiswa` biasa tidak mengimplementasi `ICumlaude`. Perbaikan: panggil sertifikat hanya untuk `Sarjana` dan `PascaSarjana`, atau buat Mahasiswa mengimplementasi interface.
2. `sarjanaCumlaude.kuliahDiKampus()` dapat dipanggil karena Sarjana mewarisi Mahasiswa.
3. Parameter bertipe `ICumlaude` hanya mengenal method `lulus()` dan `meraihIPKTinggi()`; `kuliahDiKampus()` tidak dikenali tipe referensi.
4. Menghapus `public` pada implementasi interface menghasilkan `attempting to assign weaker access privileges`; method interface harus public.

## Percobaan 3 - Multiple Interface
1. Interface method tidak boleh protected/private; method interface otomatis public abstract dan implementasi class harus public.
2. `new IBerprestasi()` error karena interface tidak dapat diinstansiasi.
3. Sarjana mengimplementasi `IBerprestasi` dengan teks NASIONAL; PascaSarjana menggunakan teks INTERNASIONAL.

## Tugas - Binatang
Implementasi berada pada package `tugas`:
- `Binatang` abstract class.
- `IHerbivora` dan `IKarnivora` interface.
- `Keledai`, `Gorilla`, dan `Singa` merupakan class konkret.

Gorilla mengimplementasikan kedua interface sekaligus dan cukup memiliki satu `displayMakan()` karena signature interface sama.

## Perbedaan abstract class dan interface
- Abstract class cocok untuk karakteristik umum bersama: atribut, konstruktor, dan method biasa.
- Interface cocok untuk kemampuan lintas hierarki yang dapat dimiliki class berbeda.
