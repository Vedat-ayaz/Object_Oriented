public class Movie {

    private String movieId;
    private String title;
    private String genre;
    private double purchasePrice;
    private int rentalCreditCost;
    private boolean available;

    public Movie(String movieId, String title, String genre, double purchasePrice, int rentalCreditCost, boolean available) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.purchasePrice = purchasePrice;
        this.rentalCreditCost = rentalCreditCost;
        this.available = available;
    }

    public String getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public int getRentalCreditCost() {
        return rentalCreditCost;
    }

    public boolean isAvailable() {
        return available;
    }

    public void printMovieInfo() {
        System.out.println("Film ID: " + movieId);
        System.out.println("Film Adı: " + title);
        System.out.println("Tür: " + genre);
        System.out.println("Satın Alma Fiyatı: " + purchasePrice + " TL");
        System.out.println("Kiralama Kredi Bedeli: " + rentalCreditCost);
        System.out.println("Mevcut mu?: " + (available ? "Evet" : "Hayır"));
        System.out.println("---------------------------");
    }
}