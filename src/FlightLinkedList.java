public class FlightLinkedList {

    class Node {
        Flight flight;
        Node next;

        Node(Flight flight){
            this.flight = flight;
        }
    }

    private Node head;

    public void insertAtTail(Flight flight){

        Node newNode = new Node(flight);

        if(head == null){
            head = newNode;
            return;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void displayFlights(){

        Node temp = head;

        while(temp != null){
            System.out.println(temp.flight);
            temp = temp.next;
        }
    }

    public void deleteByFlightID(String id){

        if(head == null)
            return;

        if(head.flight.flightId.equals(id)){
            head = head.next;
            return;
        }

        Node temp = head;

        while(temp.next != null){

            if(temp.next.flight.flightId.equals(id)){
                temp.next = temp.next.next;
                return;
            }

            temp = temp.next;
        }
    }
}