package com.wikipedia.stepdefinitions;

import com.wikipedia.pages.HomePage;
import com.wikipedia.pages.SearchResultPage;
import com.wikipedia.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class HomeSteps {

    private HomePage homePage;
    private SearchResultPage searchResultPage;

    @Before
    public void setUp() {
        homePage = new HomePage();
        searchResultPage = new SearchResultPage();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("Kullanıcı Wikipedia ana sayfasındadır")
    public void kullanıcıWikipediaAnaSayfasındadır() {
        homePage.navigateTo();
    }

    @When("Kullanıcı {string} kelimesini arar")
    public void kullanıcıKelimesiniArar(String keyword) {
        homePage.searchFor(keyword);
    }

    @Then("Arama sonuç sayfası yüklenir")
    public void aramaSonucSayfasıYüklenir() {
        Assert.assertTrue(searchResultPage.isResultPageLoaded(),
                "Arama sonuç sayfası yüklenmedi!");
    }

    @And("Sayfa başlığı {string} içerir")
    public void sayfaBaşlığıİçerir(String expectedText) {
        Assert.assertTrue(
                searchResultPage.getHeadingText().contains(expectedText),
                "Başlık beklenen metni içermiyor: " + expectedText
        );
    }

    @Then("Arama kutusu görünür olmalıdır")
    public void aramaKutusuGörünürOlmalıdır() {
        Assert.assertTrue(homePage.isSearchBoxVisible(),
                "Arama kutusu görünür değil!");
    }
}