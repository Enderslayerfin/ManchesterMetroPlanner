import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JTextField;

public class defaultFocusListener implements FocusListener
{
   
    
    //-----------------------DEFAULT FOCUS LISTENER:
    
    /**
     * Ovverrides the method to empty a JText field when focused 
     */
    public void focusGained(FocusEvent e) 
    {
        JTextField objectRefJField = new JTextField();
        String objectName = e.getSource().getClass().getName();
        System.out.println(objectName);
        if (objectName == "javax.swing.JTextField") //checks if the element is a JText Field
        {
            objectRefJField = (JTextField)e.getSource(); //We pass with type reference 
        }
        //only want the field to be cleared if the default text is present.
        if (objectRefJField.getText().compareTo("From:") == 0 || objectRefJField.getText().compareTo("To:") == 0) 
        {

            objectRefJField.setText(""); //empty the text field
        }
        
    }
    
    
    public void focusLost(FocusEvent e)
    {
        JTextField objectRefJField = new JTextField();
        String objectName = e.getSource().getClass().getName();
        System.out.println(objectName);
        if (objectName == "javax.swing.JTextField") 
        {
            objectRefJField = (JTextField)e.getSource();
        }
        System.out.println(objectRefJField.getText());
        
    }
  
    

}
