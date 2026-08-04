package pageObjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxPage {

    //Elements
    private final SelenideElement userName = $("#userName");
    private final SelenideElement userEmail = $("#userEmail");
    private final SelenideElement currentAddress = $("#currentAddress");
    private final SelenideElement permanentAddress = $("#permanentAddress");
    private final SelenideElement submitButton = $("#submit");

    //Actions
    @Step("Открыть страницу")
    public void openPage() {
        open("/text-box/");
    }

    @Step("Ввести имя: \"{value}\"")
    public TextBoxPage typeUsername(String value) {
        userName.setValue(value);
        return this;
    }

    @Step("Ввести email: \"{value}\"")
    public TextBoxPage typeUserEmail(String value) {
        userEmail.setValue(value);
        return this;
    }

    @Step("Ввести текущий адрес: \"{value}\"")
    public TextBoxPage typeCurrentAddress(String value) {
        currentAddress.setValue(value);
        return this;
    }

    @Step("Ввести второй адрес: \"{value}\"")
    public TextBoxPage typePermanentAddress(String value) {
        permanentAddress.setValue(value);
        return this;
    }

    @Step("Отправить форму")
    public TextBoxPage pressSubmitButton() {
        submitButton.click();
        return this;
    }

    @Step("Проверить что Имя отображается корректно")
    public TextBoxPage checkName(String value) {
        $("#output #name").shouldHave(text(value));
        return this;
    }

    @Step("Проверить что email отображается корректно")
    public TextBoxPage checkEmail(String value) {
        $("#output #email").shouldHave(text(value));
        return this;
    }

    @Step("Проверить что текущий адрес отображается корректно")
    public TextBoxPage checkCurrentAddress(String value) {
        $("#output #currentAddress").shouldHave(text(value));
        return this;
    }

    @Step("Проверить что второй адрес отображается корректно")
    public TextBoxPage checkPermanentAddress(String value) {
        $("#output #permanentAddress").shouldHave(text(value));
        return this;
    }
}
