package ru.example;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.openqa.selenium.By.linkText;

public class SelenideTests extends BaseTest {
    private static final String REPOSITORY = "NeverFlyDog/qa_guru_10_hw";
    private static final String ISSUE_NAME = "I'm just a beginner";

    @Test
    void issueSearchTest() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        open("/");
        $(".header-search-button").click();
        $("#query-builder-test").sendKeys(REPOSITORY);
        $("#query-builder-test").submit();

        $(linkText(REPOSITORY)).click();

        $("#issues-tab").click();
        $(linkText(ISSUE_NAME)).should(exist);
    }
}
