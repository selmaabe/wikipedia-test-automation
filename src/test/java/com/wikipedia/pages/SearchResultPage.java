package com.wikipedia.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultPage extends BasePage {

    @FindBy(id = "firstHeading")
    private WebElement pageHeading;

    @FindBy(id = "searchInput")
    private WebElement searchBox;

    @Override
    public String getPageUrl() {
        return "https://en.wikipedia.org/wiki/";
    }

    // Sayfanın başlığını döndürür (örn. "Java (programming language)")
    public String getHeadingText() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText();
    }

    // Arama sonucu sayfasına gelindi mi?
    public boolean isResultPageLoaded() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.isDisplayed();
    }

    // Arama kutusunda aranan kelime görünüyor mu?
    public boolean isSearchTermVisible(String keyword) {
        return searchBox.getAttribute("value").contains(keyword);
    }
}