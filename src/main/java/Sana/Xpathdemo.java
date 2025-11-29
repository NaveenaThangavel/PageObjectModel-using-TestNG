package Sana;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/Samsung-Galaxy-Smartphone-Titanium-Storage/dp/B0CS5XW6TN?pd_rd_w=VDVk7&content-id=amzn1.sym.a324903e-1f30-4243-bf0d-6da5ebc52115&pf_rd_p=a324903e-1f30-4243-bf0d-6da5ebc52115&pf_rd_r=WVVR6B9F0VVT7GFTWCSY&pd_rd_wg=B5ZeU&pd_rd_r=a027e6e9-d5fa-487a-82a9-e7fb27532d0f&pd_rd_i=B0CS5XW6TN&ref_=pd_hp_d_btf_unk_B0CS5XW6TN&th=1");
		driver.manage().window().maximize();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	
		driver.findElement(By.xpath("(//div[@id=\"anonCarousel13\"]/ol/li[3]/span/div/div/div/a/span/div/div[2]")).click();
		//*[@id="anonCarousel13"]/ol/li[3]/span/div/div/div/a/span/div
	}

}
