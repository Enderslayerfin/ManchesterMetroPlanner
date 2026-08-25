import java.util.ArrayList;

public class DjikstrasAlgorithm 
{
    //parsed attributes:
    Station[] stations;
    GraphCreator matrix;
    Station rootNode;
    Station endNode;
    int oIndex;
    int dIndex;

    Double[][] matrixTimeArray;
    String[][] matrixLineArray;
    int[][] matrixConnectionsArray;
    
    String lastLineColour = "";
    String lastStationName = "";
    
    //dijkstras alg arrays
    int [] visitedNodes;
    Double[] distanceToSource;
    int [] parentNodes;
    String [] parentLines;
    
    //final paths
    int[] pathAsFixedArray;
    ArrayList<Integer> shortestPath = new ArrayList<Integer>();
    //backtracking through dijkstras for the shortest time
    int currentNodeIndex = -1;
    Double shortestTime = null;

    public DjikstrasAlgorithm(Station rootNode, Station endNode, GraphCreator matrix, int OIndex, int DIndex, Station[] stations)
    {
        this.stations = stations;
        this.matrix = matrix;
        this.endNode = endNode;
        this.rootNode = rootNode;
        oIndex = OIndex;
        dIndex = DIndex;
        shortestTime = null;

        visitedNodes = new int[matrix.getLength()];
        distanceToSource = new Double[matrix.getLength()];
        parentNodes = new int[matrix.getLength()];
        parentLines = new String[matrix.getLength()];
        matrixTimeArray = matrix.getTimeMatrix();
        matrixLineArray = matrix.getLineMatrix();
        matrixConnectionsArray = matrix.getConnectionsMatrix();


        //add all the nodes to the unvisited list -- Dijkstras setup
        for (int i = 0; i < visitedNodes.length; i++) 
        {
            if (stations[i] != null) 
            {
                   
                //set all distances to infinity if not source node:
                if(i == OIndex)
                {
                    distanceToSource[i] = 0.0;
                }
                else
                {
                    distanceToSource[i] = Double.POSITIVE_INFINITY;
                    visitedNodes[i] = 0; //1 to denote that it is still in that list 
                }
                
            }
        }

        

        //debug line System.out.println(visitedNodes.length);

        //do the algorithm
        distanceFiller();
        
        
        //debug print line:
        for (int x = 0; x < distanceToSource.length; x++) 
        {
            
            System.out.println(x + "   " + distanceToSource[x] + " " + parentNodes[x]);
            
        }
        System.out.println(distanceToSource[OIndex]+ " "+ parentNodes[OIndex]);



    }

    public void distanceFiller()
    {
        
        int currentIndex = 0;
        int minIndex = 0;
        Double minValue = Double.POSITIVE_INFINITY;
        
        //start at the minimum unvisited node:
        for(currentIndex=0; currentIndex < distanceToSource.length; currentIndex++)
        {
            if (distanceToSource[currentIndex] < minValue && visitedNodes[currentIndex] == 0) 
            {
                minValue = distanceToSource[currentIndex]; 
                minIndex = currentIndex;   
            }
        }

        //mark the source as visited:
        visitedNodes[minIndex] = 1;
        
        //now we have the minimum value we can start looking at neighbors:
        
        for(int i = 0; i < matrix.getLength(); i++)
        {
            //find all neighbors of that node:
            if (matrixTimeArray[minIndex][i] > 0.0 && !(matrixLineArray[minIndex][i].isEmpty())) 
            {
                //we can add the sourceNode's line colour to the neighbor as the parentLine:
                parentLines[i] = matrixLineArray[minIndex][i];


                if (matrixConnectionsArray[minIndex][i] > 1) 
                {
                    //min index is the index of the current(source Node) and i is the destination node index
                    parallelEdgeDistanceCalculator(stations[minIndex], stations[i], minIndex, i);
                }
                
                float matrixval = matrixTimeArray[minIndex][i].floatValue();
                float minVal = minValue.floatValue();

                
                if( (minVal + matrixval) < distanceToSource[i] )
                {
                    distanceToSource[i] = (double)(minVal + matrixval);
                    //add the parent node to the indexes of the current neighbor:
                    parentNodes[i] = minIndex;
                    
                }
                
            }
        }
        
        

        for (int i = 0; i < visitedNodes.length; i++) 
        {
            if (visitedNodes[i] == 0) 
            {
                distanceFiller();
            }
            
        }
        //int a = 0; debugline
        shortestTimePath(rootNode, endNode, matrix, oIndex, dIndex, stations);

    }


