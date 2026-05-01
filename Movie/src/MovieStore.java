import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MovieStore {

    private List<Movie> movies;
    private List<MovieRequest> requests;

    public MovieStore() {
        this.movies = new ArrayList<>();
        this.requests = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void listMovies() {
        System.out.println("Film Listesi:");
        System.out.println("---------------------------");

        for (Movie movie : movies) {
            movie.printMovieInfo();
        }
    }

    public void sortMoviesByTitle() {
        movies.sort(Comparator.comparing(Movie::getTitle));
        System.out.println("Filmler isme göre sıralandı.");
    }

    public void sortMoviesByPrice() {
        movies.sort(Comparator.comparingDouble(Movie::getPurchasePrice));
        System.out.println("Filmler fiyata göre sıralandı.");
    }

    public void addRequest(MovieRequest request) {
        if (request != null) {
            requests.add(request);
        }
    }

    public void listRequests() {
        System.out.println("Film Talepleri:");
        System.out.println("---------------------------");

        if (requests.isEmpty()) {
            System.out.println("Henüz film talebi yok.");
        } else {
            for (MovieRequest request : requests) {
                request.printRequestInfo();
            }
        }
    }
}