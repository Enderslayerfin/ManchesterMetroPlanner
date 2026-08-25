

public class JourneyCreator 
{
    

    //create a station array to store all the station data
    Station [] stations = new Station[100];

    //create a matrix to apply Dijkstras algorithm to it
    GraphCreator matrix;

    //get the route origin and destinations
    Station routeOrigin;
    Station routeDest;

    Double time = null;
    
    public JourneyCreator()
    {

    }

    public void importStationData(Station[] stationddata)
    {
        stations = stationddata;
        matrix = new GraphCreator(stationddata);
        //check all the data has been correctly entered into the matrix
        matrix.printMatrix();
    }

    public int[] shortestPath(String origin, String destination)
    {
        GraphCreator matrixdupe = matrix;
        int originIndex = -1;
        int destIndex = -1;
        time = null;

        for (int i = 0; i < stations.length && stations != null; i++) 
        {
            if (origin.compareTo(stations[i].getStationName()) == 0) 
            {
                //found the station origin index
                routeOrigin = stations[i];
                originIndex = i;
            }
            if (destination.compareTo(stations[i].getStationName()) == 0) 
            {
                //found the station destination index
                routeDest = stations[i];
                destIndex = i;
            }
            if (originIndex != -1 && destIndex != -1) 
            {
                //both stations have been found   
                i = stations.length;  
            }
        }
        
        DjikstrasAlgorithm alg = new DjikstrasAlgorithm(routeOrigin, routeDest, matrixdupe, originIndex, destIndex, stations);
        int[] path = alg.getPath();
        time = alg.getTime();
        Double[] timediffs = alg.getTimeDifference();
        System.out.println(time);
        //-----debug print
        for (int i = 0; i < path.length; i++) {
            System.out.println(path[i]);
        }
        for (int i = 0; i < timediffs.length; i++) {
            System.out.println(timediffs[i]);
        }
        

        

        return path;

    }

    public GraphCreator getGraphObject()
    {
        return matrix;
    }

    public Double getTime(){return time;}
}
