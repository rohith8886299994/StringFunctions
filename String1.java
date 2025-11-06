package stringMethondsAnd;

public class String1 
{
	public static void main(String[] args)
	{ 
		String s = "12345678910";// Sting to int long
		
		System.out.println(" i am from String s =" +s.getClass().getSimpleName());
		
		long intvar = Long.parseLong(s); //int cant work because s = long 
		System.out.println(intvar);
		System.out.println("long intvar ="+((Object)intvar).getClass().getSimpleName());
		
		System.out.println(" ");
		
		String ii =  Long.toString(intvar); //int to string
		System.out.println(ii);
		System.out.println("i am from String ii= "+ii.getClass().getSimpleName());
		
		System.out.println(s==ii);
		
		
		Long jj = Long.valueOf(ii);
		System.out.println(jj);
		System.out.println("i am form Long jj= " +jj.getClass().getSimpleName());
	
		

		
	}
}