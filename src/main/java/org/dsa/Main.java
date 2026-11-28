package org.dsa;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    static void main() {
        // I create an instance of a driver.
        WebDriver driver = new ChromeDriver();


        // I then open a link in the browser.
        driver.get("https://www.saucedemo.com/");
    }
}
