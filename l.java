package Practice_Q1;

public class l {

}
public  boolean Verification(String UserName ,String passWord , String email)
{
	 if(this.UserName.equals(UserName)&&this.passWord.equals(passWord)&&this.email.equals(email))
	 {
		 System.out.println("<< Login Successfuly Complited !>>");
		 return true ;
	 }
	 else
	 {
		 System.out.println("<< \"Invalid Username or Password and email !>>");
		 return false ;
	 }
}
}