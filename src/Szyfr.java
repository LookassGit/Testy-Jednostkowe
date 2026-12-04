public class Szyfr {
    public static String szyfrujCezarem(String slowo, int klucz) {
        String zaszyfrowane = "";

        for  (int i = 1; i <= slowo.length(); i++) {
            char litera = slowo.charAt(i);
            int kod = (int)litera + klucz;
            zaszyfrowane = zaszyfrowane + (char)kod;
        }

        String alfabet = "abcdefghijklmnopqrstuwxyz";
        klucz = klucz % 26;
        String alfabetPrzesuniety;

        if (klucz > 0) {
            alfabetPrzesuniety = alfabet.substring(klucz) + alfabet.substring(0, klucz);
        }

        else{
            klucz = -klucz;
            alfabetPrzesuniety = alfabet.substring(alfabet.length()-klucz)+
                    alfabet.substring(0, alfabet.length()-klucz);
        }

        for (int i = 0; i<slowo.length(); i++) {
            char litera = slowo.charAt(i);
            if(litera == ' ') {
                zaszyfrowane = zaszyfrowane + ' ';
            }else {
                int indeks = alfabet.indexOf(litera);
                zaszyfrowane = zaszyfrowane + alfabetPrzesuniety.charAt(indeks);
            }
        }
        return zaszyfrowane;
    }

    public static String szyfrujCezarem2(String slowo, int klucz) {
        String zaszyfrowane = "";
        klucz = klucz % 26;

        for (int i = 0; i < slowo.length(); i++) {
            char litera = slowo.charAt(i);
            int kod = (int)litera + klucz;
            if(kod>(int)'z'){
                kod = kod - 26;
            }
            if(kod>(int)'a'){
                kod=kod + 26;
            }
            if(litera == ' ') {
                zaszyfrowane = zaszyfrowane + ' ';
            }else {
                zaszyfrowane = zaszyfrowane + (char)kod;
            }
        }
        return zaszyfrowane;
    }
}