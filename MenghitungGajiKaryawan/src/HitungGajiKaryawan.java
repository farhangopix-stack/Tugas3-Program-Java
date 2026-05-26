import java.util.Scanner;
public class HitungGajiKaryawan {
    public static void main (String [] args) {
        //Deklarasi Array 
        //Array Gaji Pokok (Dalam Rupiah)
        long[]gajipokok = {
            5_000_000, //index0-Golongan A
            6_500_000, //index1-Golongan B
            9_500_000, //index2-Golongan C
        };
        //ArrayPersenLembur(dalam persen)
        double[]persenlembur = {
            30, //index0-1 jam lembur
            32, //index1-2 jam lembur
            34, //index2-3 jam lembur
            36, //index3-4 jam lembur
            38, //index4->=5 jam lembur
        };
        //input data pengguna 
        Scanner input = new Scanner(System.in);
        System.out.println("PROGRAM PENGHITUNG GAJI KARYAWAN");
        System.out.println("Masukkan Golongan (A/B/C)");
        String golongan = input.next().toUpperCase();
        System.out.println("Masukkan Jumlah Jam Lembur :");
        int jamLembur = input.nextInt();
        //proses penentuan gaji pokok
        long gajitetap = 0;
        int indexGaji = 0;
        
        //menggunakan IF untuk menentukan index array
        if(golongan.equals("A")){
            indexGaji = 0;
            gajitetap = gajipokok[indexGaji];
        }else if (golongan.equals("B")){
            indexGaji = 1;
            gajitetap = gajipokok[indexGaji];
        }else if (golongan.equals("C")){
            indexGaji = 2;
            gajitetap = gajipokok[indexGaji];
        }else{
            System.out.println("Golongan Tidak Valid");
            return;
        }
        //proses penentuan persen lembur
        double persenOvertime = 0;
        int indexLembur = 0;
        
        //Menggunakan IF untuk menentukan Index Array Lembur 
        if (jamLembur == 1){
            indexLembur = 0;
            persenOvertime = persenlembur[indexLembur];
        } else if (jamLembur == 2){
            indexLembur = 1;
            persenOvertime = persenlembur[indexLembur];
        }else if (jamLembur == 3){
            indexLembur = 2;
            persenOvertime = persenlembur[indexLembur];
        }else if (jamLembur == 4){
            indexLembur = 3;
            persenOvertime = persenlembur[indexLembur];
        }else if (jamLembur >= 5){
            indexLembur = 4;
            persenOvertime = persenlembur[indexLembur];
        }else {
            //jika 0 jam lembur
            persenOvertime = 0;
        }
        //Perhitungan Gaji Total
        //Gaji lembur = (persen/100)xGaji pokok
        double gajiLembur = (persenOvertime/100.0)*gajitetap;
        //Total Gaji = Gaji Pokok + gaji Lembur
        long totalGaji = (long)(gajitetap + gajiLembur);
        
        //Menampilkan Hasil
        System.out.println("HASIL PERHITUNGAN");
        System.out.println();
        System.out.println("Data Karyawan :");
        System.out.println("Golongan    :"+golongan);
        System.out.println("Jam Lembur  :"+jamLembur+"jam");
        System.out.println();
        System.out.println("Rincian Gaji :");
        System.out.println("Gaji Pokok  : Rp"+formatAngka(gajitetap));
        System.out.println("Index Gaji  :Array["+indexGaji+"]");
        System.out.println();
        System.out.println("KOMPONEN LEMBUR :");
        System.out.println("Persen lembur :"+persenOvertime+"%");
        System.out.println("Index Lembur  :Array["+indexLembur+"]");
        System.out.println("Gaji Lembur   : Rp"+formatAngka((long)gajiLembur));
        System.out.println();
        System.out.println("TOTAL GAJI : Rp"+formatAngka(totalGaji));
        
        input.close();
    }
        //method untuk format angka dengan titik
        public static String formatAngka(long angka){
            return String.format("%,d",angka).replace(",",".");
        
    }
}
