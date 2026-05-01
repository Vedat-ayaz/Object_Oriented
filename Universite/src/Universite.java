import java.util.ArrayList;
import java.util.List;

public class Universite {

    private List<Siniflik> sinifliklar;
    private List<CalismaOfisi> calismaOfisleri;
    private List<Departman> departmanlar;
    private List<Calisan> calisanlar;

    public Universite() {
        this.sinifliklar = new ArrayList<>();
        this.calismaOfisleri = new ArrayList<>();
        this.departmanlar = new ArrayList<>();
        this.calisanlar = new ArrayList<>();
    }

    public void siniflikEkle(Siniflik siniflik) {
        sinifliklar.add(siniflik);
    }

    public void calismaOfisiEkle(CalismaOfisi calismaOfisi) {
        calismaOfisleri.add(calismaOfisi);
    }

    public void departmanEkle(Departman departman) {
        departmanlar.add(departman);
    }

    public void calisanEkle(Calisan calisan) {
        calisanlar.add(calisan);
    }

    public void bilgileriYazdir() {
        System.out.println("Universite Bilgileri");
        System.out.println("Siniflik sayisi: " + sinifliklar.size());
        System.out.println("Calisma ofisi sayisi: " + calismaOfisleri.size());
        System.out.println("Departman sayisi: " + departmanlar.size());
        System.out.println("Calisan sayisi: " + calisanlar.size());
    }
}