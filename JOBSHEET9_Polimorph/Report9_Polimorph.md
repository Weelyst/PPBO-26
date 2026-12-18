# Jobsheet 9 - Polimorfisme

**Nama:** Averose Arthur Rahman  
**Kelas:** TI-2G

## Percobaan 1
Turunan `Employee`: `PermanentEmployee` dan `InternshipEmployee`. Implementor `Payable`: `PermanentEmployee` dan `ElectricityBill`.

`e` dapat menunjuk dua subclass Employee, sedangkan `p` dapat menunjuk objek yang mengimplementasi Payable. Assignment ke tipe yang tidak kompatibel ditolak compiler.

Tipe referensi menentukan method/atribut yang dapat dipanggil saat kompilasi; tipe objek menentukan implementasi yang dijalankan.

## Percobaan 2
`e.getEmployeeInfo()` adalah virtual method invocation meskipun `e` bertipe Employee. JVM menjalankan override milik objek sebenarnya. `pEmp.getEmployeeInfo()` dipanggil langsung tanpa dispatch polimorfik.

`e.getSalary()` ditolak karena `Employee` tidak memiliki method `getSalary()`, meskipun objeknya saat runtime adalah `PermanentEmployee`.

## Percobaan 3
Array `Employee[]` heterogen dapat berisi seluruh subclass Employee. Array `Payable[]` dapat berisi seluruh implementor Payable. `ElectricityBill` bukan Employee sehingga tidak boleh dimasukkan ke `Employee[]`.

## Percobaan 4
Parameter `Payable` dan `Employee` menunjukkan polymorphic argument. `instanceof` memeriksa tipe objek aktual, dan downcast memberi akses ke method spesifik subclass.

Downcast tanpa kecocokan tipe dapat menyebabkan `ClassCastException`. Pemeriksaan dengan `instanceof` terlebih dahulu mencegah hal ini.

## Tugas Zombie
Package: `id.ac.polinema.polimorfisme.zombie`.

Implementasi mencakup:
- `Destroyable` interface.
- `Zombie` abstract class.
- `WalkingZombie`, `JumpingZombie`, dan `Barrier`.
- `Plant.doDestroy(Destroyable)`.
- `MainTugas1` dan `MainTugas2`.

Output 4 kali penghancuran sesuai aturan adalah Walking 42, Jumping 66, dan Barrier 64. Setelah heal pada Tugas 2: Walking 46, Jumping 92, dan Barrier 64.
