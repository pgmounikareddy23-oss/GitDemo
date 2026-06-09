package introduction;

public class StringConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String s ="SAANVIKA";
		//System.out.println(s + " is immutable");
		
		//String s1=new String("saanvika");
		
//		String s2=new String("saanvika");
//		
//	
//			System.out.println(s==s2);
//			System.out.println(s.equals(s2));
//			System.out.println(s.length());
//			
//			System.out.println(s.concat(s2));
//			String s3="  hello World ";
//			System.out.println(s3.trim());
//			System.out.println(s.contains("aanv"));
//			boolean s4 = s.equalsIgnoreCase("Saanvika");
//			System.out.println(s4);
			String s ="Rahul Shetty Academy";
			String splittedString[]=s.split("Shetty");
			System.out.println(splittedString[0]);
			System.out.println(splittedString[1]);
			System.out.println(splittedString[1].trim());

			for(int i=s.length()-1;i>=0;i--) {
				System.out.print(s.charAt(i));
		}
			





		}
		

	}


