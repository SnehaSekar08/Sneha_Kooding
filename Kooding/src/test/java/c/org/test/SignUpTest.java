package c.org.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import b.org.pages.SignUpPage;

public class SignUpTest extends MainClass
{
	SignUpPage signup;
	SoftAssert s;
	
	
	@BeforeMethod
	public void initObj()
	{
		signup = new SignUpPage(driver);
		s = new SoftAssert();
	}
	
	@AfterMethod
	public void finalact()
	{
		s.assertAll();
	}
	
	@Test(priority = 1)
	public void KOD_01()
	
	{
		boolean KOD_01 = signup.visibletxt();
		s.assertTrue(KOD_01, "SignUp text is not clickable");
	}
	
	@Test(priority = 2)
	public void KOD_02() throws InterruptedException
	{
		boolean KOD_02 = signup.clicktext();
		s.assertTrue(KOD_02,"SignUp text is not clickable");
	}
	
	@Test(priority = 3)
	public void KOD_03()
	{
		boolean KOD_03 = signup.signupclk();
		s.assertTrue(KOD_03,"SignUp page is not clickable");
	}
	
	@Test(priority = 4)
	public void KOD_04()
	{
		boolean KOD_04 = signup.reqField();
		s.assertTrue(KOD_04, "Not all the required field is visible");
	}
	
	@Test(priority = 5)
	@Parameters({"first_name","last_name"})
	public void KOD_05(String f_name, String l_name) throws InterruptedException 
	{
		Thread.sleep(1000);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		String actual_1 = signup.f_name.getAttribute("value");
		String actual_2 = signup.l_name.getAttribute("value");
		s.assertEquals(actual_1, f_name,"First name not entered correctly" );
		s.assertEquals(actual_2, l_name,"Last name not entered correctly" );
	}
	
	@Test(priority = 6)
	@Parameters({"email"})
	public void KOD_06(String email_id)
	{
		passValue(signup.mail, email_id);
		String actual = signup.mail.getAttribute("value");
		s.assertEquals(actual, email_id,"Email not entered correctly");
	}
	
	@Test(priority = 7)
	@Parameters({"psw"})
	public void KOD_07(String pass)
	{
		passValue(signup.psw, pass);
		String actual = signup.psw.getAttribute("value");
		s.assertEquals(actual, pass);
	}
	
	@Test(priority = 8)
	@Parameters({"dob"})
	public void KOD_08(String b_date)
	{
		passValue(signup.dob, b_date);
		String actual = signup.dob.getAttribute("value");
		String expected = "11 / 13 / 2003";
		s.assertEquals(actual, expected,"DOB is not matching");
	}
	
	@Test(priority = 9)
	public void KOD_09()
	{
		boolean kod_09 = clicking(signup.gender_f);
		s.assertTrue( kod_09, "Female gender is not select");
		
	}
	
	@Test(priority = 10)
	public void KOD_10()
	{
		boolean kod_10 = clicking(signup.comun_uncheck);
		s.assertTrue(kod_10, "Join community check box is not uncliked");
	}
	
	@Test(priority = 11)
	public void KOD_11()
	{
		boolean kod_11 = clicking(signup.signin_uncheck);
		s.assertTrue(kod_11, "Keep me sign in check box is not uncliked");
	}
	
	@Test(priority = 12)
	public void KOD_12()
	{
		boolean kod_12 = clickExecutor(signup.submit_btn);
		s.assertTrue(kod_12, "Submit button it not clicked");
	}
	
