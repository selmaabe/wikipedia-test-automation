package com.wikipedia.api;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class WikiApiTest {

    private static final String BASE_URI = "https://en.wikipedia.org/api/rest_v1";
    private static final String USER_AGENT = "WikipediaTestAutomation/1.0 (student-project)";

    private Response getResponse(String path) {
        return given()
                .baseUri(BASE_URI)
                .header("Accept", "application/json")
                .header("User-Agent", USER_AGENT)
                .when()
                .get(path)
                .andReturn();
    }

    @Test(description = "Var olan bir Wikipedia sayfası 200 dönmeli")
    public void testExistingPageReturns200() {
        Response response = getResponse("/page/summary/Java_(programming_language)");
        Assert.assertEquals(response.getStatusCode(), 200,
                "Beklenen status code 200 değil!");
    }

    @Test(description = "Olmayan bir sayfa 404 dönmeli")
    public void testNonExistingPageReturns404() {
        try {
            given()
                    .baseUri(BASE_URI)
                    .header("Accept", "application/json")
                    .header("User-Agent", USER_AGENT)
                    .when()
                    .get("/page/summary/bu_sayfa_kesinlikle_yoktur_xyz123");

            // Buraya gelirse 404 gelmedi demek — test fail
            Assert.fail("404 beklendi ama farklı bir response geldi!");

        } catch (Exception e) {
            // Exception mesajında "404" geçiyor mu kontrol et
            Assert.assertTrue(e.getMessage().contains("404"),
                    "404 hatası beklendi ama farklı bir hata geldi: " + e.getMessage());
        }
    }

    @Test(description = "Java sayfasının başlığı doğru olmalı")
    public void testPageTitleIsCorrect() {
        Response response = getResponse("/page/summary/Java_(programming_language)");
        Assert.assertEquals(response.getStatusCode(), 200);
        String title = response.jsonPath().getString("title");
        Assert.assertTrue(title.contains("Java"),
                "Başlık 'Java' içermiyor: " + title);
    }

    @Test(description = "Sayfa özeti boş olmamalı")
    public void testPageSummaryIsNotEmpty() {
        Response response = getResponse("/page/summary/Java_(programming_language)");
        Assert.assertEquals(response.getStatusCode(), 200);
        String extract = response.jsonPath().getString("extract");
        Assert.assertNotNull(extract, "Sayfa özeti null!");
        Assert.assertFalse(extract.isEmpty(), "Sayfa özeti boş!");
    }
}