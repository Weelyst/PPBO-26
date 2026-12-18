package id.ac.polinema.overloading.tugas1;

public class Segitiga {
    private int sudut;

    public int getSudut() {
        return sudut;
    }

    public int sisaSudut(int sudutA) {
        if (sudutA <= 0 || sudutA >= 180) {
            throw new IllegalArgumentException("Sudut diketahui harus lebih dari 0 dan kurang dari 180");
        }
        sudut = 180 - sudutA;
        return sudut;
    }

    public int sisaSudut(int sudutA, int sudutB) {
        int jumlah = sudutA + sudutB;
        if (jumlah <= 0 || jumlah >= 180) {
            throw new IllegalArgumentException("Jumlah sudut diketahui harus lebih dari 0 dan kurang dari 180");
        }
        sudut = 180 - jumlah;
        return sudut;
    }

    public int keliling(int sisiA, int sisiB, int sisiC) {
        return sisiA + sisiB + sisiC;
    }

    public double keliling(int sisiA, int sisiB) {
        double sisiMiring = Math.sqrt(sisiA * sisiA + sisiB * sisiB);
        return sisiA + sisiB + sisiMiring;
    }
}
