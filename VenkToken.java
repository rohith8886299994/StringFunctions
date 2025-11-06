package stringMethondsAnd;
import java.util.StringTokenizer;
public class VenkToken 
{
	public static void main(String[] args) 
	{
		String var = "hello dasi, hello, mass, rohih dasi shhel, ";
		StringTokenizer sb = new StringTokenizer(var, " ,");
		System.out.println("display tokens");
		
		while(sb.hasMoreElements())
		{
			String token = sb.nextToken();
			System.out.println(token);
			
			StringBuffer sf = new StringBuffer(token);
			System.out.println(sf.reverse());
		}
		
	}

}
