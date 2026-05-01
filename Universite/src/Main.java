public class Main {

    public static void main(String[] args) {

        Universite universite = new Universite();

        Siniflik siniflik1 = new Siniflik();
        Siniflik siniflik2 = new Siniflik();

        CalismaOfisi ofis1 = new CalismaOfisi();
        CalismaOfisi ofis2 = new CalismaOfisi();

        Departman departman = new Departman();

        Profesor profesor = new Profesor(ofis1);
        Memur memur = new Memur(ofis2);

        departman.ofisEkle(ofis1);
        departman.ofisEkle(ofis2);

        universite.siniflikEkle(siniflik1);
        universite.siniflikEkle(siniflik2);

        universite.calismaOfisiEkle(ofis1);
        universite.calismaOfisiEkle(ofis2);

        universite.departmanEkle(departman);

        universite.calisanEkle(profesor);
        universite.calisanEkle(memur);

        universite.bilgileriYazdir();

        System.out.println("Departmana ait ofis sayisi: " + departman.getOfisSayisi());
    }
}