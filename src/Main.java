import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RunwayQueue runwayQueue =
                new RunwayQueue();

        EmergencyQueue emergencyQueue =
                new EmergencyQueue();

        FlightLinkedList flightList =
                new FlightLinkedList();

        FlightHashMap flightMap =
                new FlightHashMap();

        AirportGraph graph =
                new AirportGraph();

        graph.addRoute("Lahore","Karachi",1200);
        graph.addRoute("Lahore","Islamabad",300);
        graph.addRoute("Islamabad","Peshawar",200);
        graph.addRoute("Karachi","Quetta",700);

        while(true){

            System.out.println("\n===== AIR TRAFFIC CONTROL =====");

            System.out.println("1. Add Flight");
            System.out.println("2. Show Runway Queue");
            System.out.println("3. Process Runway Flight");
            System.out.println("4. Add Emergency Flight");
            System.out.println("5. Process Emergency Flight");
            System.out.println("6. Show Flight Records");
            System.out.println("7. Search Flight");
            System.out.println("8. Delete Flight");
            System.out.println("9. Route Optimization");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.print("Flight ID: ");
                    String id = sc.nextLine();

                    System.out.print("Airline: ");
                    String airline = sc.nextLine();

                    System.out.print("Source: ");
                    String source = sc.nextLine();

                    System.out.print("Destination: ");
                    String destination = sc.nextLine();

                    Flight flight =
                            new Flight(
                                    id,
                                    airline,
                                    source,
                                    destination,
                                    1
                            );

                    runwayQueue.addFlight(flight);
                    flightList.insertAtTail(flight);
                    flightMap.addFlight(flight);

                    System.out.println("Flight Added.");
                    break;

                case 2:
                    runwayQueue.displayQueue();
                    break;

                case 3:

                    Flight processed =
                            runwayQueue.processFlight();

                    if(processed != null)
                        System.out.println(
                                "Processed: "
                                        + processed
                        );
                    else
                        System.out.println(
                                "Queue Empty"
                        );

                    break;

                case 4:

                    System.out.print(
                            "Emergency Flight ID: ");

                    String eid =
                            sc.nextLine();

                    Flight emergency =
                            new Flight(
                                    eid,
                                    "Emergency",
                                    "Unknown",
                                    "Unknown",
                                    3
                            );

                    emergencyQueue
                            .addEmergencyFlight(
                                    emergency
                            );

                    System.out.println(
                            "Emergency Added"
                    );

                    break;

                case 5:

                    Flight em =
                            emergencyQueue
                                    .processEmergency();

                    if(em != null)
                        System.out.println(
                                "Priority Cleared: "
                                        + em
                        );
                    else
                        System.out.println(
                                "No Emergency"
                        );

                    break;

                case 6:
                    flightList.displayFlights();
                    break;

                case 7:

                    System.out.print(
                            "Enter Flight ID: ");

                    String search =
                            sc.nextLine();

                    Flight found =
                            flightMap
                                    .searchFlight(search);

                    if(found != null)
                        System.out.println(found);
                    else
                        System.out.println(
                                "Flight Not Found"
                        );

                    break;

                case 8:

                    System.out.print(
                            "Enter Flight ID: ");

                    String del =
                            sc.nextLine();

                    flightList
                            .deleteByFlightID(del);

                    flightMap
                            .removeFlight(del);

                    System.out.println(
                            "Deleted Successfully"
                    );

                    break;

                case 9:

                    System.out.print(
                            "Enter Start Airport: ");

                    String start =
                            sc.nextLine();

                    graph.dijkstra(start);

                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}