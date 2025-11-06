package stringMethondsAnd;

import java.util.StringTokenizer;

public class Tokenziner {
	public static void main(String[] args) {
		String strVar = "hello dasi boss mad dsa";
		
	StringTokenizer sb = new StringTokenizer(strVar);
	int n = sb.countTokens();
	
	//System.out.println(n);
//	System.out.println(sb.getClass());
	//System.out.println(sb.hasMoreElements());
	//System.out.println(	sb.hasMoreTokens());
	
	
	int count = sb.countTokens(); // i am storeing because of countTokes will decrease everytime
	
	while(sb.hasMoreTokens()) {
		System.out.println(sb.nextElement());
		
	}
	
	
	for(int i = 0 ; i<count;i++)
{
	//System.out.println(sb.nextElement());
	
	//System.out.println(sb.nextToken());
	//System.out.println(sb.nextElement());
	}
	}
}
