import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        Airline airline = new Airline("THY001", "Turkish Airlines");

        AircraftType boeing737 = new AircraftType("B737", "Boeing 737", 2);
        AircraftType airbusA320 = new AircraftType("A320", "Airbus A320", 2);

        Aircraft aircraft1 = new Aircraft("TC-JAV", AircraftStatus.ACTIVE, boeing737);
        Aircraft aircraft2 = new Aircraft("TC-AIR", AircraftStatus.UNDER_MAINTENANCE, airbusA320);

        Pilot pilot1 = new Pilot("P001", "Ahmet Yılmaz", 8);
        Pilot pilot2 = new Pilot("P002", "Mehmet Demir", 5);

        Airport airport1 = new Airport("IST", "İstanbul Havalimanı");
        Airport airport2 = new Airport("ESB", "Ankara Esenboğa Havalimanı");

        airline.addAircraft(aircraft1);
        airline.addAircraft(aircraft2);

        airline.addPilot(pilot1);
        airline.addPilot(pilot2);

        if (aircraft1.isAvailable()) {
            Flight flight1 = new Flight(
                    "TK1001",
                    airport1,
                    airport2,
                    LocalDateTime.of(2026, 5, 1, 10, 30),
                    LocalDateTime.of(2026, 5, 1, 11, 45),
                    aircraft1,
                    pilot1,
                    pilot2
            );

            airline.addFlight(flight1);

            flight1.printFlightInfo();
        } else {
            System.out.println("Uçak bakımda olduğu için uçuş oluşturulamaz.");
        }
    }
}