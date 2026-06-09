package introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ArrayListConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> a =new ArrayList<String>();
		a.add("mounika");
	a.add("sai");
	a.add("mom");
	a.add("saanvi");
	System.out.println(a.get(3));
		
	for(int i=0;i<a.size();i++)
	{
			System.out.println(a.get(i));
		
		}
		for(String val:a)
	{
			System.out.println(val);
		}
		//item present in arraylist
		System.out.println(a.contains("mounika"));
		String[] name= {"mom","dad","saanvi"};
		List<String> nameArrayList=Arrays.asList(name);
		nameArrayList.contains("saanvi");
		}
		


	}


