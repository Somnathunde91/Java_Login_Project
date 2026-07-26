package Practice_Q1;

public class Example_13 {

	public static void main(String[] args) {
          String str = "I Love Java";
          String[] arr = str.split(" ");
          String str3 = "";
          for(int i = 0 ; i <arr.length;i++)
          {
        	 StringBuffer sb = new StringBuffer(arr[i]);
        	 StringBuffer sb1 = sb.reverse() ;
        	 String str2 = sb1.toString();
        	 str3 = str3 + str2 + " ";
          }
          System.out.println(str3);
	}

}
