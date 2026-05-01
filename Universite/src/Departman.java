import java.util.ArrayList;
import java.util.List;

public class Departman {

    private List<CalismaOfisi> ofisler;

    public Departman() {
        this.ofisler = new ArrayList<>();
    }

    public void ofisEkle(CalismaOfisi ofis) {
        ofisler.add(ofis);
    }

    public int getOfisSayisi() {
        return ofisler.size();
    }
}