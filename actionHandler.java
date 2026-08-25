import javax.swing.JButton;
import javax.swing.JComboBox;

public class actionHandler 
{
    CSVData csvData;
    JComboBox<String> sourceBox = new JComboBox<String>();
    JButton sourceButton = new JButton();
    String currentOrigin = "";
    String currentDest = "";

    public actionHandler()
    {
        
    }
    public actionHandler(CSVData data, JComboBox<String> source)
    {
        csvData = data;
        sourceBox = source;
    }
    public actionHandler(CSVData data, JButton source)
    {
        csvData = data;
        sourceButton = source;
    }


    



    //-----------BUTTON FUNCTIONS
    public boolean ManualSearchButton(String originQuery, String destinationQuery)
    {
        if (csvData.checkValidLocations(originQuery) == true && csvData.checkValidLocations(destinationQuery) == true) 
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public int[] confirmRoute(String origin, String dest, JourneyCreator obj)
    {
        //now we have the correct origin and destination we can send the data to the journey creator class and by extension the djikstras algorithm implementation
        currentOrigin = origin;
        currentDest = dest;
        int[] pathIndexes = obj.shortestPath(origin, dest);
        
        return pathIndexes;
    }
    public String getOrigin(){return currentOrigin;}
    public String getDest(){return currentDest;}
}
