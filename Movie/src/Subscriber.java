import java.util.ArrayList;
import java.util.List;

public class Subscriber extends User {

    private int credit;
    private List<Movie> rentedMovies;

    public Subscriber(String userId, String name) {
        super(userId, name);
        this.credit = 0;
        this.rentedMovies = new ArrayList<>();
    }

    public void buyCredit(int amount) {
        if (amount > 0) {
            credit += amount;
            System.out.println(getName() + " " + amount + " kredi satın aldı.");
            System.out.println("Güncel kredi: " + credit);
        } else {
            System.out.println("Kredi miktarı 0'dan büyük olmalıdır.");
        }
    }

    public void rentMovie(Movie movie) {
        if (!movie.isAvailable()) {
            System.out.println(movie.getTitle() + " mevcut değil. Kiralama yapılamaz.");
            return;
        }

        if (credit >= movie.getRentalCreditCost()) {
            rentedMovies.add(movie);
            credit -= movie.getRentalCreditCost();

            System.out.println(getName() + " filmi kiraladı: " + movie.getTitle());
            System.out.println("Düşülen kredi: " + movie.getRentalCreditCost());
            System.out.println("Kalan kredi: " + credit);
        } else {
            System.out.println("Yetersiz kredi. Kiralama yapılamadı.");
            System.out.println("Gerekli kredi: " + movie.getRentalCreditCost());
            System.out.println("Mevcut kredi: " + credit);
        }
    }

    public void printRentedMovies() {
        System.out.println(getName() + " tarafından kiralanan filmler:");

        if (rentedMovies.isEmpty()) {
            System.out.println("Kiralanan film yok.");
        } else {
            for (Movie movie : rentedMovies) {
                System.out.println("- " + movie.getTitle());
            }
        }
    }

    public int getCredit() {
        return credit;
    }
}