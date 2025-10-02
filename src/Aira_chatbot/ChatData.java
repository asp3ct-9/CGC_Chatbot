
package Aira_chatbot;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class ChatData {
   public ArrayList getChatData()
   {
       ArrayList chatdata=new ArrayList();
       try{
           DBDriver dbd=new DBDriver();
           Statement st=dbd.getStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM chat_info");
             while (rs.next())
        {
            String srNo = rs.getString("sr_no").trim();
            String question = rs.getString("question").trim();
            String answer = rs.getString("answer").trim();
            ArrayList row=new ArrayList();
            row.add(srNo);
            row.add(question);
            row.add(answer);
            chatdata.add(row);
        }
       }
       catch(Exception ex)
       {
           System.out.println("Exception at class ChataData in method getChatData() "+ex);
       }
       return chatdata;
   }
}
