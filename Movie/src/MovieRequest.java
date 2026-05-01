public class MovieRequest {

    private User user;
    private Movie movie;
    private String requestStatus;

    public MovieRequest(User user, Movie movie) {
        this.user = user;
        this.movie = movie;
        this.requestStatus = "Beklemede";
    }

    public void printRequestInfo() {
        System.out.println("Talep Eden Kullanıcı: " + user.getName());
        System.out.println("Talep Edilen Film: " + movie.getTitle());
        System.out.println("Talep Durumu: " + requestStatus);
        System.out.println("---------------------------");
    }

    public User getUser() {
        return user;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }
}