package pages;



import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;



public class DownloadPageClass {



WebDriver driverObj;



public DownloadPageClass(WebDriver driver) {

this.driverObj = driver;

}



By headingText = By.xpath("//h1[contains(text(),'Get WordPress')]");



public String getHeadingText() {

return driverObj.findElement(headingText).getText();

}

}