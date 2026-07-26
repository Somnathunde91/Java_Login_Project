//5. Check Whether Two Strings are Rotations
//Input: ABCD -- >> CDAB
//Output: True
package Practice_Q1;

public class Example_05 {
       public static void main(String args[])
       {
    	   String str1 = "ABCD";
    	   String str2 = "CDAB";
    	   String result = str1+str1 ;
    	   System.out.println(result.contains(str2));
       }
}
