public class GraphCreator 
{
    //one matrix will be used for time info and the other for the coresponding line that time was from
    Double[][] timeMatrix = new Double[100][100];
    String[][] lineMatrix = new String[100][100];
    int [][] connectionMatrix = new int[100][100];
    int len = 0;

    public void connectionGraphCreator(Station [] stations)
    {
        //this matrix will represent how many parralel edges each node has 
        //iterate through every station:
        for (int i = 0; i < stations.length && stations[i] != null; i++) 
        {
            String[] destinations = stations[i].getValidDestinations();

            //now we have valid destinations we need to count each occurence of the destinations:
            for (int j = 0; j < destinations.length && destinations[j] != null; j++) 
            {
                String currentDestination = destinations[j];
                int count = 0;
                for (int k = 0; k < destinations.length && destinations[k] != null; k++) 
                {
                    if (currentDestination.compareTo(destinations[k]) == 0) 
                    {
                        count ++;    
                    }
                }
                int columnIndex = -1;
                for (int k = 0; k < stations.length && stations[k] != null; k++) 
                {
                    if (currentDestination.compareTo(stations[k].getStationName()) == 0) 
                    {
                        columnIndex = k;
                        k = stations.length;    
                    }
                }
                connectionMatrix[i][columnIndex] = count;
            }

        }
    }


    public GraphCreator(Station [] stations)
    {
        /*
         * As the matrix index represents the station index which is fixed, we can use that index to understand what station corresponds to for example index 2
         * Each matrix row is the current station Node
         * Each matrix column is the nodes connections to other nodes 
         * Each matrix time will be the minimum when there is a duplicate destination 
         * The lines matrix will reflect which line was chosen as the fastest 
         */


        //iterates through every station
        for (int i = 0; i < stations.length && stations[i] != null; i++)
        {
            int sourceStationIndex = i;
            int targetStationIndex = -1; //initialise targetStationIndex to -1 as its out of bounds
            String[] dests = stations[i].getValidDestinations(); //gets all valid destinations from the node Station[i]
            
            //we have to check for null here as each getDestination returns an array of length 25 which may have null elements inside it
            for (int j = 0; j < dests.length && dests[j] != null; j++) //goes through each destination until we find the corresponding station
            {
                for (int x = 0; x < stations.length && stations[x] != null; x++) 
                {
                    if (stations[x].getStationName().compareTo(dests[j]) == 0) 
                    {
                        targetStationIndex = x;
                        x = stations.length; //essentially a break statement
                    }        
                }
                if (targetStationIndex != -1) //only want to start when target index is valid
                {
                    Double time = stations[sourceStationIndex].getValidTimes()[j];
                    String line = stations[sourceStationIndex].getValidLines()[j];
                    //add the data to the matrix but check if there is already data in the spot we want first:
                    if (timeMatrix[sourceStationIndex][targetStationIndex] != null) 
                    {
                        //there is data in it already, we want to compare whichever value is smaller and if its not the matrix data, update the matrix wth the new values:
                        if (time < timeMatrix[sourceStationIndex][targetStationIndex]) 
                        {
                            timeMatrix[sourceStationIndex][targetStationIndex] = time;
                            lineMatrix[sourceStationIndex][targetStationIndex] = line;
                            timeMatrix[targetStationIndex][sourceStationIndex] = time;
                            lineMatrix[targetStationIndex][sourceStationIndex] = line;
                        }

                    }
                    else
                    {
                        timeMatrix[sourceStationIndex][targetStationIndex] = time;
                        lineMatrix[sourceStationIndex][targetStationIndex] = line;
                        timeMatrix[targetStationIndex][sourceStationIndex] = time;
                        lineMatrix[targetStationIndex][sourceStationIndex] = line;
                    }
                }
                
                
            }
            
            

            
        }
        //fill in the non connections:
        for (int i = 0; i < timeMatrix.length && stations[i] != null; i++) {
            for (int j = 0; j < timeMatrix.length && stations[j] != null; j++) 
            {
                if (timeMatrix[i][j] == null) 
                {
                    timeMatrix[i][j] = 0.0;  
                    lineMatrix[i][j] = "";  
                }
                
            }
            
        }

        //run test to make sure stations is inputted correctly
        double epsilon = 0.000001;
        for (int i = 0; i < timeMatrix.length; i++) {
            for (int j = 0; j < timeMatrix.length && timeMatrix[i][j] != null && timeMatrix[j][i] != null; j++) 
            {
                //as this graph is undirected the matrix should be symetrical - if it isnt there will be an error thrown.
                //this is needed as you cant really compare doubles and get an expected output as computers must round them etc
                //epsilon is just a really small number and if the answer is below that threshold they can be considered the same
                if (!((timeMatrix[i][j] - timeMatrix[j][i]) < epsilon)) 
                {
                    System.out.println("Error, matrix isnt symmetrical");
                }
                
            }
            
        }
        connectionGraphCreator(stations);
        //int a= 0;

    }

    public void printMatrix()
    {
        Double [][] newMatrix = getTimeMatrix();
        String [][] stringmatrix = getLineMatrix();
        for (int i = 0; i < newMatrix.length; i++) {
            for (int j = 0; j < newMatrix.length; j++) {
                System.out.print(newMatrix[i][j] + " ");
            }
            System.out.println();
        }
        for (int i = 0; i < stringmatrix.length; i++) {
            for (int j = 0; j < stringmatrix.length; j++) {
                System.out.print(stringmatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int getLength()
    {
        len = 0;
        for (int i = 0; i < timeMatrix.length; i++) 
        {
            if (timeMatrix[i][i] == null) 
            {
                return len;
            }
            else
            {
                len++;
            }
        }
        
        return len;
    }

    public Double[][] updateTimeEntryAddition(int row, int column, Double value)
    {
        timeMatrix[row][column] = value;
        
        return timeMatrix;
    }

    public String[][] updateLineEntry(int row, int column, String lineColour)
    {
        lineMatrix[row][column] = lineColour;
        
        return lineMatrix;
    }


    public Double[][] getTimeMatrix()
    {
        Double[][] newmatrix = new Double[getLength()][getLength()];

        for (int i = 0; i < newmatrix.length; i++) {
            for (int j = 0; j < newmatrix.length; j++) {
                newmatrix[i][j] = timeMatrix[i][j];
            }
            
        }

        return newmatrix;
    }
    public String[][] getLineMatrix()
    {
        String[][] newmatrix = new String[getLength()][getLength()];
        for (int i = 0; i < newmatrix.length; i++) 
        {
            for (int j = 0; j < newmatrix.length; j++) 
            {
                newmatrix[i][j] = lineMatrix[i][j];
            }    
        }

        return newmatrix;
    }

    public int[][] getConnectionsMatrix()
    {
        int[][] newmatrix = new int[getLength()][getLength()];
        for (int i = 0; i < newmatrix.length; i++) 
        {
            for (int j = 0; j < newmatrix.length; j++) 
            {
                newmatrix[i][j] = connectionMatrix[i][j];
            }    
        }

        return newmatrix;
    }
}
