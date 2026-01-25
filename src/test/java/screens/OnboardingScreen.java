package screens;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import com.codeborne.selenide.SelenideElement;
import static io.appium.java_client.AppiumBy.id;
import io.qameta.allure.Step;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.SoftAssertions;
import static org.openqa.selenium.By.xpath;

public class OnboardingScreen {

  private SelenideElement
      primaryTextView = $(id("org.wikipedia.alpha:id/primaryTextView")),
      secondaryTextView = $(id("org.wikipedia.alpha:id/secondaryTextView")),
      addLanguageButton = $(id("org.wikipedia.alpha:id/addLanguageButton")),
      skipButton = $(id("org.wikipedia.alpha:id/fragment_onboarding_skip_button")),
      fowardButton = $(id("org.wikipedia.alpha:id/fragment_onboarding_forward_button")),
      doneButton = $(id("org.wikipedia.alpha:id/fragment_onboarding_done_button"));

  @Step("Проверяем, что на экране есть заголовок '{text}'")
  public OnboardingScreen checkPrimaryText(String text) {

    Assertions.assertThat(primaryTextView.getText()).as("Текст элемента").contains(text);
    return this;
  }

  @Step("Проверяем, что на экране есть текст '{text}'")
  public OnboardingScreen checkSecondaryText(String text) {
    Assertions.assertThat(secondaryTextView.getText()).as("Текст элемента").contains(text);
    return this;
  }

  @Step("Проверяем, что на экране есть кнопка добавления языка")
  public OnboardingScreen checkAddLanguageButton() {
    addLanguageButton.shouldBe(visible);
    return this;
  }

  @Step("Проверяем, что на экране есть кнопка пропуска онбординга")
  public OnboardingScreen checkSkipButton() {
    skipButton.shouldBe(visible);
    return this;
  }

  @Step("Проверяем, что скроллбар находится на странице {page} из 4")
  public OnboardingScreen checkPage(String page) {
    SelenideElement element = $(xpath("//android.widget.HorizontalScrollView[@content-desc='Page " + page + " of 4']"));
    SoftAssertions softly = new SoftAssertions();

    softly.assertThat(element.exists()).as("Элемент существует").isTrue();
    softly.assertThat(element.is(visible)).as("Элемент видим").isTrue();

    softly.assertAll();
    return this;
  }

  @Step("Проверяем, что на экране есть кнопка продвижения вперед")
  public OnboardingScreen checkForwardButton() {
    fowardButton.shouldBe(visible);
    return this;
  }

  @Step("Нажимаем на кнопку продвижения по онбордингу")
  public OnboardingScreen clickOnFowardButton() {
    fowardButton.click();
    return this;
  }

  @Step("Проверяем, что на экране есть кнопка завершения онбординга")
  public OnboardingScreen checkDoneButton() {
    doneButton.shouldBe(visible);
    return this;
  }

  @Step("Нажимаем на кнопку завершения онбординга")
  public OnboardingScreen clickOnDoneButton() {
    doneButton.click();
    return this;
  }
}
