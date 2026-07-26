//I Love Java Programming
//Output:
//I evoL Java gnimmargorP

package Practice_Q1;

public class Example_14 {

	public static void main(String[] args) {
          String str = "I Love Java Programming";
          String []arr = str.split(" "); 
          String str1 = "";
          for(int i = 0 ; i<arr.length;i++)
          {
        	  if(i % 2 !=0)
        	  {
        		  StringBuilder sb = new StringBuilder(arr[i]);
        		  StringBuilder sb1 = sb.reverse();
        		  String str2 = new String(sb1);
        		  str1 = str1+str2+" ";
        	  }
        	  else
        	  {
        		  str1 = str1+arr[i]+" ";
        	  }
          }
          System.out.println(str1.trim());
          
	}

}
