package testpkg;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Basepkg.Houseofem5base;
import pagepkg.Houseofem5page;

public class Houseofem5test extends Houseofem5base {
	
	
	@Test
	
	public void test() throws IOException {
		Houseofem5page ob =new Houseofem5page(driver);
		ob.Titleverification();
		ob.loginbuttonclick();
		ob.setValues("Demouserbot07@gmail.com", "123123");
		ob.currenturl();
		ob.mousehover();
		ob.sortby();
		ob.thirdoption();
		ob.yearly();
	    
		
		
	}

}
