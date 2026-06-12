import java.util.*;

public class AirportGraph {

    private Map<String,
            List<Edge>> graph = new HashMap<>();

    static class Edge {

        String destination;
        int distance;

        Edge(String destination,
             int distance){

            this.destination = destination;
            this.distance = distance;
        }
    }

    public void addRoute(String source,
                         String destination,
                         int distance){

        graph.putIfAbsent(source,
                new ArrayList<>());

        graph.get(source)
                .add(new Edge(destination,
                        distance));
    }

    public void dijkstra(String start){

        Map<String,Integer> dist =
                new HashMap<>();

        PriorityQueue<String> pq =
                new PriorityQueue<>(
                        Comparator.comparingInt(
                                dist::get
                        )
                );

        for(String city : graph.keySet()){
            dist.put(city,
                    Integer.MAX_VALUE);
        }

        dist.put(start,0);

        pq.add(start);

        while(!pq.isEmpty()){

            String current =
                    pq.poll();

            for(Edge edge :
                    graph.getOrDefault(
                            current,
                            new ArrayList<>())){

                int newDist =
                        dist.get(current)
                                + edge.distance;

                if(newDist <
                        dist.getOrDefault(
                                edge.destination,
                                Integer.MAX_VALUE)){

                    dist.put(edge.destination,
                            newDist);

                    pq.add(edge.destination);
                }
            }
        }

        System.out.println("\nShortest Distances:");

        for(String city : dist.keySet()){
            System.out.println(
                    start + " -> " +
                            city + " = " +
                            dist.get(city)
            );
        }
    }
}