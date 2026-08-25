import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVData 
{
    int numLocations = 0;
    List<String> locationsList = new ArrayList<String>();
    List<String> startPoints = new ArrayList<String>();
    List<String> endPoints = new ArrayList<String>();
    List<String> lineColour = new ArrayList<String>();
    List<Double> travelTime = new ArrayList<Double>();
    Station[] stations = new Station[100];

    public CSVData()
    {
        String file = "csvs/Metrolink_times_linecolour.csv";
        BufferedReader reader = null;
        String line = "";
        int lineNum = 0;

    
        try
        {
            reader = new BufferedReader(new FileReader(file));
            
            while((line = reader.readLine()) != null)
            {
                lineNum ++;
                System.out.println(line);
                String[] row = line.split(",");
                
                System.out.println(row.length);
                for (int index = 0; index < row.length; index++)
                {
                    //add locations - in csv is the To row
                    if (index == 0 && lineNum != 1) 
                    {
                        startPoints.add(row[index]);
                        //check for duplicates
                        if (!(locationsList.contains(row[index]))) 
                        {
                            //station name 
                            locationsList.add(row[index]);  
                            numLocations ++;
                        }
                         
                    }
                    if (index == 1 && lineNum != 1) 
                    {
                        //locations - the from row
                        endPoints.add(row[index]);   
                    }
                    if (index == 2 && lineNum != 1) 
                    {
                        //linecolour
                        lineColour.add(row[index]);    
                    }
                    if (index == 3 && lineNum != 1) 
                    {
                        //time taken
                        travelTime.add(Double.valueOf(row[index]));    
                    }
                    
                }
                
                //add all station data - first we need to find the next free index:
                
                int freeIndex = findFreeIndex();

                //now we know the next avaliable station, we can add the row into it.
                //check to see if the station already exists:
                //if it does we can use that index as our current index and continue to add the data
                boolean changed = false;
                for (int i = 0; stations[i] != null && i < stations.length && changed == false; i++) 
                {
                    if (stations[i].getStationName().compareTo(row[0]) == 0) 
                    {
                        

                        //row[0] is the column i will use for the names of stations
                        freeIndex = i;    
                        //add the new data to the existing station, in this case it would be the dest, line colour and time it takes
                        stations[freeIndex].addDestination(row[1], row[2], Double.valueOf(row[3]));

                        

                        changed = true;
                    }
                    
                    
                }
                
                //if not we add it as a new station:
                if(lineNum != 1 && changed == false)
                {
                    stations[freeIndex] = new Station(row[0], row[1], row[2], Double.valueOf(row[3]));
                    changed = true;
                }

                Boolean changed2 = false;
                freeIndex = findFreeIndex();
                //need to add the current station as a destination for this stations destination station:
                for(int x = 0; stations[x] != null && x < stations.length && changed2 == false; x++)
                {
                    if (stations[x].getStationName().compareTo(row[1]) == 0) 
                    {
                        stations[x].addDestination(row[0], row[2], Double.valueOf(row[3])); 
                        changed2 = true;   
                    }
                }
                if (lineNum != 1 && changed2 == false ) 
                {
                    stations[freeIndex] = new Station(row[1], row[0], row[2], Double.valueOf(row[3]));
                    changed2 = true;    
                }
                
            }
            System.out.println(locationsList.size());
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            try {
                reader.close();
            } catch (IOException e) {
                
                e.printStackTrace();
            }
        }
        
        
        

    }

    public int findFreeIndex()
    {
        int freeIndex = -1;
        int currentIndex = 0;
        while (freeIndex == -1 && currentIndex < stations.length) 
        {
            if (stations[currentIndex] != null) 
            {
                currentIndex ++;    
            }
            else
            {
                freeIndex = currentIndex;
            }
        }
        return freeIndex;
    }

    public String [] getValidLocations()
    {
        String [] locationsArr = new String[locationsList.size()];
        locationsArr = locationsList.toArray(locationsArr);
        sortArray(locationsArr);
        return locationsArr;
    }

    public void sortArray(String[] array)
    {
        int currentPos;
        int minIndex = 0;
        for(currentPos = 0; currentPos < array.length; currentPos++)
        {
            for (int i = currentPos; i < array.length; i++) 
            {
                if (array[i].compareTo(array[minIndex]) < 0) //the string contained in array[i] comes before the string contained in array[minIndex]
                {
                    minIndex = i;
                }
            }
            if (minIndex != currentPos) 
            {
                //swap contents of min index and current pos:
                String temp = array[currentPos];
                array[currentPos] = array[minIndex];
                array[minIndex] = temp;
            }
        }
    }

    /**
     * Checks if a location is within the valid locations list - returns true or false.
     * @param location - the input to test
     * @return - true or false based on if locations is found in valid locations
     */

    public boolean checkValidLocations(String location)
    {
        //check if location is within ValidLocations array
        if (locationsList.contains(location)) {
            return true;
        }

        return false;
    }
    public String[] getStartPoints()
    {
        String[] arr = new String[startPoints.size()];
        startPoints.toArray(arr);
        return arr;
    }
    public String[] getEndPoints()
    {
        String[] arr = new String[endPoints.size()];
        endPoints.toArray(arr);
        return arr;
    }
    public String[] getLineColours()
    {
        String[] arr = new String[lineColour.size()];
        lineColour.toArray(arr);
        return arr;
    }
    public Double[] getTimeTaken()
    {
        Double[] arr = new Double[travelTime.size()];
        travelTime.toArray(arr);
        return arr;
    }
    public Station[] exportStationData()
    {
        return stations;
    }

}
