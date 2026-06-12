public class Flight {
    String flightId;
    String airline;
    String source;
    String destination;
    int priority;

    public Flight(String flightId, String airline, String source,
                  String destination, int priority) {
        this.flightId = flightId;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return flightId + " | " + airline +
                " | " + source + " -> " + destination +
                " | Priority: " + priority;
    }
}