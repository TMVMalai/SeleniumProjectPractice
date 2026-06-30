package testCases;

import CommonFunctions.CommonFunctions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static utils.BaseClass.sendText;

@Listeners(utils.ListnerImplementation.class)
public class AmazonWebSite extends CommonFunctions{

    @BeforeMethod
    public void loginSetup(){
        new CommonFunctions().LoginSetup("https://www.amazon.com/");
    }

    @Test
    public void searchMobiles() throws InterruptedException {
        //div[@data-cy='title-recipe']//h2[contains(@class,'a-size-medium a-spacing-none a-color-base a-text-normal')]
        WebElement searchArea = driver.findElement(By.xpath("//input[@type='text']"));
        sendText(searchArea,"Mobiles under 15000");
        searchArea.sendKeys(Keys.ENTER);
        List<WebElement> results = driver.findElements(By.xpath("//div[@data-cy='title-recipe']//span[not(contains(@class,'a-color-secondary'))]//ancestor::div//following-sibling::a//h2"));
        List<String> mobileNames = new ArrayList<>();
        for(WebElement element : results){
            mobileNames.add(element.getText());
        }
        for(String s : mobileNames){
            System.out.println(s);
        }
        Thread.sleep(15000);
    }
}
