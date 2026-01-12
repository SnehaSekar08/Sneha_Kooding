package c.org.test;

import org.testng.annotations.DataProvider;

public class Data 
{
	@DataProvider(name="Kod_13")
	public String[][] data()
	{
		String data[][]= {
				{"sneha"},
				{"snehasekar@gmail.com"},
				{"snehu78"},
				{"11132003"}		
		};
		return data;
	}

}
