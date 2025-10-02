/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Aira_chatbot;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class Aira_chatbot {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       ArrayList masterData= new ChatData().getChatData();
        for (int i = 0; i < masterData.size(); i++) {
            ArrayList row=(ArrayList)masterData.get(i);
            String question=(String) row.get(1);
            question=question.toLowerCase();
             question=new PreProcessor().getSpecialSymbolRemoved(question);
    //System.out.println("Special Symbol Removed Query is : "+question);
    String preprocessedquestion=new PreProcessor().getStopWordRemoved(question);
        row.set(1,preprocessedquestion);
        }
       ChatInit.readyQA=masterData;
        System.out.println("Master Data is Succesfully Preprocessed and Loaded");
       
       NameSetter ns=new NameSetter();
       ns.setSize(740, 900); 
       ns.setLocationRelativeTo(null);
       ns.setVisible(true);
       ns.setResizable(false);    
    }
    
}
