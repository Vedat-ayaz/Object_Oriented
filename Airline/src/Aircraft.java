public class Aircraft {

    private String aircraftId;
    private AircraftStatus status;
    private AircraftType aircraftType;

    public Aircraft(String aircraftId, AircraftStatus status, AircraftType aircraftType) {
        this.aircraftId = aircraftId;
        this.status = status;
        this.aircraftType = aircraftType;
    }

    public boolean isAvailable() {
        return status == AircraftStatus.ACTIVE;
    }

    public String getAircraftId() {
        return aircraftId;
    }

    public AircraftStatus getStatus() {
        return status;
    }

    public AircraftType getAircraftType() {
        return aircraftType;
    }

    public void setStatus(AircraftStatus status) {
        this.status = status;
    }
}