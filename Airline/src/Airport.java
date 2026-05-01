public class Airport {

    private String airportId;
    private String name;

    public Airport(String airportId, String name) {
        this.airportId = airportId;
        this.name = name;
    }

    public String getAirportId() {
        return airportId;
    }

    public String getName() {
        return name;
    }
}