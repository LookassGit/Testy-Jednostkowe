public class Szyfr {
    public static String szyfrujCezarem(String slowo, int klucz) {
        String zaszyfrowane = "";
        String alfabet = "abcdefghijklmnopqrstuwxyz";
        klucz = klucz % 26;
        String alfabetPrzesuniety = alfabet.substring(klucz)+alfabet.substring(0, klucz);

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
}
