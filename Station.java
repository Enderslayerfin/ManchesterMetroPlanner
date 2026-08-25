
public class Station 
{
    String stationName = "";
    String[] validDestinations = new String[25];
    String[] validLines = new String[25];
    Double[] validTimes = new Double[25];

    public Station(String name, String destination, String line, Double time)
    {
        int currentIndex = 0;
        stationName = name;
        for (int i = 0; i < validDestinations.length; i++) 
        {
            if (validDestinations[i] != null) 
            {
                currentIndex++;
            }
        }
        validDestinations[currentIndex] = destination;
        validLines[currentIndex] = line;
        validTimes[currentIndex] = time;
    }
    public Station(String name, String[] destinations, String[] lines, Double[] times)
    {
        stationName = name;
        validDestinations = destinations;
        validLines = lines;
        validTimes = times;
    }

    public int addDestination(String Dest, String line, Double time)
    {
        for (int i = 0; i < validDestinations.length; i++) 
        {
            if (validDestinations[i] == null) 
            {
                validDestinations[i] = Dest;
                validLines[i] = line;
                validTimes[i] = time;
                return 1;
            }
        }
        return 0;
    }

    public void printData()
    {
        System.out.println("StationName: " + stationName);
        System.out.println("Valid destinations: ");
        for (String string : validDestinations) 
        {
            if (string != null) 
            {
                System.out.println(string);  
            }
            
        }
        System.out.println("Valid Lines: ");
        for (String string : validLines) 
        {
            if (string != null) 
            {
                System.out.println(string);  
            }
        }
        System.out.println("Valid Times: ");
        for (Double val : validTimes) 
        {
            if (val != null) 
            {
                System.out.println(val);  
            }
        }
    }

    public String getStationName() {
        return stationName;
    }
    public String[] getValidDestinations() 
    {
        return validDestinations;
    }
    public String[] getValidLines() {
        return validLines;
    }

    public String getSpecificLine(String destStationName, boolean skipFirstOccur)
    {
        String line = "";

        if (skipFirstOccur == false) 
        {
            for (int i = 0; i < validDestinations.length && validDestinations[i] != null; i++) 
            {
                if (validDestinations[i].compareTo(destStationName) == 0) 
                {
                    line = validLines[i];
                    return line;
                }
            }

            if (line.isEmpty()) 
            {
                return "-1";
            }
        }
        else
        {

        }
        

        return line;
    }

    public Double[] getValidTimes() {
        return validTimes;
    }
    public Double getSpecificTime(int index)
    {
        return validTimes[index];
    }
    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
    public void setValidDestinations(String[] validDestinations) {
        this.validDestinations = validDestinations;
    }
    public void setValidLines(String[] validLines) {
        this.validLines = validLines;
    }
    public void setValidTimes(Double[] validTimes) {
        this.validTimes = validTimes;
    }
}
