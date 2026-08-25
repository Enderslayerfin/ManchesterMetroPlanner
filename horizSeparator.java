import javax.swing.*;
import java.awt.*;

/**
 * This class enables the creation of multiple instances of the same object to be used in GUI situations where you need a common separator between JPanels
 */
public class horizSeparator 
{
    JPanel horizSeparator = new JPanel();

    /**
     * This Constructor method creates a new vertical separator object to be used in the main GUI
     */
    public horizSeparator()
    {
        //setup horizSeparator:
        horizSeparator.setMaximumSize(new Dimension(1200, 20));
        horizSeparator.setBackground(Color.black);
    }
    
    /**
     * This method gets the object reference so we can use it as an add.(comp c)
     * @return horizSeparator object
     */
    public JPanel getSeparator()
    {
        return horizSeparator;
    }


}
