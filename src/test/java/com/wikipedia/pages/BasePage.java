package com.wikipedia.pages;

import com.wikipedia.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Her sayfa kendi URL'ini döndürür
    public abstract String getPageUrl();

    // Sayfayı aç
    public void navigateTo() {
        driver.get(getPageUrl());
    }

    // Sayfa başlığını getir
    public String getTitle() {
        return driver.getTitle();
    }
}