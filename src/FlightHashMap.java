import java.util.HashMap;

public class FlightHashMap {

    private HashMap<String, Flight> map =
            new HashMap<>();

    public void addFlight(Flight flight){
        map.put(flight.flightId, flight);
    }

    public Flight searchFlight(String id){
        return map.get(id);
    }

    public void removeFlight(String id){
        map.remove(id);
    }
}