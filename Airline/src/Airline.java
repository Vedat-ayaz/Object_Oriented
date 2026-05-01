import java.util.ArrayList;
import java.util.List;

public class Airline {

    private String airlineId;
    private String name;

    private List<Aircraft> aircraftList;
    private List<Pilot> pilotList;
    private List<Flight> flightList;

    public Airline(String airlineId, String name) {
        this.airlineId = airlineId;
        this.name = name;
        this.aircraftList = new ArrayList<>();
        this.pilotList = new ArrayList<>();
        this.flightList = new ArrayList<>();
    }

    public void addAircraft(Aircraft aircraft) {
        aircraftList.add(aircraft);
    }

    public void addPilot(Pilot pilot) {
        pilotList.add(pilot);
    }

    public void addFlight(Flight flight) {
        flightList.add(flight);
    }

    public String getAirlineId() {
        return airlineId;
    }

    public String getName() {
        return name;
    }

    public List<Aircraft> getAircraftList() {
        return aircraftList;
    }

    public List<Pilot> getPilotList() {
        return pilotList;
    }

    public List<Flight> getFlightList() {
        return flightList;
    }
}