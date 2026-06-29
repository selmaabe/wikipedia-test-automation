package com.wikipedia.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    // @FindBy — PageFactory bu elementi otomatik bulur
    @FindBy(id = "searchInput")
    private WebElement searchBox;

    @FindBy(id = "search-form")
    private WebElement searchForm;

    @Override
    public String getPageUrl() {
        return "https://www.wikipedia.org";
    }

    public void searchFor(String keyword) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(keyword);
        searchForm.submit();
    }

    public boolean isSearchBoxVisible() {
        return searchBox.isDisplayed();
    }
}