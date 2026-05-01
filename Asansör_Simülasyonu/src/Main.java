import java.util.*;

public class Main {

    public static void main(String[] args) {
        Simulator simulator = new Simulator();
        simulator.run();
    }
}

// ===================== ENUMS =====================

enum Direction {
    UP,
    DOWN,
    IDLE
}

enum ElevatorState {
    IDLE,
    MOVING,
    STOPPED,
    EMERGENCY
}

// ===================== LOGGER AND CLOCK =====================

class SimulationClock {

    private int time;

    public SimulationClock() {
        this.time = 0;
    }

    public void tick() {
        time++;
    }

    public int getTime() {
        return time;
    }
}

class EventLogger {

    private SimulationClock clock;

    public EventLogger(SimulationClock clock) {
        this.clock = clock;
    }

    public void log(String message) {
        System.out.println("[Time: " + clock.getTime() + "] " + message);
    }
}

// ===================== BUTTON ABSTRACTION =====================

abstract class Button {

    private boolean pressed;

    public Button() {
        this.pressed = false;
    }

    public void press() {
        this.pressed = true;
    }

    public boolean isPressed() {
        return pressed;
    }

    public void reset() {
        this.pressed = false;
    }
}

class CallButton extends Button {

    private int floorNumber;
    private Direction direction;

    public CallButton(int floorNumber, Direction direction) {
        this.floorNumber = floorNumber;
        this.direction = direction;
    }

    @Override
    public void press() {
        super.press();
        System.out.println(floorNumber + ". katta " + direction + " çağrı butonuna basıldı.");
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public Direction getDirection() {
        return direction;
    }
}

class DestinationButton extends Button {

    private int targetFloor;

    public DestinationButton(int targetFloor) {
        this.targetFloor = targetFloor;
    }

    @Override
    public void press() {
        super.press();
        System.out.println("Hedef kat butonuna basıldı: " + targetFloor);
    }

    public int getTargetFloor() {
        return targetFloor;
    }
}

class DoorOpenButton extends Button {

    @Override
    public void press() {
        super.press();
        System.out.println("Kapı açma butonuna basıldı.");
    }
}

class DoorCloseButton extends Button {

    @Override
    public void press() {
        super.press();
        System.out.println("Kapı kapama butonuna basıldı.");
    }
}

class EmergencyButton extends Button {

    @Override
    public void press() {
        super.press();
        System.out.println("Acil durum butonuna basıldı!");
    }
}

// ===================== DOOR, BELL, LIGHT =====================

class Door {

    private boolean open;

    public Door() {
        this.open = false;
    }

    public void open() {
        open = true;
        System.out.println("Kapı açıldı.");
    }

    public void close() {
        open = false;
        System.out.println("Kapı kapandı.");
    }

    public boolean isOpen() {
        return open;
    }
}

class ElevatorDoor extends Door {

}

class FloorDoor extends Door {

    private ArrivalBell arrivalBell;
    private SignalLight signalLight;

    public FloorDoor() {
        this.arrivalBell = new ArrivalBell();
        this.signalLight = new SignalLight();
    }

    public ArrivalBell getArrivalBell() {
        return arrivalBell;
    }

    public SignalLight getSignalLight() {
        return signalLight;
    }
}

class ArrivalBell {

    public void ring() {
        System.out.println("Varış zili çaldı.");
    }
}

class IndicatorLight {

    public void showFloor(int floor) {
        System.out.println("Asansör içi gösterge: Şu anki kat = " + floor);
    }
}

class SignalLight {

    public void showDirection(Direction direction) {
        System.out.println("Dış sinyal ışığı yönü gösteriyor: " + direction);
    }
}

// ===================== PASSENGER =====================

class Passenger {

    private int passengerId;
    private int startFloor;
    private int destinationFloor;

    public Passenger(int passengerId, int startFloor, int destinationFloor) {
        this.passengerId = passengerId;
        this.startFloor = startFloor;
        this.destinationFloor = destinationFloor;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public int getStartFloor() {
        return startFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }

    public Direction getDirection() {
        if (destinationFloor > startFloor) {
            return Direction.UP;
        } else {
            return Direction.DOWN;
        }
    }
}

// ===================== CONTROL PANEL =====================

class ControlPanel {

    private List<DestinationButton> destinationButtons;
    private DoorOpenButton doorOpenButton;
    private DoorCloseButton doorCloseButton;
    private EmergencyButton emergencyButton;

    public ControlPanel(int floorCount) {
        destinationButtons = new ArrayList<>();

        for (int i = 1; i <= floorCount; i++) {
            destinationButtons.add(new DestinationButton(i));
        }

        doorOpenButton = new DoorOpenButton();
        doorCloseButton = new DoorCloseButton();
        emergencyButton = new EmergencyButton();
    }

