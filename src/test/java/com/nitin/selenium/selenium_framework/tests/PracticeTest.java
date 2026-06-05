package com.nitin.selenium.selenium_framework.tests;

import org.testng.annotations.Test;

import com.nitin.selenium.selenium_framework.base.BaseClass;
import com.nitin.selenium.selenium_framework.pages.HomePage;

public class PracticeTest extends BaseClass {

    @Test
    public void formTest() throws Exception {

        setup();

        HomePage hp = new HomePage(driver);

        hp.enterName("Nitin");

        hp.enterEmail("nitin@gmail.com");

        hp.enterPhone("9876543210");

        hp.clickMale();

        Thread.sleep(3000);

        tearDown();
    }
}