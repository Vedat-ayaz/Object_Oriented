import java.util.ArrayList;
import java.util.List;

public class User {

    private String userId;
    private String name;
    private List<Movie> purchasedMovies;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.purchasedMovies = new ArrayList<>();
    }

    public void buyMovie(Movie movie) {
        if (movie.isAvailable()) {
            purchasedMovies.add(movie);
            System.out.println(name + " filmi satın aldı: " + movie.getTitle());
            System.out.println("Ödenen ücret: " + movie.getPurchasePrice() + " TL");
        } else {
            System.out.println(movie.getTitle() + " mevcut değil. Satın alma yapılamaz.");
        }
    }

    public MovieRequest requestMovie(Movie movie) {
        if (!movie.isAvailable()) {
            MovieRequest request = new MovieRequest(this, movie);
            System.out.println(name + " şu filmi talep etti: " + movie.getTitle());
            return request;
        } else {
            System.out.println(movie.getTitle() + " zaten mevcut. Talep oluşturulmadı.");
            return null;
        }
    }

    public void printPurchasedMovies() {
        System.out.println(name + " tarafından satın alınan filmler:");

        if (purchasedMovies.isEmpty()) {
            System.out.println("Satın alınan film yok.");
        } else {
            for (Movie movie : purchasedMovies) {
                System.out.println("- " + movie.getTitle());
            }
        }
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }
}