    public void pressDestinationButton(int targetFloor) {
        for (DestinationButton button : destinationButtons) {
            if (button.getTargetFloor() == targetFloor) {
                button.press();
                return;
            }
        }

        System.out.println("Geçersiz hedef kat: " + targetFloor);
    }

    public void pressDoorOpenButton() {
        doorOpenButton.press();
    }

    public void pressDoorCloseButton() {
        doorCloseButton.press();
    }

    public void pressEmergencyButton() {
        emergencyButton.press();
    }
}

// ===================== ELEVATOR =====================

class Elevator {

    private int elevatorId;
    private int currentFloor;
    private int capacity;
    private Direction direction;
    private ElevatorState state;
    private ElevatorDoor door;
    private ControlPanel controlPanel;
    private IndicatorLight indicatorLight;
    private List<Passenger> passengers;
    private Queue<Integer> targetFloors;
    private EventLogger logger;

    public Elevator(int elevatorId, int floorCount, EventLogger logger) {
        this.elevatorId = elevatorId;
        this.currentFloor = 1;
        this.capacity = 6;
        this.direction = Direction.IDLE;
        this.state = ElevatorState.IDLE;
        this.door = new ElevatorDoor();
        this.controlPanel = new ControlPanel(floorCount);
        this.indicatorLight = new IndicatorLight();
        this.passengers = new ArrayList<>();
        this.targetFloors = new LinkedList<>();
        this.logger = logger;
    }

    public void addTargetFloor(int floor) {
        if (!targetFloors.contains(floor)) {
            targetFloors.add(floor);
            logger.log("Asansör " + elevatorId + " için hedef kat eklendi: " + floor);
        }
    }

    public void move() {
        if (state == ElevatorState.EMERGENCY) {
            logger.log("Asansör " + elevatorId + " acil durumda, hareket edemez.");
            return;
        }

        if (targetFloors.isEmpty()) {
            state = ElevatorState.IDLE;
            direction = Direction.IDLE;
            logger.log("Asansör " + elevatorId + " beklemede.");
            return;
        }

        int targetFloor = targetFloors.peek();

        if (currentFloor < targetFloor) {
            direction = Direction.UP;
            state = ElevatorState.MOVING;
            currentFloor++;
        } else if (currentFloor > targetFloor) {
            direction = Direction.DOWN;
            state = ElevatorState.MOVING;
            currentFloor--;
        }

        indicatorLight.showFloor(currentFloor);
        logger.log("Asansör " + elevatorId + " " + direction + " yönünde hareket etti. Şu anki kat: " + currentFloor);

        if (currentFloor == targetFloor) {
            arriveAtFloor();
            targetFloors.poll();
        }
    }

    private void arriveAtFloor() {
        state = ElevatorState.STOPPED;
        logger.log("Asansör " + elevatorId + " " + currentFloor + ". kata vardı.");

        door.open();
        exitPassengers();
        door.close();

        if (targetFloors.isEmpty()) {
            state = ElevatorState.IDLE;
            direction = Direction.IDLE;
        }
    }

    public boolean boardPassenger(Passenger passenger) {
        if (passengers.size() >= capacity) {
            logger.log("Asansör " + elevatorId + " dolu. Yolcu binemedi.");
            return false;
        }

        passengers.add(passenger);
        logger.log("Yolcu " + passenger.getPassengerId() + " asansör " + elevatorId + " içine bindi.");

        controlPanel.pressDestinationButton(passenger.getDestinationFloor());
        addTargetFloor(passenger.getDestinationFloor());

        return true;
    }

    public void exitPassengers() {
        Iterator<Passenger> iterator = passengers.iterator();

        while (iterator.hasNext()) {
            Passenger passenger = iterator.next();

            if (passenger.getDestinationFloor() == currentFloor) {
                logger.log("Yolcu " + passenger.getPassengerId() + " " + currentFloor + ". katta indi.");
                iterator.remove();
            }
        }
    }

    public boolean isAvailable() {
        return state == ElevatorState.IDLE || state == ElevatorState.STOPPED;
    }

    public void emergencyStop() {
        state = ElevatorState.EMERGENCY;
        controlPanel.pressEmergencyButton();
        logger.log("Asansör " + elevatorId + " acil duruma geçti.");
    }

    public int getElevatorId() {
        return elevatorId;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public ElevatorState getState() {
        return state;
    }
}

// ===================== FLOOR =====================

class Floor {

    private int floorNumber;
    private List<FloorDoor> floorDoors;
    private List<CallButton> callButtons;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.floorDoors = new ArrayList<>();
        this.callButtons = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            floorDoors.add(new FloorDoor());
        }

        callButtons.add(new CallButton(floorNumber, Direction.UP));
        callButtons.add(new CallButton(floorNumber, Direction.DOWN));
        callButtons.add(new CallButton(floorNumber, Direction.IDLE));
    }

