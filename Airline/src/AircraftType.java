public class AircraftType {

    private String typeId;
    private String typeName;
    private int requiredPilotCount;

    public AircraftType(String typeId, String typeName, int requiredPilotCount) {
        this.typeId = typeId;
        this.typeName = typeName;
        this.requiredPilotCount = requiredPilotCount;
    }

    public String getTypeId() {
        return typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getRequiredPilotCount() {
        return requiredPilotCount;
    }
}