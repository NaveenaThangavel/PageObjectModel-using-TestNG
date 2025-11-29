package Sana;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Window_Handles {


		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.amazon.in/Blackt-Electrotech-Microwave-Occupancy-Detector/dp/B07FDVY9HR/ref=pd_sbs_d_sccl_1_4/260-9100888-0782452?pd_rd_w=EexDe&content-id=amzn1.sym.6d240404-f8ea-42f5-98fe-bf3c8ec77086&pf_rd_p=6d240404-f8ea-42f5-98fe-bf3c8ec77086&pf_rd_r=PA6EQFS6R33HBTYH4YXF&pd_rd_wg=pckSn&pd_rd_r=c81dd19b-3b07-40b7-ab72-9cf98dd774cb&pd_rd_i=B07FDVY9HR&psc=1");
			driver.manage().window().maximize();
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("(//div[@class='sponsored-products-truncator-afo-4  sponsored-products-truncator-truncated'])[2]")).click();
			driver.findElement(By.xpath("(//div[@class='sponsored-products-truncator-afo-4  sponsored-products-truncator-truncated'])[2]")).click();
			driver.findElement(By.xpath("(//div[@class='sponsored-products-truncator-afo-4  sponsored-products-truncator-truncated'])[2]")).click();
			driver.findElement(By.xpath("(//div[@class='sponsored-products-truncator-afo-4  sponsored-products-truncator-truncated'])[2]")).click();

			
			//*[@id="ProductTitle-2"]/a/div/span
			//html/body/div[2]/div/div[2]/div[12]/div/div/div/div[1]/div[1]/div/div[2]/div[2]/div[1]/a/div/span
			driver.findElement(By.xpath("(//div[@id=\"sp_detail_thematic-prime_theme_for_non_prime_members_B0D8484R3S_title\"])/div[2]")).click();
			Set<String> WindowHandles = driver.getWindowHandles();
			List<String> WindowHandlesList = new ArrayList<>(WindowHandles);
			
			System.out.println("Total No. of windows"+WindowHandlesList.size());
			
			driver.switchTo().window(WindowHandlesList.get(3));
			Thread.sleep(2000);
			driver.switchTo().window(WindowHandlesList.get(1));
			Thread.sleep(2000);
			driver.switchTo().window(WindowHandlesList.get(4));
						
		}

	}


        
