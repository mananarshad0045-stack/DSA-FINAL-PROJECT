import java.util.PriorityQueue;

public class EmergencyQueue {

    private PriorityQueue<Flight> emergencyFlights =
            new PriorityQueue<>(
                    (a,b) -> b.priority - a.priority
            );

    public void addEmergencyFlight(Flight flight){
        emergencyFlights.offer(flight);
    }

    public Flight processEmergency(){
        return emergencyFlights.poll();
    }

    public void displayEmergencyFlights(){

        if(emergencyFlights.isEmpty()){
            System.out.println("No emergency flights.");
            return;
        }

        for(Flight f : emergencyFlights){
            System.out.println(f);
        }
    }
}