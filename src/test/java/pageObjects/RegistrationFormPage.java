package pageObjects;


import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pageObjects.components.CalendarComponent;
import pageObjects.components.RegistrationResultComponent;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationFormPage {

    private final CalendarComponent calendar = new CalendarComponent();
    private final RegistrationResultComponent registrationResult =
            new RegistrationResultComponent();


    private final SelenideElement firstNameInput = $("#firstName");
    private final SelenideElement lastNameInput = $("#lastName");
    private final SelenideElement userEmailInput = $("#userEmail");
    private final SelenideElement genderWrapperInput = $("#genterWrapper");
    private final SelenideElement userNumberInput = $("#userNumber");
    private final SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private final SelenideElement subjectsInput = $("#subjectsInput");
    private final SelenideElement hobbyWrapperInput = $("#hobbiesWrapper");
    private final SelenideElement pictureUploadInput =  $("#uploadPicture");
    private final SelenideElement submitButton = $("#submit");
    private final SelenideElement currentAddressInput = $("[id=currentAddress]");
    private final SelenideElement stateCityWrapper = $("#stateCity-wrapper");
    private final SelenideElement stateDropdown = $("#state");
    private final SelenideElement cityDropdown = $("#city");
    private final SelenideElement modalTitle = $("#example-modal-sizes-title-lg");
    private final SelenideElement userForm = $("#userForm");

    @Step("Открыть страницу с формой регистрации")
    public RegistrationFormPage openPage() {
        open("/automation-practice-form");
        return this;
    }

    @Step("Убрать рекламные баннеры")
    public RegistrationFormPage removeBanners() {
        executeJavaScript("document.getElementById('fixedban')?.remove();");
        executeJavaScript("document.querySelector('footer')?.remove();");
        return this;
    }

    @Step("Ввести имя: \"{value}\"")
    public RegistrationFormPage typeFirstName(String value) {
        firstNameInput.setValue(value);
        return this;
    }

    @Step("ввести фамилию: \"{value}\"")
    public RegistrationFormPage typeLastName(String value) {
        lastNameInput.setValue(value);
        return this;
    }

    @Step("Ввести email: \"{value}\"")
    public RegistrationFormPage typeUserEmail(String value) {
        userEmailInput.setValue(value);
        return this;
    }

    @Step("Выбрать пол: \"{value}\"")
    public RegistrationFormPage setGender(String value) {
        genderWrapperInput.$(byText(value)).click();
        return this;
    }

    @Step("Ввести номер телефона: \"{value}\"")
    public RegistrationFormPage typeUserNumber(String value) {
        userNumberInput.setValue(value);
        return this;
    }

    @Step("Выбрать предмет: \"{value}\"")
    public RegistrationFormPage setSubject(String value) {
        subjectsInput.setValue(value).pressEnter();
        return this;
    }

    @Step("Ввести дату рождения: {day} {month} {year}")
    public RegistrationFormPage setDateOfBirth(String day, String month, String year) {
        dateOfBirthInput.click();
        calendar.setDate(day, month, year);
        return this;
    }

    @Step("Выбрать хобби: \"{value}\"")
    public RegistrationFormPage setHobby(String value) {
        hobbyWrapperInput.$(byText(value)).click();
        return this;
    }

    @Step("Загрузить картинку: \"{value}\"")
    public RegistrationFormPage uploadPicture(String value) {
        pictureUploadInput.uploadFromClasspath(value);
        return this;
    }

    @Step("Ввести адрес: \"{value}\"")
    public RegistrationFormPage typeCurrentAddress(String value) {
        currentAddressInput.setValue(value);
        return this;
    }

    @Step("Выбрать штат: \"{value}\"")
    public RegistrationFormPage setState(String value) {
        stateDropdown.click();
        stateCityWrapper.$(byText(value)).click();

        return this;
    }

    @Step("Выбрать город: \"{value}\"")
    public RegistrationFormPage setCity(String value) {
        cityDropdown.click();
        stateCityWrapper.$(byText(value)).click();

        return this;
    }

    @Step("Выбрать штат \"{state}\" и город \"{city}\"")
    public RegistrationFormPage setStateAndCity(String state, String city) {
        setState(state);
        setCity(city);
        return this;
    }

    @Step("Отправить форму")
    public RegistrationFormPage submitForm() {
        submitButton.click();
        return this;
    }

    @Step("Проверить что поле обязательное к заполнению")
    public RegistrationFormPage checkFormValidation() {
        userForm.shouldHave(cssClass("was-validated"));
        return this;
    }
    @Step("Проверить что Имя подсвечивается красным")
    public RegistrationFormPage checkFirstNameValidationError() {
        firstNameInput.shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
        return this;
    }

    @Step("Проверить модальное окно не появилось")
    public RegistrationFormPage checkModalIsNotVisible() {
        modalTitle.shouldNotBe(visible);
        return this;
    }

    @Step("Проверить что Фамилия подсвечивается красным")
    public RegistrationFormPage checkLastNameValidationError() {
        firstNameInput.shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
        return this;
    }

    @Step("Проверить что Номер телефона подсвечивается красным")
    public RegistrationFormPage checkPhoneNumberValidationError() {
        userNumberInput.shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
        return this;
    }

    @Step("Проверить что модальное окно с результатом отображается")
    public RegistrationFormPage checkResultTable(String value) {
        registrationResult.checkResultTable(value);
        return this;
    }
}
