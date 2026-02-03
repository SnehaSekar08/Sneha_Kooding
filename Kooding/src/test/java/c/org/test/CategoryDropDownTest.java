package c.org.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import b.org.pages.CategoryDropDown;

public class CategoryDropDownTest extends MainClass
{
	CategoryDropDown cdd;
	SoftAssert s;
	
	@BeforeMethod
	public void initObj()
	{
		cdd = new CategoryDropDown(driver);
		s = new SoftAssert();
	}
	
	@AfterMethod
	public void finalAct()
	{
		s.assertAll();
	}
	
	@Test(priority = 1)
	public void kod_32()
	{
		boolean KOD_32 = visibilityCheck(cdd.ddvisible);
		s.assertTrue(KOD_32, "Drop down is not visible");
	}
	
	@Test(priority = 2)
	public void kod_33()
	{
		String KOD_33 = getmsg(cdd.placeholder_check);
		s.assertTrue(KOD_33.equals("All"), "All is not a placeholder for this drop down");
	}
	
	@Test(priority = 3)
	public void kod_34()
	{
		boolean KOD_34 = clicking(cdd.ddvisible);
		s.assertTrue(KOD_34, "Drop down is not clickable");
	}
	
	@Test(priority = 4)
	public void kod_35() throws Exception
	{
		Thread.sleep(2000);
		boolean KOD_35 = clickExecutor(cdd.ddvisible);
		s.assertTrue(KOD_35, "Drop down is not closable");
	}
	
	@Test(priority = 5)
	@Parameters({"data_1"})
	public void kod_36(String data)
	{
		passValue(cdd.search_bar,data);
		clicking(cdd.ddvisible);
		clicking(cdd.men_cat);
		clicking(cdd.go_search);
		String KOD_36 = getmsg(cdd.men_msg);
		s.assertTrue(KOD_36.equals("Men"), "It does not redirected to that search result");
	}
	
	@Test(priority = 6)
	public void kod_37()
	{
		clicking(cdd.ddvisible);
		clicking(cdd.women_cat);
		clicking(cdd.go_search);
		String KOD_37 = getmsg(cdd.fem_msg);
		s.assertTrue(KOD_37.equals("Women"), "It does not redirected to that search result");
	}
	
	@Test(priority = 7)
	public void kod_38()
	{
		clicking(cdd.ddvisible);
		clicking(cdd.kid_cat);
		clicking(cdd.go_search);
		String KOD_37 = getmsg(cdd.kid_msg);
		s.assertTrue(KOD_37.equals("Kids"), "It does not redirected to that search result");
	}
	
	@Test(priority = 8)
	@Parameters({"data_2"})
	public void kod_39(String data)
	{
		clicking(cdd.search_close);
		passValue(cdd.search_bar,data);
		clicking(cdd.ddvisible);
		clicking(cdd.beauty_cat);
		clicking(cdd.go_search);
		String KOD_37 = getmsg(cdd.beauty_msg);
		s.assertTrue(KOD_37.equals("Beauty"), "It does not redirected to that search result");
	}
	
	
	
}
