package Practice_Q1;

public class Example_06 {

	public static void main(String[] args) {
          String str = "aaabbccccd";
          for(int i = 0 ;i<str.length();i++)
          {
        	  int count = 0 ;
        	  if(str.indexOf(str.charAt(i)) != i)
        	        continue;
        	  for(int j = 0 ;j<str.length();j++)
        	  {
        		  if(str.charAt(i) == str.charAt(j))
        		  {
        			  count++;
        		  }
        		 
        		  }
        	  
    		  System.out.print(str.charAt(i)+""+count);
    		  
          }
	}

}
