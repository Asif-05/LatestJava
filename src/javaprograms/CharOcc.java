package javaprograms;

public class CharOcc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Selenium";
		char ch='e';
		
		int count=0;
		
		for(int i=0;i<s.length();i++)
		{
			if (s.charAt(i)==ch)
{
	 count++;
				
}
		}

		System.out.println(count);
	}

}