    public void parallelEdgeDistanceCalculator(Station sourceNode, Station targetNode, int sourceIndex, int targetIndex)
    {
        //STILL UNDER DEVELOPMENT..............
        //get the sourceNodes parentLine:
        String lastLine = parentLines[sourceIndex];
        int currentlySelectedIndex = -1;
        //if its null we dont care about the last line as there isnt one so we just pick the path which takes the least amount of time
        //otherwise we prioritise line colour unless time taken is specifically smaller even after adding 2.0 to the other options
        String[] validDests = sourceNode.getValidDestinations();
        String[] validLines = sourceNode.getValidLines();
        Double[] validTimes = sourceNode.getValidTimes();
        ArrayList<Integer> matchingDestinationIndexes = new ArrayList<Integer>();

        //find all destinations that match the targetNodes name:
        for (int i = 0; i < validDests.length && validDests[i] != null; i++) 
        {
            if (targetNode.getStationName().compareTo(validDests[i]) == 0) 
            {
                matchingDestinationIndexes.add(i);
            }
        }

        if (lastLine == null) 
        {
            
            for (int i = 0; i < matchingDestinationIndexes.size(); i++) 
            {
                if (currentlySelectedIndex != -1 && validTimes[matchingDestinationIndexes.get(i)] < validTimes[currentlySelectedIndex]) 
                {
                    currentlySelectedIndex = matchingDestinationIndexes.get(i);    
                }
                else if(currentlySelectedIndex == -1)
                {
                    currentlySelectedIndex = matchingDestinationIndexes.get(i);
                }
            }
            matrixTimeArray = matrix.updateTimeEntryAddition(sourceIndex, targetIndex, validTimes[currentlySelectedIndex]);
            matrixLineArray = matrix.updateLineEntry(sourceIndex, targetIndex, validLines[currentlySelectedIndex]);
        }
        else
        {
            //for each one iterate through and see if any dests are on the same line
            for (int i = 0; i < matchingDestinationIndexes.size(); i++) 
            {
                if (lastLine.compareTo(validLines[matchingDestinationIndexes.get(i)]) == 0) 
                {
                    //now see if we already have one selected, if so, take the one with the minimum time as its on the same line already
                    if (currentlySelectedIndex != -1 && validTimes[matchingDestinationIndexes.get(i)] < validTimes[currentlySelectedIndex]) 
                    {
                        currentlySelectedIndex = matchingDestinationIndexes.get(i);    
                    }
                    else if (currentlySelectedIndex == -1)
                    {
                        currentlySelectedIndex = matchingDestinationIndexes.get(i);
                    }
                }
                else
                {
                    validTimes[matchingDestinationIndexes.get(i)] += 2.0;
                }
            }

            for (int i = 0; i < matchingDestinationIndexes.size(); i++) 
            {
                
                if (currentlySelectedIndex != -1 && validTimes[matchingDestinationIndexes.get(i)] < validTimes[currentlySelectedIndex]) 
                {
                    currentlySelectedIndex = matchingDestinationIndexes.get(i);    
                }
                else if(currentlySelectedIndex == -1)
                {
                    //there were no line matches so just initialize to the first index and then find the minimum value 
                    currentlySelectedIndex = matchingDestinationIndexes.get(i);
                }
            }

            matrixTimeArray = matrix.updateTimeEntryAddition(sourceIndex, targetIndex, validTimes[currentlySelectedIndex]);
            matrixLineArray = matrix.updateLineEntry(sourceIndex, targetIndex, validLines[currentlySelectedIndex]);
        
        }
    }



        







    public void shortestTimePath(Station rootNode, Station endNode, GraphCreator matrix, int OIndex, int DIndex, Station[] stations)
    {
        System.out.println(currentNodeIndex);
        currentNodeIndex = -1;

        while (currentNodeIndex != OIndex) 
        {
            if (shortestPath.isEmpty() == true) 
            {
                currentNodeIndex = DIndex; //destination index first
                shortestTime = distanceToSource[currentNodeIndex]; //this tells us the total time taken 
                //first iteration, start at the end node and keep iterating back until you end up at the source 
                shortestPath.add(currentNodeIndex); 
                currentNodeIndex = parentNodes[currentNodeIndex];   //once added change the current node index to the parent nodes    
            }
            else
            {
                shortestPath.add(currentNodeIndex);
                currentNodeIndex = parentNodes[currentNodeIndex];
            }
                
        }
        if (currentNodeIndex == OIndex) 
        {
            shortestPath.add(currentNodeIndex);
            pathAsFixedArray = new int[shortestPath.size()];
            for(int i = 0; i < pathAsFixedArray.length; i++)
            {
                pathAsFixedArray[i] = shortestPath.get(i);
                
            }
            shortestPath.clear();

        }




        /* 
        if (currentNodeIndex == OIndex) 
        {
            shortestPath.add(currentNodeIndex);

            pathAsFixedArray = new int[shortestPath.size()];

            for(int i = 0; i < pathAsFixedArray.length; i++)
            {
                pathAsFixedArray[i] = shortestPath.get(i);
                
            }
            shortestPath.clear();
        }
        else if (shortestPath.isEmpty() == true) 
        {   
            currentNodeIndex = DIndex; //destination index first
            shortestTime = distanceToSource[currentNodeIndex]; //this tells us the total time taken 
            //first iteration, start at the end node and keep iterating back until you end up at the source 
            shortestPath.add(currentNodeIndex); 
            currentNodeIndex = parentNodes[currentNodeIndex];   //once added change the current node index to the parent nodes
            shortestTimePath(rootNode, endNode, matrix, OIndex, DIndex, stations);
        }
        else
        {
            shortestPath.add(currentNodeIndex);
            
            currentNodeIndex = parentNodes[currentNodeIndex];

            shortestTimePath(rootNode, endNode, matrix, OIndex, DIndex, stations);
            
        }
        int a=0;
        */
    }

    public int[] getPath()
    {
        
        return pathAsFixedArray;
    }
    public Double getTime()
    {
        return shortestTime;
    }
    public Double[] getTimeDifference()
    {
        ArrayList<Double> timeDiff = new ArrayList<Double>();
        Double[] timeDiffArr;

        for (int i = 0; i < pathAsFixedArray.length; i++) 
        {
            if (i != pathAsFixedArray.length - 1) 
            {
                timeDiff.add((distanceToSource[pathAsFixedArray[i]] - distanceToSource[pathAsFixedArray[i + 1]]));    
            }
            else
            {
                timeDiff.add(distanceToSource[pathAsFixedArray[i]]);
            }
            
        }

        timeDiffArr = new Double[timeDiff.size()];
        for (int i = 0; i < timeDiffArr.length; i++) 
        {
            timeDiffArr[i] = timeDiff.get(i);
        }
        return timeDiffArr;

    }

}