	@Test(priority = 13)
	@Parameters({"first_name","email","psw","dob"})
	public void KOD_13(String f_name,String email_id, String pass, String b_date) throws InterruptedException
	{
		expliWait(signup.account, 25);
		logOut(signup.account, signup.sign_out);
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.f_name, f_name);
		passValue(signup.mail, email_id);
		passValue(signup.psw, pass);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		s.assertTrue(expliWait(signup.l_name_err_msg, 10).isDisplayed(), "It does not show any error message it accepts ");
		Thread.sleep(5000);
	}
	
	@Test(priority = 14)
	@Parameters({"last_name","email","psw","dob"})
	public void KOD_14(String l_name, String email_id, String pass, String b_date) throws InterruptedException
	{
		Thread.sleep(2000);
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.l_name, l_name);
		passValue(signup.mail, email_id);
		passValue(signup.psw, pass);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		s.assertTrue(expliWait(signup.f_name_err_msg, 15).isDisplayed(), "It does not show any error message it accepts without entering first name");
		Thread.sleep(2000);
	}
	
	
	@Test(priority = 15)
	@Parameters({"first_name","last_name","invalid_email","psw","dob"})
	public void KOD_15(String f_name, String l_name,String invalid_mail, String pass, String b_date) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		passValue(signup.mail, invalid_mail);
		passValue(signup.psw, pass);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		Thread.sleep(1000);
		s.assertTrue(expliWait(signup.email_err_msg, 20).isDisplayed(), "It does not show any error message it accepts without entering valid email ID");
		Thread.sleep(2000);
	}
	
	@Test(priority = 16)
	@Parameters({"first_name","last_name","psw","dob"})
	public void KOD_16(String f_name, String l_name, String pass, String b_date) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		passValue(signup.psw, pass);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		Thread.sleep(1000);
		s.assertTrue(expliWait(signup.email_fill_err_msg, 15).isDisplayed(), "It does not show any error message it accepts without entering email ID");
	}
	
	@Test(priority = 17)
	@Parameters({"first_name","last_name","spell_email","psw","dob"})
	public void KOD_17(String f_name, String l_name, String wro_email,String pass, String b_date) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		passValue(signup.mail, wro_email);
		passValue(signup.psw, pass);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		Thread.sleep(2000);
		String KOD_17 = getmsg(expliWait(signup.account, 20));
		s.assertTrue(KOD_17.equalsIgnoreCase("My Account"), "It does not show any error message it accepts wrong email ID");
	}
	
	@Test(priority = 18)
	@Parameters({"first_name","last_name","re_email","less_psw","dob"})
	public void KOD_18(String f_name, String l_name, String email,String less_psw, String b_date) throws InterruptedException
	{
		expliWait(signup.account, 20);
		logOut(signup.account, signup.sign_out);
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		Thread.sleep(1000);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		passValue(signup.mail, email);
		passValue(signup.psw, less_psw);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		s.assertTrue(expliWait(signup.psw_err_msg, 20).isDisplayed(), "It does not show any error message it accepts less password ");
		Thread.sleep(2000);
	}
	
	@Test(priority = 19)
	@Parameters({"first_name","last_name","re_email","psw","invalid_dob"})
	public void KOD_19(String f_name, String l_name, String email,String psw, String b_date) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		passValue(signup.mail, email);
		passValue(signup.psw, psw);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		clickExecutor(signup.submit_btn);
		s.assertTrue(expliWait(signup.dob_err_msg, 15).isDisplayed(), "It does not show any error message it accepts invalid DOB");
		Thread.sleep(2000);
	}
	
	@Test(priority = 20)
	@Parameters({"first_name","last_name","re_email","psw","dob"})
	public void KOD_20(String f_name,String l_name,String email_id, String pass, String b_date) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(signup.signuptext);
		clicking(signup.signuptxtclk);
		passValue(signup.f_name, f_name);
		passValue(signup.l_name, l_name);
		passValue(signup.mail, email_id);
		passValue(signup.psw,pass);
		passValue(signup.dob, b_date);
		clicking(signup.gender_f);
		clicking(signup.comun_uncheck);
		clicking(signup.signin_uncheck);
		boolean KOD_20 = clickExecutor(signup.submit_btn);
		s.assertTrue(KOD_20, "Doesn't select the gender as male");
		Thread.sleep(2000);
	}
	
	
	
	
	
	
	
	
	

	
	
	
}
 