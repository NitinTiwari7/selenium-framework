package com.nitin.selenium.selenium_framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
    }

    By name = By.id("name");

    By email = By.id("email");

    By phone = By.id("phone");

    By male = By.id("male");

    public void enterName(String username) {

        driver.findElement(name).sendKeys(username);
    }

    public void enterEmail(String mail) {

        driver.findElement(email).sendKeys(mail);
    }

    public void enterPhone(String mobile) {

        driver.findElement(phone).sendKeys(mobile);
    }

    public void clickMale() {

        driver.findElement(male).click();
    }
}