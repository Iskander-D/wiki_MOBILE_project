package Screens;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static io.appium.java_client.AppiumBy.accessibilityId;
import static io.appium.java_client.AppiumBy.id;

public class SearchScreen {
    private SelenideElement
            settingMenu = $(id("org.wikipedia.alpha:id/fragment_onboarding_skip_button")),
            settinSecondMenu = $(id("org.wikipedia.alpha:id/view_announcement_action_negative")),
            searchMenu = $(accessibilityId("Search Wikipedia")),
            searchText = $(id("org.wikipedia.alpha:id/search_src_text"));

    private ElementsCollection
            checkSearchResultForSpecificText = $$(id("org.wikipedia.alpha:id/fragment_search_results"));

    @Step(" Закрываем экран настроек")
    public SearchScreen closeSettingScreen() {
        settingMenu.click();
        settinSecondMenu.click();
        return this;
    }

    @Step(" Ввести поисковой запрос {text}")
    public SearchScreen insertSearchText(String text) {
        searchMenu.click();
        searchText.sendKeys(text);
        return this;
    }

    @Step(" Количество результатов должно быть больше 1")

    public SearchScreen checkSearchResultForSpecificText() {
        checkSearchResultForSpecificText.shouldHave(sizeGreaterThanOrEqual(1));
        return this;
    }
}