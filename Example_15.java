//I love to eat pizza and burger
//Output:
//I evol to eat azzip and burger

package Practice_Q1;

public class Example_15 {
     public static void main(String args[])
     {
    	 String str = "I love to eat pizza and burger";
    	 String str1 = "";
    	 String arr[] = str.split(" ");
    	 for(int i = 0 ;i<arr.length;i++)
    	 {
    		 if(arr[i].length()==4)
    		 {
    			StringBuilder sb = new StringBuilder(arr[i]);
    			StringBuilder sb1 = sb.reverse();
    			String str2 = sb1.toString();
    			str1 = str1 + str2 + " ";
    		 }
    		 else
    		 {
    			 str1 = str1 + arr[i] + " "; 
    		 }
    	 }
    	 System.out.println(str1.trim());
     }
}
