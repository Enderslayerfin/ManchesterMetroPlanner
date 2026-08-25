import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;
import java.awt.event.*;


/**
 * This class creates the Journey planner GUI
 */
public class JourneyPlanner implements ActionListener 
{
    ItemListener itemListener;
    CSVData csvData = new CSVData();
    JourneyCreator journeyCreator = new JourneyCreator();
    String[] validLocationsArray;
    int[] currentRoute;
    
    //LISTENERS----------------
    defaultFocusListener focusListener = new defaultFocusListener();
    
    actionHandler actionHandler;

//----------------------------------GUI ELEMENT VARIABLES-----------------------------------------------------------------

    //--------------BORDERS-----------------
    Border dropDownBorder = BorderFactory.createEmptyBorder(15, 10, 10, 10);
    Border parentBorder = BorderFactory.createEmptyBorder(10, 10, 10, 10);
    Border horizBorder = BorderFactory.createEmptyBorder(0, 0, 0, 50);

    

    //----------------PANELS------------------

    //MAIN PANELS AND WINDOW OBJECT
    JFrame mainWindow;
    JPanel mainPanel; //the parent of everything displayed on the screen

    //SUBPANELS TO HOLD EVERY UI ELEMENT
    JPanel subPanelDrop;
    JPanel subPanelExtras;

    //TITLE SUBPANELS:
    JPanel mainTitleSubPanel;
    JPanel advancedOptTitleSubPanel;

    //ROUTE SUBPANELS:
    //BASIC
    JPanel basicRoutePanel;
    //ADVANCED
    JPanel advancedRoutePanel;
    
    //OUTPUT SUBPANEL:
    JPanel outputPanel;
    JTextField outputText;

    //ADVANCED OPTION CONTAINERS:
    JPanel parentOptionsContainer;
    JPanel manualInputContainer;
    JPanel routeOptionsContainer;
    JPanel advOptCont3; //placeholder name for now


    //-----------------DROPDOWNS--------------
    //Drop down options to select which station to go to and from
    JPanel originContainer;
    JPanel destinationContainer;
    JPanel arrowContainer;
    JComboBox <String> originDropDown;
    JComboBox <String> destinationDropDown;
    
    //----------------LABELS--------------------
    JLabel mainTitle = new JLabel("ROUTE PLANNER!");
    JLabel advancedLabel = new JLabel("ADVANCED OPTIONS");
    JLabel arrowLabel = new JLabel(new ImageIcon(((new ImageIcon("icons/arrow.png")).getImage()).getScaledInstance(80, 80, java.awt.Image.SCALE_SMOOTH)));

    //---------Advanced option headers:
    JLabel manualSearchLabel = new JLabel("MANUAL SEARCH:");
    
    //---------------BUTTONS----------------------
    JButton detailsButton = new JButton("Route Details");
    JButton searchButton = new JButton("Go...");
    JButton confirmRouteButton = new JButton("Go!");

    //------Text Fields:
    JTextField originField = new JTextField("From:");
    JTextField destField = new JTextField("To:");

    
    
    public void addPanels()
    {
        //adding all panels

        //------TOP SUBPANEL--------
        //title subpanels:
        mainTitleSubPanel.add(mainTitle);
        //route subpanels:
        originContainer.add(originDropDown);
        destinationContainer.add(destinationDropDown);
        arrowContainer.add(arrowLabel);
        basicRoutePanel.add(originContainer);
        basicRoutePanel.add(arrowContainer);
        basicRoutePanel.add(destinationContainer);
        basicRoutePanel.add(confirmRouteButton);
        //output subpanels:
        outputPanel.add(outputText);
        outputPanel.add(detailsButton);

        //PARENT PANEL
        //add title first then the location basic then the output 
        subPanelDrop.add(mainTitleSubPanel);
        subPanelDrop.add(new horizSeparator().getSeparator());
        subPanelDrop.add(basicRoutePanel);
        subPanelDrop.add(new horizSeparator().getSeparator());
        subPanelDrop.add(outputPanel);
        subPanelDrop.add(new horizSeparator().getSeparator());




        //-------BOTTOM SUBPANEL-----
        //title subpanels:
        advancedOptTitleSubPanel.add(advancedLabel);


        //advanced options containers
        //cont1
        manualInputContainer.add(manualSearchLabel);
        manualInputContainer.add(originField);
        manualInputContainer.add(destField);
        manualInputContainer.add(searchButton);
        //cont2
        //cont3
        //parentcont
        parentOptionsContainer.add(manualInputContainer);
        parentOptionsContainer.add(routeOptionsContainer);
        parentOptionsContainer.add(advOptCont3);

        //PARENT PANEL
        //add the title first then the options container
        subPanelExtras.add(advancedOptTitleSubPanel);
        subPanelExtras.add(new horizSeparator().getSeparator());
        subPanelExtras.add(parentOptionsContainer);






        //------MAIN PANEL---------
        //I want the originDropdown panel to be on the top and the extras on the bottom
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(subPanelDrop);
        mainPanel.add(subPanelExtras);
        mainWindow.setContentPane(mainPanel);
    }

