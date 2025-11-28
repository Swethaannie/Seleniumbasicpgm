package testScript;

import java.io.IOException;

import org.testng.annotations.Test;

import base.GroceryBase;
import pages.Loginpage;
import utility.ExcelUtility;

public class LoginTest extends GroceryBase {
	@Test
	public void verifyWhetherUserIsAbleToLoginWithValidCredential() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(0, 0, "Loginpage");
		String passwordvalue=ExcelUtility.getStringData(0, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserNameOnUserNameFeild(usernamevalue);
		loginpage.enterPasswordOnPasswordFeild(passwordvalue);
		loginpage.loginButtonClick();
		}
	@Test
	public void verifyWhetherUserIsAbleToLoginWithValidUsernameAndInvalidPassword() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(1, 0, "Loginpage");
		String passwordvalue=ExcelUtility.getStringData(1, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserNameOnUserNameFeild(usernamevalue);
		loginpage.enterPasswordOnPasswordFeild(passwordvalue);
		loginpage.loginButtonClick();
		
		}
	@Test
	
	public void verifyWhetherUserIsAbleToLoginWithInValidUsernmaeAndValidPassword() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(2, 0, "Loginpage");
		String passwordvalue=ExcelUtility.getStringData(2, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserNameOnUserNameFeild(usernamevalue);
		loginpage.enterPasswordOnPasswordFeild(passwordvalue);
		loginpage.loginButtonClick();
		}
	@Test
	public void VerifyWhetherUserIsAbleToLoginWithInvalidUsernameAndInvalidPassword() throws IOException {
		String usernamevalue=ExcelUtility.getStringData(3, 0, "Loginpage");
		String passwordvalue=ExcelUtility.getStringData(3, 1, "Loginpage");
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterUserNameOnUserNameFeild(usernamevalue);
		loginpage.enterPasswordOnPasswordFeild(passwordvalue);
		loginpage.loginButtonClick();
		}
}
	
	
	
	