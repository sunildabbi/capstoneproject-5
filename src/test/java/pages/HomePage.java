package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


public class HomePage {


   WebDriver driverObj;

   public HomePage(WebDriver driver) {
       this.driverObj = driver;
   }
       
   By downloadExtendMenu = By.linkText("Extend");
   By getWordpressMenu = By.linkText("Get WordPress");
   By communityMenu = By.linkText("Community");
   By photoDirectoryMenu = By.linkText("Photo Directory");

   public void mouseOverDownload() {
       Actions act = new Actions(driverObj);
       act.moveToElement(driverObj.findElement(downloadExtendMenu)).perform();
   }

   public void clickGetWordpress() {
       driverObj.findElement(getWordpressMenu).click();
   }

   public void clickCommunity() {
       driverObj.findElement(communityMenu).click();
   }

   public void clickPhotoDirectory() {
       driverObj.findElement(photoDirectoryMenu).click();
   }
}