    public void pressCallButton(Direction direction) {
        for (CallButton button : callButtons) {
            if (button.getDirection() == direction) {
                button.press();
                return;
            }
        }
    }

    public void elevatorArrived(int elevatorIndex, Direction direction) {
        FloorDoor door = floorDoors.get(elevatorIndex);

        door.getSignalLight().showDirection(direction);
        door.getArrivalBell().ring();
        door.open();
        door.close();
    }

    public int getFloorNumber() {
        return floorNumber;
    }
}

// ===================== SCHEDULER =====================

class ElevatorScheduler {

    public Elevator assignElevator(List<Elevator> elevators, int requestedFloor, Direction direction) {
        Elevator selectedElevator = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            int distance = Math.abs(elevator.getCurrentFloor() - requestedFloor);

            if (elevator.isAvailable() && distance < minDistance) {
                minDistance = distance;
                selectedElevator = elevator;
            }
        }

        if (selectedElevator == null) {
            selectedElevator = elevators.get(0);
        }

        return selectedElevator;
    }
}

// ===================== BUILDING =====================

class Building {

    private int floorCount;
    private List<Floor> floors;
    private List<Elevator> elevators;
    private ElevatorScheduler scheduler;
    private EventLogger logger;

    public Building(int floorCount, int elevatorCount, EventLogger logger) {
        this.floorCount = floorCount;
        this.logger = logger;
        this.floors = new ArrayList<>();
        this.elevators = new ArrayList<>();
        this.scheduler = new ElevatorScheduler();

        for (int i = 1; i <= floorCount; i++) {
            floors.add(new Floor(i));
        }

        for (int i = 1; i <= elevatorCount; i++) {
            elevators.add(new Elevator(i, floorCount, logger));
        }
    }

    public void callElevator(Passenger passenger) {
        int startFloor = passenger.getStartFloor();
        Direction direction = passenger.getDirection();

        Floor floor = floors.get(startFloor - 1);
        floor.pressCallButton(direction);

        Elevator elevator = scheduler.assignElevator(elevators, startFloor, direction);

        logger.log(
                "Yolcu " + passenger.getPassengerId()
                        + " " + startFloor + ". kattan "
                        + passenger.getDestinationFloor() + ". kata gitmek istiyor."
        );

        logger.log("Scheduler asansör " + elevator.getElevatorId() + " seçti.");

        elevator.addTargetFloor(startFloor);

        while (elevator.getCurrentFloor() != startFloor) {
            elevator.move();
        }

        int elevatorIndex = elevator.getElevatorId() - 1;
        floor.elevatorArrived(elevatorIndex, elevator.getDirection());

        elevator.boardPassenger(passenger);
    }

    public void moveElevators() {
        for (Elevator elevator : elevators) {
            elevator.move();
        }
    }

    public List<Elevator> getElevators() {
        return elevators;
    }

    public int getFloorCount() {
        return floorCount;
    }
}

// ===================== PASSENGER GENERATOR =====================

class PassengerGenerator {

    private Random random;
    private int passengerCounter;
    private int floorCount;

    public PassengerGenerator(int floorCount) {
        this.random = new Random();
        this.passengerCounter = 1;
        this.floorCount = floorCount;
    }

    public Passenger generatePassenger() {
        int startFloor = random.nextInt(floorCount) + 1;
        int destinationFloor = random.nextInt(floorCount) + 1;

        while (destinationFloor == startFloor) {
            destinationFloor = random.nextInt(floorCount) + 1;
        }

        Passenger passenger = new Passenger(passengerCounter, startFloor, destinationFloor);
        passengerCounter++;

        return passenger;
    }
}

// ===================== SIMULATOR =====================

class Simulator {

    private Building building;
    private PassengerGenerator passengerGenerator;
    private SimulationClock clock;
    private EventLogger logger;

    public Simulator() {
        this.clock = new SimulationClock();
        this.logger = new EventLogger(clock);
        this.building = new Building(12, 5, logger);
        this.passengerGenerator = new PassengerGenerator(12);
    }

    public void run() {
        logger.log("Asansör simülasyonu başlatıldı.");

        for (int i = 0; i < 5; i++) {
            clock.tick();

            Passenger passenger = passengerGenerator.generatePassenger();

            logger.log("-----------------------------------");
            logger.log("Yeni yolcu oluşturuldu.");
            logger.log("Yolcu ID: " + passenger.getPassengerId());
            logger.log("Başlangıç Katı: " + passenger.getStartFloor());
            logger.log("Hedef Kat: " + passenger.getDestinationFloor());
            logger.log("Yön: " + passenger.getDirection());

            building.callElevator(passenger);

            for (int j = 0; j < 15; j++) {
                clock.tick();
                building.moveElevators();
            }
        }

        logger.log("Asansör simülasyonu sona erdi.");
    }
}