import java.util.*;
import java.util.Arrays;

abstract class Elevator{
    protected int currentfloor;

    public  Elevator(){
        this.currentfloor = 0;
    }

    public int getCurrentFloor(){
        return currentfloor;
    }

    public abstract void moveToFloor(int floor);

}

//inheritance
class BasicElevator extends Elevator{
    public void moveToFloor(int floor) {
        System.out.println("basic elevator moving from floor " + currentfloor + " to floor " );
        currentfloor = floor;
    }
}

//inheritance + polymorphism
class SmartElevator extends Elevator {
    private Set<Integer> occupiedFloors;

    public SmartElevator(Set<Integer> occupiedFloors) {
        this.occupiedFloors = occupiedFloors;

        
    }

    public void moveToFloor(int floor) {
        System.out.println("Elevator starting floor: " + currentfloor);
        for(int f = currentfloor+1; f <= floor; f++){
            if(occupiedFloors.contains(f)){
                System.out.println("Floor " + f + " is occupied, skipping.");
            } else {
                System.out.println("Moving to floor " + f);
                currentfloor = f;
            }
        }
    }
}

class ElevatorController {
    private List<Elevator> elevators;

    public ElevatorController() {
        elevators = new ArrayList<>();
    }

    public void addElevator(Elevator elevator) {
        elevators.add(elevator);
    }

    public void moveElevator(int index, int floor) {
        elevators.get(index).moveToFloor(floor);
    }
}

public class elevator {
    public static void main(String[] args){
        ElevatorController controller = new ElevatorController();

        Elevator basic = new BasicElevator();
        Elevator smart = new SmartElevator(new HashSet<>(Arrays.asList(2, 4, 6)));

        controller.addElevator(basic);
        controller.addElevator(smart);

        System.out.println("--- Move Basic Elevator to Floor 5 ---");
        controller.moveElevator(0, 5);

        System.out.println("\n--- Move Smart Elevator to Floor 6 ---");
        controller.moveElevator(1, 6);

    }

    
}
