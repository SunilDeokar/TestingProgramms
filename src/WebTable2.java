import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class WebTable2 {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

         List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        System.out.println(rows.size());

        List<WebElement> authorColumn=driver.findElements(By.xpath("//table[@name='BookTable']//td[2]"));
        List<WebElement> priceColumn=driver.findElements(By.xpath("//table[@name='BookTable']//td[4]"));
        int price=0;
        int totalPrice=0;

        ChromeOptions option=new ChromeOptions();
        option.addArguments("--headless=new");

        WebDriver driver1=new ChromeDriver(option);

        for(int i=0; i<rows.size()-1;i++){
            String authorName=authorColumn.get(i).getText();
            String price2=priceColumn.get(i).getText();
            totalPrice=totalPrice+Integer.parseInt(price2);

            if(authorName.equals("Mukesh")){
                String price1=priceColumn.get(i).getText();
                price=price+Integer.parseInt(price1);
            }
        }
        System.out.println("Price Of the Books Written by Mukesh: "+price);
        System.out.println("Price Of the Books: "+totalPrice);

    }
}
