package DropDownBoxTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Utility.Helper;

public class DropDownFaceBook {
	
	
	WebDriver driver = Helper.startBrowser("Chrome");

    String baseURL = "https://www.facebook.com/reg/?entry_point=login&next=";


    @BeforeTest
    public void setUp() {
        driver.get(baseURL);
        driver.manage().window().maximize();
    }
    
    @Test
    public void DropdownTestDemo() throws InterruptedException {
    	
    	WebElement lists = driver.findElement(By.xpath("//div[@id='_r_3_']//div[@class='xwoeoq x1s9qjmn x71vvrb x7gj0x1 x167l43f x11lwdb5 xfxe0gy x1szzd0g xh2argp x13fuv20 x18b5jzi x1q0q8m5 x1t7ytsu x178xt8z x1lun4ml xso031l xpilrb4 x9f619 x78zum5 xozqiw3 xcvrjo4 x1qughib x6ikm8r x10wlt62 xz9dl7a xsag5q8 xf7dkkf xv54qhq x1n2onr6 xh8yej3 x1ja2u2z xggcdpo xzxmhi2 x1bhcc0k x1poa18a']"));
    	Select day_list = new Select(lists);
    	
    	WebElement lists1 = driver.findElement(By.xpath("//div[@class='xwoeoq x11lwdb5 xfxe0gy x1szzd0g xh2argp x13fuv20 x18b5jzi x1q0q8m5 x1t7ytsu x178xt8z x1lun4ml xso031l xpilrb4 x9f619 x78zum5 xozqiw3 xcvrjo4 x1qughib x6ikm8r x10wlt62 xz9dl7a xsag5q8 xf7dkkf xv54qhq x1n2onr6 xh8yej3 x1ja2u2z xggcdpo xzxmhi2 x1bhcc0k x1poa18a xa7g0tp x7b6lbf x1yeidpz xvirf5f']"));
    	Select month_list = new Select(lists1);
    	
    	WebElement lists2 = driver.findElement(By.xpath("//div[@id='_r_f_']//div[@class='xwoeoq x1s9qjmn x71vvrb x7gj0x1 x167l43f x11lwdb5 xfxe0gy x1szzd0g xh2argp x13fuv20 x18b5jzi x1q0q8m5 x1t7ytsu x178xt8z x1lun4ml xso031l xpilrb4 x9f619 x78zum5 xozqiw3 xcvrjo4 x1qughib x6ikm8r x10wlt62 xz9dl7a xsag5q8 xf7dkkf xv54qhq x1n2onr6 xh8yej3 x1ja2u2z xggcdpo xzxmhi2 x1bhcc0k x1poa18a']"));
    	Select year_list = new Select(lists2);
    	
    	WebElement lists3 = driver.findElement(By.xpath("//div[@id='_R_mad6p4jikacppb6amH2_']//div[@class='xwoeoq x1s9qjmn x71vvrb x7gj0x1 x167l43f x11lwdb5 xfxe0gy x1szzd0g xh2argp x13fuv20 x18b5jzi x1q0q8m5 x1t7ytsu x178xt8z x1lun4ml xso031l xpilrb4 x9f619 x78zum5 xozqiw3 xcvrjo4 x1qughib x6ikm8r x10wlt62 xz9dl7a xsag5q8 xf7dkkf xv54qhq x1n2onr6 xh8yej3 x1ja2u2z xggcdpo xzxmhi2 x1bhcc0k x1poa18a']"));
    	Select gender_list = new Select(lists3);
    	
    	
//    	country_list.selectByIndex(3);
//    	Thread.sleep(5000);
//    	country_list.selectByContainsVisibleText("Japan");
//    	Thread.sleep(5000);
//    	
//    	WebElement option = country_list.getFirstSelectedOption();
//    	String countryindex = option.getText();
//    	System.out.println(countryindex);
    	
    	List<WebElement> d_list = day_list.getOptions();
    	int total_day = d_list.size();
    	System.out.println("Total number of days : " + total_day);
    	
    	for(WebElement ele : d_list) {
    		String d_name = ele.getText();
    		System.out.println("Dates in List : " + d_name);
    	}
    	
    	List<WebElement> m_list = month_list.getOptions();
    	int total_month = m_list.size();
    	System.out.println("Total number of months : " + total_month);
    	
    	for(WebElement ele : m_list) {
    		String m_name = ele.getText();
    		System.out.println("Months in List : " + m_name);
    	}
    	
    	List<WebElement> y_list = year_list.getOptions();
    	int total_year = y_list.size();
    	System.out.println("Total number of years : " + total_year);
    	
    	for(WebElement ele : y_list) {
    		String y_name = ele.getText();
    		System.out.println("Years in List : " + y_name);
    	}
    	
    	List<WebElement> g_list = gender_list.getOptions();
    	int total_gender = d_list.size();
    	System.out.println("Total number of genders : " + total_gender);
    	
    	for(WebElement ele : g_list) {
    		String g_name = ele.getText();
    		System.out.println("Genders in List : " + g_name);
    	}
    	
    	
    	
    }
    
    @AfterTest
    public void tearDown() {
    	
    	driver.quit();
    	
    }

}
