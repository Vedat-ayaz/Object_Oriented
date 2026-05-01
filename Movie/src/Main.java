public class Main {

    public static void main(String[] args) {

        MovieStore store = new MovieStore();

        Movie movie1 = new Movie("M001", "Inception", "Bilim Kurgu", 120.0, 15, true);
        Movie movie2 = new Movie("M002", "Interstellar", "Bilim Kurgu", 150.0, 20, true);
        Movie movie3 = new Movie("M003", "The Godfather", "Dram", 100.0, 10, false);

        store.addMovie(movie1);
        store.addMovie(movie2);
        store.addMovie(movie3);

        User normalUser = new User("U001", "Ahmet");
        Subscriber subscriber = new Subscriber("S001", "Mehmet");

        System.out.println("===== TÜM FİLMLER =====");
        store.listMovies();

        System.out.println("===== NORMAL KULLANICI FİLM SATIN ALIR =====");
        normalUser.buyMovie(movie1);

        System.out.println();

        System.out.println("===== ABONE KULLANICI KREDİ SATIN ALIR =====");
        subscriber.buyCredit(30);

        System.out.println();

        System.out.println("===== ABONE KULLANICI FİLM KİRALAR =====");
        subscriber.rentMovie(movie2);

        System.out.println();

        System.out.println("===== NORMAL KULLANICI MEVCUT OLMAYAN FİLMİ TALEP EDER =====");
        MovieRequest request = normalUser.requestMovie(movie3);
        store.addRequest(request);

        System.out.println();

        System.out.println("===== FİLM TALEPLERİ =====");
        store.listRequests();

        System.out.println();

        System.out.println("===== FİLMLER İSME GÖRE SIRALANIR =====");
        store.sortMoviesByTitle();
        store.listMovies();
    }
}
