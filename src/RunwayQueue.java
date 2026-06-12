import java.util.LinkedList;
import java.util.Queue;

public class RunwayQueue {

    private Queue<Flight> queue = new LinkedList<>();

    public void addFlight(Flight flight) {
        queue.offer(flight);
    }

    public Flight processFlight() {
        return queue.poll();
    }

    public void displayQueue() {
        if(queue.isEmpty()){
            System.out.println("No flights in runway queue.");
            return;
        }

        for(Flight f : queue){
            System.out.println(f);
        }
    }
}