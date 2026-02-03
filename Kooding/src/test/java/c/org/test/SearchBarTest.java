package c.org.test;

import java.awt.AWTException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import b.org.pages.SearchBar;


public class SearchBarTest extends MainClass
{
	SearchBar search;
	SoftAssert s;
	
	
	@BeforeMethod
	public void initObj()
	{
		search = new SearchBar(driver);
		s = new SoftAssert();
	}
	
	@AfterMethod
	public void finalact()
	{
		s.assertAll();
	}
	
	@Test(priority=1)
	public void kod_21()
	{
		boolean KOD_21 = visibilityCheck(search.search_visible);
		s.assertTrue(KOD_21, "The search bar is not visible on the home page");
	}
	
	@Test(priority=2)
	@Parameters({"attribute_name"})
	public void kod_22(String attri_name)
	{
		String KOD_22 = getAttribute(search.search_visible, attri_name);
		boolean kod_22 = KOD_22.equals("Search");
		s.assertTrue(kod_22, "The search bar has a diffrent placeholder name");
	}
	
	@Test(priority=3)
	@Parameters({"val_1"})
	public void kod_23(String val_1) throws AWTException, InterruptedException
	{
		passValue(search.search_visible, val_1);
		clicking(search.clk_search);
		Thread.sleep(2000);
		String KOD_23 = curent_url();
		s.assertTrue(KOD_23.equals("https://www.kooding.com/search?idCategory=&search=Coat"), "It does not show the relevent product for the search");
	}
	
	@Test(priority=4)
	@Parameters({"val_2"})
	public void kod_24(String val_2)
	{
		navigationCommand("back");
		passValue(search.search_visible,val_2);
		boolean KOD_24 = visibilityCheck(expliWait(search.sug_check, 15));
		s.assertTrue(KOD_24, "It does not show the auto suggestions for the search");
	}
	
	@Test(priority=5)
	@Parameters({"val_2"})
	public void kod_25(String val_2)
	{
		clicking(search.auto_sugtn);
		String kod_25 = curent_url();
		boolean KOD_25 = kod_25.equalsIgnoreCase("https://www.kooding.com/search?search=trench%20coat&idCategory=");
		s.assertTrue(KOD_25, "It does not navigate to that page");
	}
	
	@Test(priority=6)
	@Parameters({"val_3"})
	public void kod_26(String val_3) throws AWTException
	{
		navigationCommand("back");
		passValue(search.search_visible, val_3);
		clicking(search.clk_search);
		String kod_26 = getmsg(search.no_product);
		boolean KOD_26 = kod_26.equalsIgnoreCase("Sorry, we couldn't find any available products.");
		s.assertTrue(KOD_26, "It does not show the no product message");
	}
	
	@Test(priority=7)
	@Parameters({"val_brand"})
	public void kod_27(String val_brand) throws AWTException
	{
		navigationCommand("back");
		passValue(search.search_visible, val_brand);
		clicking(search.clk_search);
		String kod_27 = getmsg(search.brand);
		boolean KOD_27 = kod_27.equalsIgnoreCase("(394 items)");
		s.assertTrue(KOD_27, "It does not show the relevent product for that brand");
	}
	
	@Test(priority=8)
	@Parameters({"val_brand"})
	public void kod_28(String val_brand) throws AWTException
	{
		navigationCommand("back");
		passValue(search.search_visible, val_brand);
		clicking(search.clk_search);
		boolean KOD_28 = scrollDown(search.scrl_footer);
		s.assertTrue(KOD_28, "Unable to scroll down the page");
	}
	
	@Test(priority=9)
	@Parameters({"val_brand"})
	public void kod_29(String val_brand)
	{
		navigationCommand("back");
		passValue(search.search_visible, val_brand);
		boolean KOD_29 = visibilityCheck(search.search_close);
		s.assertTrue(KOD_29, "Close icon is not visisble");
	}
	
	@Test(priority=10)
	public void kod_30()
	{
		boolean KOD_30 = clicking(search.search_close);
		s.assertTrue(KOD_30, "Close icon is  not clickable");
	}
	
	@Test(priority=11)
	public void kod_31()
	{
		boolean KOD_31 = visibilityCheck(search.search_close);
		s.assertFalse(KOD_31, "Close icon is visible");
	}
}
