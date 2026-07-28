package testdata.pageObjects;

import com.codeborne.selenide.SelenideElement;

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
    public void openPage() {
        open("/text-box/");
    }

    public TextBoxPage typeUsername(String value) {
        userName.setValue(value);
        return this;
    }

    public TextBoxPage typeUserEmail(String value) {
        userEmail.setValue(value);
        return this;
    }

    public TextBoxPage typeCurrentAddress(String value) {
        currentAddress.setValue(value);
        return this;
    }

    public TextBoxPage typePermanentAddress(String value) {
        permanentAddress.setValue(value);
        return this;
    }

    public TextBoxPage pressSubmitButton() {
        submitButton.click();
        return this;
    }

    public TextBoxPage checkName(String value) {
        $("#output #name").shouldHave(text(value));
        return this;
    }

    public TextBoxPage checkEmail(String value) {
        $("#output #email").shouldHave(text(value));
        return this;
    }

    public TextBoxPage checkCurrentAddress(String value) {
        $("#output #currentAddress").shouldHave(text(value));
        return this;
    }

    public TextBoxPage checkPermanentAddress(String value) {
        $("#output #permanentAddress").shouldHave(text(value));
        return this;
    }
}
