
/*
Koç Burcu : 21 Mart - 20 Nisan
Boğa Burcu : 21 Nisan - 21 Mayıs
İkizler Burcu : 22 Mayıs - 22 Haziran
Yengeç Burcu : 23 Haziran - 22 Temmuz
Aslan Burcu : 23 Temmuz - 22 Ağustos
Başak Burcu : 23 Ağustos - 22 Eylül
Terazi Burcu : 23 Eylül - 22 Ekim
Akrep Burcu : 23 Ekim - 21 Kasım
Yay Burcu : 22 Kasım - 21 Aralık
Oğlak Burcu : 22 Aralık - 21 Ocak
Kova Burcu : 22 Ocak - 19 Şubat
Balık Burcu : 20 Şubat - 20 Mart
Ödev
Aynı örneği switch-case kullanmadan yapınız.
 */
import java.util.Scanner;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String burc = "";
        boolean isError = false;
        int day = 0, month = 0;

        System.out.println("Lütfen Dogdugunuz Ayı giriniz (1-12):");
        month = input.nextInt();

        System.out.println("Lütfen Dogdugunuz günü giriniz (1-31):");
        day = input.nextInt();



        // Ay 1: Ocak
        if (month == 1) {
            if (day >= 1 && day <= 31) {
                if (day >= 22) {
                    burc = "Kova";
                } else {
                    burc = "Oğlak";
                }
            } else {
                isError = true;
            }
        }
        // Ay 2: Şubat
        else if (month == 2) {
            if (day >= 1 && day <= 29) {
                if (day >= 20) { // 20 Şubat sonrası
                    burc = "Balık";
                } else { // 19 Şubat öncesi
                    burc = "Kova";
                }
            } else {
                isError = true;
            }
        }
        // Ay 3:
        else if (month == 3) {
            if (day >= 1 && day <= 31) {
                if (day >= 21) {
                    burc = "Koç";
                } else {
                    burc = "Balık";
                }
            } else {
                isError = true;
            }
        }
        // Ay 4:
        else if (month == 4) {
            if (day >= 1 && day <= 30) {
                if (day >= 21) {
                    burc = "Boğa";
                } else {
                    burc = "Koç";
                }
            } else {
                isError = true;
            }
        }
        // Ay 5:
        else if (month == 5) {
            if (day >= 1 && day <= 31) {
                if (day >= 22) {
                    burc = "İkizler";
                } else {
                    burc = "Boğa";
                }
            } else {
                isError = true;
            }
        }
        // Ay 6:
        else if (month == 6) {
            if (day >= 1 && day <= 30) {
                if (day >= 23) { // 23 Haziran sonrası
                    burc = "Yengeç";
                } else { // 22 Haziran öncesi
                    burc = "İkizler";
                }
            } else {
                isError = true;
            }
        }
        // Ay 7:
        else if (month == 7) {
            if (day >= 1 && day <= 31) {
                if (day >= 23) { // 23 Temmuz sonrası
                    burc = "Aslan";
                } else { // 22 Temmuz öncesi
                    burc = "Yengeç";
                }
            } else {
                isError = true;
            }
        }
        // Ay 8:
        else if (month == 8) {
            if (day >= 1 && day <= 31) {
                if (day >= 23) { // 23 Ağustos sonrası
                    burc = "Başak";
                } else { // 22 Ağustos öncesi
                    burc = "Aslan";
                }
            } else {
                isError = true;
            }
        }
        // Ay 9:
        else if (month == 9) {
            if (day >= 1 && day <= 30) {
                if (day >= 23) { // 23 Eylül sonrası
                    burc = "Terazi";
                } else { // 22 Eylül öncesi
                    burc = "Başak";
                }
            } else {
                isError = true;
            }
        }
        // Ay 10:
        else if (month == 10) {
            if (day >= 1 && day <= 31) {
                if (day >= 23) { // 23 Ekim sonrası
                    burc = "Akrep";
                } else { // 22 Ekim öncesi
                    burc = "Terazi";
                }
            } else {
                isError = true;
            }
        }
        // Ay 11:
        else if (month == 11) {
            if (day >= 1 && day <= 30) {
                if (day >= 22) { // 22 Kasım sonrası
                    burc = "Yay";
                } else { // 21 Kasım öncesi
                    burc = "Akrep";
                }
            } else {
                isError = true;
            }
        }
        // Ay 12:
        else if (month == 12) {
            if (day >= 1 && day <= 31) {
                if (day >= 22) { // 22 Aralık sonrası
                    burc = "Oğlak";
                } else { // 21 Aralık öncesi
                    burc = "Yay";
                }
          } else {
                isError = true;
            }
        }
        // Girilen ay 1-12 aralığında değilse
        else {
            isError = true;
        }

        // Sonuç
        if (isError) {
            System.out.println("Hata: Girilen gün, ilgili ay için geçerli değildir.");
        } else {
            System.out.println("Burcunuz: " + burc);
        }

        input.close();
    }
}