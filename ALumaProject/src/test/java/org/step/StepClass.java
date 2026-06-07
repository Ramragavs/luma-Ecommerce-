package org.step;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepClass {

    WebDriver driver;
    WebDriverWait wait;

    @Given("Select a product")
    public void selectAProduct() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.manage().window().maximize();
        driver.get("https://magento.softwaretestingboard.com");

        driver.findElement(By.linkText("Sign In")).click();
        driver.findElement(By.id("email")).sendKeys("ramragavs04@gmail.com");
        driver.findElement(By.id("pass")).sendKeys("Shift@123");
        driver.findElement(By.id("send2")).click();

        wait = new WebDriverWait(driver, Duration.ofSeconds(2));

//      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Welcome')]")));

        driver.findElement(By.linkText("Argus All-Weather Tank")).click();
        System.out.println("done product is seen");
    }

    @When("Add those products to cart")
    public void addThoseProductsToCart() throws InterruptedException {
    	System.out.println("product have to click");
    	Thread.sleep(10000);
    	driver.findElement(By.xpath("//div[text()='XS']")).click();
    	driver.findElement(By.id("option-label-color-93-item-52")).click();
    	driver.findElement(By.id("product-addtocart-button")).click();
    	System.out.println("Product added to cart.");
    }

    @Then("Select those amounts")
    public void selectThoseAmounts() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.findElement(By.className("showcart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("top-cart-btn-checkout")));
        System.out.println("Product visible in cart.");
    }

    @Then("Proceed to check out")
    public void proceedToCheckOut() {

    	driver.findElement(By.id("top-cart-btn-checkout")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));

        System.out.println("Checkout page reached.");

        System.out.println("Product is succeesfull Ordered");
        System.out.println("Program has been sucessfuly executed");

        driver.quit();
    }
    
}