    public void initParentPanels()
    {
        //setup window...
        Dimension windowSize = new Dimension(1200, 1000);
        mainWindow = new JFrame("Journey Planner - MAN Metro.");
        
        mainWindow.setSize(windowSize);
        mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        mainWindow.setResizable(false);

        //make a main JPanel instance
        mainPanel = new JPanel();
        mainPanel.setBorder(parentBorder);
        mainPanel.setBackground(Color.black);
    }

    public void initContentPanels()
    {
        //----------------TOP PANEL---------------

        //ROUTE ELEMENTS:
        //Make a drop down menu with each item inside it
        originDropDown = new JComboBox<String>(validLocationsArray);
        originDropDown.addActionListener(this);
        originDropDown.setEditable(false);
        //styling
        originDropDown.setBackground(Color.darkGray);
        originDropDown.setForeground(Color.white);
        originDropDown.setFont(new Font("Arial", Font.ITALIC, 20));

        destinationDropDown = new JComboBox<String>(validLocationsArray);
        destinationDropDown.addActionListener(this);
        destinationDropDown.setEditable(false);
        //styling:
        destinationDropDown.setBackground(Color.darkGray);
        destinationDropDown.setForeground(Color.white);
        destinationDropDown.setBorder(null);
        destinationDropDown.setFont(new Font("Arial", Font.ITALIC + Font.BOLD, 20));
        //element containers:
        arrowContainer = new JPanel();
        destinationContainer = new JPanel();
        originContainer = new JPanel();
        //backgrounds of containers
        arrowContainer.setOpaque(false);
        destinationContainer.setBackground(Color.gray);
        originContainer.setBackground(Color.gray);
        //Button
        confirmRouteButton.addActionListener(this);
        //borders
        destinationContainer.setBorder(dropDownBorder);
        originContainer.setBorder(dropDownBorder);
        
        //OUTPUT ELEMENTS:
        outputText = new JTextField(50);
        outputText.setText("OUTPUT...");
        outputText.setEditable(false);
        outputText.setBackground(Color.darkGray);
        outputText.setForeground(Color.white);
        outputText.setFont(new Font("Arial", Font.ITALIC + Font.BOLD, 20));
        

        detailsButton.setFont(new Font("Arial", Font.ITALIC + Font.BOLD, 15));
        detailsButton.setVisible(false);
        detailsButton.addActionListener(this);

        //TEXT SETTINGS:
        //change font and size of the main label
        mainTitle.setFont(new Font("Arial", Font.BOLD, 100));
        mainTitle.setForeground(Color.white);
        

        //----------PARENT SUBPANEL SETUP
        subPanelDrop = new JPanel();
        subPanelDrop.setOpaque(false);
        subPanelDrop.setLayout(new BoxLayout(subPanelDrop, BoxLayout.Y_AXIS));
        //subPanelDrop.setMaximumSize(new Dimension(1000, 400));

        //---------TITLE PANEL
        mainTitleSubPanel = new JPanel();
        mainTitleSubPanel.setOpaque(false);
        mainTitleSubPanel.setMaximumSize(new Dimension(mainWindow.getWidth(), mainTitle.getSize().height));
        
        //---------ROUTE PANEL
        basicRoutePanel = new JPanel();
        basicRoutePanel.setOpaque(false);
        basicRoutePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 10));
        basicRoutePanel.setMaximumSize(new Dimension(mainWindow.getWidth(), originDropDown.getHeight()));
        
        
        

        //---------OUTPUT PANEL
        outputPanel = new JPanel();
        outputPanel.setBackground(Color.black);
        outputPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 20));
        



        //---------------- BOTTOM PANEL-------------------

        //Text elements
        advancedLabel.setFont(new Font("Arial", Font.BOLD, 70));
        advancedLabel.setForeground(Color.white);
        //manual search title text setup:
        manualSearchLabel.setFont(new Font("Arial", Font.ITALIC, 30));
        originField.setFont(new Font("Arial", 0, 18));
        destField.setFont(new Font("Arial", 0, 18));




        //--------PARENT SUBPANEL SETUP
        subPanelExtras = new JPanel();
        subPanelExtras.setBackground(Color.gray);
        subPanelExtras.setLayout(new BoxLayout(subPanelExtras, BoxLayout.Y_AXIS));

        parentOptionsContainer = new JPanel();
        parentOptionsContainer.setBackground(Color.black);
        parentOptionsContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 50));
        //subPanelExtras.setMaximumSize(new Dimension(1000, 500));

        //---------TITLE PANEL
        advancedOptTitleSubPanel = new JPanel();
        advancedOptTitleSubPanel.setOpaque(false);
        advancedOptTitleSubPanel.setMaximumSize(new Dimension(mainWindow.getWidth(), advancedLabel.getSize().height));

        //---------MANUAL INPUT CONTAINER
        manualInputContainer = new JPanel();
        manualInputContainer.setBackground(Color.white);
        manualInputContainer.setLayout(new BoxLayout(manualInputContainer, BoxLayout.Y_AXIS));
        //text fields - focus listeners:
        originField.addFocusListener(focusListener);
        destField.addFocusListener(focusListener);
        //Button settings:
        searchButton.addActionListener(this);

        //---------CONSTRAINTS CONTAINER
        routeOptionsContainer = new JPanel();
        routeOptionsContainer.setBackground(Color.white);

        //---------UNNASIGNED CONTAINER
        advOptCont3 = new JPanel();
        advOptCont3.setBackground(Color.white);
        

    }


    /**
     * Constructor method - initialises and creates all UI elements
     */
    public JourneyPlanner()
    {
        Station[] statarr = csvData.exportStationData();
        

        //get the current valid locations
        validLocationsArray = csvData.getValidLocations();

        //import the csv data into the journeyCreator class:
        journeyCreator.importStationData(statarr);

        //initialise the gui panels
        initParentPanels();
        initContentPanels();



        addPanels();
        //set the window as visible
        mainWindow.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) 
    {
        actionHandler saveState = new actionHandler();
        //seeing if a combobox is the event 
        JComboBox<String> sourceComboBox = new JComboBox<String>();
        if (e.getSource() == destinationDropDown) 
        {
            sourceComboBox = destinationDropDown;
            actionHandler = new actionHandler(csvData, sourceComboBox);
            //do stuff
            if ((sourceComboBox.getSelectedItem().toString() != saveState.getDest() || sourceComboBox.getSelectedItem().toString() != saveState.getOrigin())) 
            {
                System.out.println("inide if destinationDropdown");
                detailsButton.setVisible(false);
            }

            //release the handler
            actionHandler = null;
        }
        else if (e.getSource() == originDropDown) 
        {
            sourceComboBox = originDropDown;
            actionHandler = new actionHandler(csvData, sourceComboBox);
            //do stuff
            if ((sourceComboBox.getSelectedItem().toString() != saveState.getDest() || sourceComboBox.getSelectedItem().toString() != saveState.getOrigin())) 
            {
                detailsButton.setVisible(false);
            }

            //release the handler
            actionHandler = null;
        }
        

        //check for buttons now:
        JButton sourceButton = new JButton();
        System.out.println(e.getSource());
        if (e.getSource() == searchButton) 
        {
            sourceButton = searchButton;
            actionHandler = new actionHandler(csvData, sourceButton);
            //want to check if both stations given are in the location array
            boolean result = actionHandler.ManualSearchButton(originField.getText(), destField.getText());
            if (result == true) 
            {
                if (originField.getText().compareTo(destField.getText()) != 0) 
                {
                    outputText.setText("Stations are valid + Route calculated, press 'Route Details' for more.");
                    currentRoute = actionHandler.confirmRoute(originField.getText(), destField.getText(), journeyCreator);
                    detailsButton.setVisible(true);
                    saveState = actionHandler;
                }
                else
                {
                    outputText.setText("Station Names are identical. Try again or use the basic search to select a route.");
                }
                
            }
            else
            {
                outputText.setText("Station Names are invalid. Try again or use the basic search to select a route.");
            }
            
            //release the action handler
            actionHandler = null;
        }
        if (e.getSource() == confirmRouteButton) 
        {
            sourceButton = confirmRouteButton;
            actionHandler = new actionHandler(csvData, sourceButton);
            //dont need to check if its in the array as user selects it in dropdown menu - but add the route to the handler:
            //check if stations are different however
            if (originDropDown.getSelectedItem().toString().compareTo(destinationDropDown.getSelectedItem().toString()) != 0) 
            {
                currentRoute = actionHandler.confirmRoute(originDropDown.getSelectedItem().toString(), destinationDropDown.getSelectedItem().toString(), journeyCreator);
                outputText.setText("Route Calculated, Press Route Details for more.");
                detailsButton.setVisible(true);
                saveState = actionHandler; 
            }
            else
            {
                outputText.setText("You are already at this station, select differing ones.");
            }
            //release the action handler
            actionHandler = null;
            
        }
        //if we pressed the route details button:
        if (e.getSource() == detailsButton) 
        {
            System.out.println("True");
            moreDetailsGUI GUI = new moreDetailsGUI(csvData.exportStationData(), currentRoute, journeyCreator);
            
        }

        System.out.println(saveState.getDest());
        System.out.println(saveState.getOrigin());

        
    }

    
   

    


}
