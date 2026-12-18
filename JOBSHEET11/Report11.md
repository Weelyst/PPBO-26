# Jobsheet 11 - SOLID dan Collections

**Nama:** Averose Arthur Rahman  
**Kelas:** TI-2G

## Struktur proyek
Semua kode berada pada:

```text
JOBSHEET11/src/id/ac/polinema/
```

## Implementasi
- Customer, Account, SavingsAccount, CheckingAccount, dan exception khusus.
- LinkedHashMap/Map telah diganti dari array pada tahap Collections.
- Transaction dan enum mencatat deposit/withdraw.
- AccountRepository dan InMemoryAccountRepository menerapkan DIP.
- BusinessAccount dibangun sebagai perluasan tanpa mengubah Account atau Bank.

## Hasil BusinessAccount
Output tambahan yang dibuktikan:

```text
A004 monthly fee: 0.0
A004 - Budi - balance: 2000000.0
Account type: Business
```

Tidak ada baris interest untuk A004 karena BusinessAccount tidak mengimplementasi InterestBearing.

## Jawaban SOLID
### OCP dan LSP
Account dan Bank tidak diubah setelah BusinessAccount ditambahkan. Bank memproses Account secara polimorfik dan setiap subclass memenuhi kontrak monthlyFee.

### ISP
Kemampuan bunga dipisahkan ke interface InterestBearing satu method. CheckingAccount dan BusinessAccount tidak dipaksa mengimplementasikannya.

### DIP
Bank bergantung pada interface AccountRepository. Implementasi penyimpanan dapat diganti ke database tanpa mengubah Bank.
