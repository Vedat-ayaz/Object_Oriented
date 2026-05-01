import java.time.LocalDateTime;

public class Flight {

    private String flightId;

    private Airport departureAirport;
    private Airport arrivalAirport;

    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    private Aircraft aircraft;

    private Pilot pilot;
    private Pilot coPilot;

    public Flight(
            String flightId,
            Airport departureAirport,
            Airport arrivalAirport,
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            Aircraft aircraft,
            Pilot pilot,
            Pilot coPilot
    ) {
        this.flightId = flightId;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.aircraft = aircraft;
        this.pilot = pilot;
        this.coPilot = coPilot;
    }

    public void printFlightInfo() {
        System.out.println("Uçuş ID: " + flightId);
        System.out.println("Kalkış Havaalanı: " + departureAirport.getName());
        System.out.println("Varış Havaalanı: " + arrivalAirport.getName());
        System.out.println("Kalkış Saati: " + departureTime);
        System.out.println("Varış Saati: " + arrivalTime);
        System.out.println("Uçak ID: " + aircraft.getAircraftId());
        System.out.println("Uçak Tipi: " + aircraft.getAircraftType().getTypeName());
        System.out.println("Pilot: " + pilot.getName());
        System.out.println("Yardımcı Pilot: " + coPilot.getName());
    }

    public String getFlightId() {
        return flightId;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public Pilot getPilot() {
        return pilot;
    }

    public Pilot getCoPilot() {
        return coPilot;
    }
}