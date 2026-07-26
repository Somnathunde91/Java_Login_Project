package Practice_Q1;

public class Example_04 {

	public static void main(String[] args) {
          String str = "engineering";
          for(int i = 0 ; i < str.length();i++)
          {
        	  int count = 0 ;
        	  for(int j = 0 ; j < str.length();j++)
        	  {
        		  if(str.charAt(i) == str.charAt(j))
        		  {
        			  count++; 
        		  }
        	  }
        	  if(count > 1) {
        	  System.out.println("charecter -->> "+str.charAt(i)+" count "+count);
        	  break ;
        	  }
          }
	}

}
