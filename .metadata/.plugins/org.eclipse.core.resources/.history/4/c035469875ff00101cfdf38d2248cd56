package c.org.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import b.org.pages.SignInPage;

public class SignInTest extends MainClass
{
	SignInPage sign;
	SoftAssert s;
	
	@BeforeMethod
	public void initObj()
	{
		sign = new SignInPage(driver);
		s = new SoftAssert();
	}
	
	@AfterMethod
	public void finalAct()
	{
		s.assertAll();
	}
	
	@Test(priority = 1)
	public void kod_40()
	{
		boolean KOD_40 = visibilityCheck(sign.signuptext);
		s.assertTrue(KOD_40,"The sign in text is not viisble");
	}
	
	@Test(priority = 2)
	public void kod_41()
	{
		boolean KOD_41 = clicking(sign.signuptext);
		s.assertTrue(KOD_41,"The sign in text is not clickable");
	}
	
	@Test(priority = 3)
	public void kod_42()
	{
		boolean KOD_42 = visibilityCheck(sign.req_field);
		s.assertTrue(KOD_42,"It does not show the required fields");
	}
	
	@Test(priority = 4)
	public void kod_43()
	{
		String KOD_43 = getAttribute(sign.email, "placeholder");
		s.assertTrue(KOD_43.equals("Email"),"It does not have email as a placeholder");
	}
	
	@Test(priority = 5)
	@Parameters({"email"})
	public void kod_44(String email)
	{
		passValue(sign.email,email);
		String actual_1 = sign.email.getAttribute("value");
		s.assertEquals(actual_1, email);
	}
	
	@Test(priority = 6)
	public void kod_45()
	{
		String KOD_45 = getAttribute(sign.psw, "placeholder");
		s.assertTrue(KOD_45.equals("Password"),"It does not have password as a placeholder");
	}
	
	@Test(priority = 7)
	@Parameters({"psw"})
	public void kod_46(String psw)
	{
		passValue(sign.psw, psw);
		String actual_1 = sign.psw.getAttribute("value");
		s.assertEquals(actual_1, psw);
	}
	
	@Test(priority = 8)
	public void kod_47()
	{
		boolean KOD_47 = clicking(sign.keep_check);
		s.assertTrue(KOD_47,"It cannot be unchecked");
	}
	
	@Test(priority = 9)
	public void kod_48()
	{
		boolean KOD_48 = clicking(sign.submit_btn);
		s.assertTrue(KOD_48,"It cannot be clickable");
	}
	
	@Test(priority = 10)
	@Parameters({"invalid_email_2","psw"})
	public void kod_49(String invalid_email,String psw) throws InterruptedException
	{
		expliWait(sign.account, 20);
		logOut(sign.account, sign.sign_out);
		Thread.sleep(1000);
		clicking(sign.signuptext);
		passValue(sign.email,invalid_email);
		passValue(sign.psw, psw);
		clicking(sign.submit_btn);
		Thread.sleep(1000);
		String Kod_49 = getmsg(expliWait(sign.invalid_email_err, 15));
		s.assertTrue(Kod_49.contains("Sorry email"));
	}
	
	@Test(priority = 11)
	@Parameters({"psw"})
	public void kod_50(String psw) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(sign.signuptext);
		passValue(sign.psw, psw);
		clicking(sign.submit_btn);
		String Kod_50 = getmsg(expliWait(sign.email_req_err, 15));
		s.assertTrue(Kod_50.contains("Please fill"));
	}
	
	@Test(priority = 12)
	@Parameters({"email","invalid_psw_2"})
	public void kod_51(String email,String psw) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(sign.signuptext);
		passValue(sign.email, email);
		passValue(sign.psw, psw);
		clicking(sign.submit_btn);
		String Kod_51 = getmsg(expliWait(sign.invalid_email_err, 15));
		s.assertTrue(Kod_51.contains("Sorry email"));
	}
	
	@Test(priority = 13)
	@Parameters({"email"})
	public void kod_52(String email) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(1000);
		clicking(sign.signuptext);
		passValue(sign.email, email);
		clicking(sign.submit_btn);
		String Kod_52 = getmsg(expliWait(sign.email_req_err,15));
		s.assertTrue(Kod_52.contains("Please fill"));
	}
	
	@Test(priority = 14)
	public void kod_53()
	{
		boolean KOD_53 = visibilityCheck(sign.forget_psw);
		s.assertTrue(KOD_53,"It does not show the forget password link");
	}
	
	@Test(priority = 15)
	public void kod_54()
	{
		boolean KOD_54 = clicking(sign.forget_psw);
		s.assertTrue(KOD_54,"not clickable");
	}

	@Test(priority = 16)
	public void kod_55()
	{
		boolean KOD_55 = visibilityCheck(sign.forget_email);
		s.assertTrue(KOD_55,"It does not show the email field");
	}
	
	@Test(priority = 17)
	public void kod_56()
	{
		boolean KOD_56 = visibilityCheck(sign.send_btn);
		s.assertTrue(KOD_56,"It does not show the send now btn");
	}
	
	
	@Test(priority = 18)
	@Parameters({"email"})
	public void kod_57(String email)
	{
		passValue(expliWait(sign.forget_email, 15),email);
		String actual_1 = sign.email.getAttribute("value");
		s.assertEquals(actual_1, email);
	}
	
	@Test(priority = 19)
	public void kod_58()
	{
		boolean KOD_58 = clicking(sign.send_btn);
		s.assertTrue(KOD_58,"not clickable");
	}

	@Test(priority = 20)
	@Parameters({"invalid_email_2"})
	public void kod_59(String email) throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(2000);
		clicking(sign.signuptext);
		clicking(sign.forget_psw);
		passValue(sign.forget_email, email);
		clicking(sign.send_btn);
		String KOD_59 =getmsg(sign.forget_succ);
		boolean kod_59 = KOD_59.contains("Reset link email");
		s.assertTrue(kod_59);
	}
	
	@Test(priority = 21)
	public void kod_60() throws InterruptedException
	{
		navigationCommand("refresh");
		Thread.sleep(2000);
		clicking(sign.send_btn);
		String Kod_60 = getmsg(expliWait(sign.forget_email_req, 15));
		s.assertTrue(Kod_60.contains("Please enter"));
	}
	
	
	
	
}
