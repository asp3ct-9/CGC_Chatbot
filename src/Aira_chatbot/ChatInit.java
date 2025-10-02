
package Aira_chatbot;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class ChatInit {
    public static ArrayList readyQA=new ArrayList();
    String getChatAnswer(String query)
    {
        
    String answer=null;
    query=new PreProcessor().getSpecialSymbolRemoved(query);
    System.out.println("Special Symbol Removed Query is : "+query);
    String preprocessedquery=new PreProcessor().getStopWordRemoved(query);
        System.out.println("Pre processed Query is : "+preprocessedquery);
    
        System.out.println("Mster Data is :");
        double bigweight=0;
        String srno="";
        for (int i = 0; i < readyQA.size(); i++) {
            ArrayList row=(ArrayList)readyQA.get(i);
        
        String question=(String)row.get(1);//6522942100140036    10/31    702  Rupesh hanumant adak
        double termweight=new ChatInit().getQueryWeight(query, question);//42383378675
        if(termweight>bigweight)
        {
            bigweight=termweight;
            srno=(String)row.get(0);
            answer=(String)row.get(2);
        }
        }
        System.out.println("Sr no: "+srno);
        System.out.println("Answer: "+answer);
        System.out.println("Termweight: "+bigweight);
    
    
    
    
    return answer;
    }
    
    public double getQueryWeight (String query, String question)
{
double termweight=0;
String qa[]=query.split(" ");
ArrayList<String> querywords=new ArrayList<String>();
for (int i = 0; i < qa.length; i++)
{
String queryword=qa[i];
queryword=queryword.trim();
if (queryword.length()>0)
    querywords.add(queryword);
}
//System.out.println("Query Words List = "+querywords);
String questionarray[]=question.split(" ");
ArrayList<String> questionwords=new ArrayList<String>();
for (int i = 0; i <questionarray.length; i++)
{
String singleword=questionarray[i];
singleword=singleword.trim();
if (singleword.length()>0)
    questionwords.add(singleword);

}
  //  System.out.println("Question Word List= "+questionwords);
    int count=0;
    for (int i = 0; i < querywords.size(); i++) 
    {
        String qword=querywords.get(i);
        boolean flag=false;
        for (int j = 0; j < questionwords.size(); j++) {
            String quesword=questionwords.get(j);
            if(qword.equals(quesword))
            {
            flag=true;
            break;
            }
        }
        if(flag)
            count++;
    }
    termweight=(double)count/querywords.size();
    
    return termweight;
}
}
 