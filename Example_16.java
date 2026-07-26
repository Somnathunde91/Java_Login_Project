//I Love Java Programming
//Output:
//I evoL Java gnimmargorP

package Practice_Q1;

public class Example_16 {

	public static void main(String[] args) {
        String  str = "I Love Java Programming I am Unde Somnath Sandip";
        String str1 = "";
        String [] arr = str.split(" ");
        for(int i = 0;i<=arr.length-1;i++)
        {
        	if(i % 2 != 0)
        	{
        		StringBuffer sb = new StringBuffer(arr[i]);
        		StringBuffer sb1 = sb.reverse();
        		String str2 = sb1.toString();
        		str1 += str2 + " ";
        	}
        	else
        	{
        		str1+=arr[i]+" ";
        	}
        }
        System.out.println(str1.trim());
	}

}
