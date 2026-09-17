/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package buildsentence;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class BuildSentence {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         String sent = "", word = JOptionPane.showInputDialog ("Enter a word - 'XXX' to stop");
         while (!word.equalsIgnoreCase ("XXX"))
         {
            sent = sent + " " + word;
            word = JOptionPane.showInputDialog ("Enter another word");
         }
         System.out.println("The sentence is " + sent); 
       
    }
    
}
