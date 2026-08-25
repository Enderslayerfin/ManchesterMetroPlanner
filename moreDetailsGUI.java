import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.*;
import javax.swing.border.Border;



public class moreDetailsGUI 
{
    Station [] stations;
    int [] path;
    GraphCreator graphs;
    String[][] lineMatrix;
    JourneyCreator graphObj;

    //-------------BORDERS------------------
    Border parentBorder = BorderFactory.createEmptyBorder(10, 10, 10, 10);

    //-------------PANELS-------------------
    JFrame mainWindow;
    JPanel mainPanel;

    //content panels
    JTextPane textPane = new JTextPane();

    public void appendText(JTextPane obj, String text)
    {
        String oldText = obj.getText();
        
        obj.setText(oldText.concat(text));
    }

    public moreDetailsGUI(Station[] stations, int[] pathIndexes, JourneyCreator graphObj)
    {
        this.graphObj = graphObj;
        this.stations = stations;
        this.path = pathIndexes;
        this.graphs = graphObj.getGraphObject();
        lineMatrix = graphs.getLineMatrix();

        //init GUI
        initParentPanels();
        initContentPanels();

        addPanels();
        mainWindow.setVisible(true);
    }

    public void initParentPanels()
    {
        Dimension windowSize = new Dimension(1000, 1000);
        mainWindow = new JFrame("Route Details...");

        mainWindow.setSize(windowSize);
        mainWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //mainWindow.setAlwaysOnTop(true);
        mainWindow.setResizable(false);

        mainPanel = new JPanel();
        mainPanel.setBorder(parentBorder);
        mainPanel.setBackground(Color.DARK_GRAY);

    }

    

    public void textDisplayer()
    {
        int changesCount = 0;
        String currentPath = "";
        Font defaultFont = new Font("Arial", Font.ITALIC, 20);
        
        textPane.setFont(defaultFont);

        //setup the text displayer:
        //as the path is from dest to source we want to go in reverse order
        for (int i = path.length - 1; i >= 0; i--) 
        {
            
            if (i == path.length - 1) 
            {
                //first runthrough - put a title at the top so the user knows what route they are on
                
                
                appendText(textPane, ("Shortest path from: " + stations[path[i]].getStationName() + " To: " + stations[path[0]].getStationName() + ".\n"));
                
                currentPath = lineMatrix[path[i]][path[i - 1]];
                
            }
            
            if (i - 1  >= 0) 
            {
                
                if (!(lineMatrix[path[i]][path[i - 1]].compareTo(currentPath) == 0) && i != path.length - 1) 
                {
                    
                    appendText(textPane , ("*** Change to the " + lineMatrix[path[i]][path[i-1]] + " line. ***\n"));  
                    currentPath = lineMatrix[path[i]][path[i - 1]];  
                    changesCount++;
                }
                //print the station name [i][j] + line it is on
                
                appendText(textPane , ("- " + stations[path[i]].getStationName() + " To: " + stations[path[i - 1]].getStationName() + " Via: " + lineMatrix[path[i]][path[i - 1]] + ".\n"));
            }
            
            if (i == 0) 
            {
                
                appendText(textPane , ("Total time taken: " + graphObj.getTime() + ". \n"));   
                appendText(textPane , ("Total changes: " + changesCount + ". \n")); 
            }
            
        }
    }

    public void initContentPanels()
    {
        //the textPane that will display the route details:
        textPane.setEditable(false);
        
        textDisplayer();
        

    }

    public void addPanels()
    {
        mainPanel.add(textPane);



        //parent panels
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainWindow.setContentPane(mainPanel);
    }

}
