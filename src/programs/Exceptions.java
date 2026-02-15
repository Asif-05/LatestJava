package programs;

public class Exceptions {
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s=null;
		try
		{
			System.out.println(s.length());
		}
		catch(Exception e)
		{
			System.out.println("Eception handled");
			System.out.println("The Exception is: "+e.getMessage());
		}
         
		finally
		{
			System.out.println("Try catch done!!");
		}
		
		for(int i=1;i<=10;i++)
        {
       	 System.out.println(i);
        }	
	}

}
