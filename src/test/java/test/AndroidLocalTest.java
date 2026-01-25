package test;

import screens.ComponentScreen;
import screens.OnboardingScreen;
import screens.SearchScreen;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@Owner("Aleksandr Drozenko")
@Feature("Тесты мобильного приложения Википедия")
@DisplayName("Мобильные тесты Википедия на локальном эмуляторе")
@Tag("local")
public class AndroidLocalTest extends TestBase {
    ComponentScreen componentScreen = new ComponentScreen();
    OnboardingScreen onboardingScreen = new OnboardingScreen();
    SearchScreen searchScreen = new SearchScreen();


    @Test
    @AllureId("41759")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Проверка первой страницы онбординга")
    public void onboardingFirstScreenTest() {
//        componentScreen.removePopUp(); // Работает на старых приложениях андроида
        onboardingScreen
                .checkPage("1")
                .checkPrimaryText("The Free Encyclopedia\n…in over 300 languages")
                .checkSecondaryText("We’ve found the following on your device:")
                .clickOnFowardButton()
                .checkPrimaryText("New ways to explore")
                .checkSecondaryText("Dive down the Wikipedia rabbit hole with a constantly updating Explore feed.")
                .clickOnFowardButton()
                .checkPrimaryText("Reading lists with sync")
                .checkSecondaryText("You can make reading lists from articles you want to read later")
                .clickOnFowardButton()
                .checkPrimaryText("Data & Privacy")
                .checkSecondaryText("We believe that you should not have to provide personal information to participate")
                .checkDoneButton();
    }

    @AllureId("41760")
    @ValueSource(strings = {"Porsche", "BMW"})
    @ParameterizedTest(name = "Делаем запрос: {0}")
    @DisplayName("Проверка количество результатов поиска {0}")
    void articleTest(String value) {
        searchScreen.closeSettingScreen()
                    .insertSearchText(value)
                    .checkSearchResultForSpecificText();
    }
}


