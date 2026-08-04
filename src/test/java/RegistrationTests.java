import io.qameta.allure.Story;
import org.junit.jupiter.api.*;
import pageObjects.RegistrationFormPage;

import static testdata.TestData.*;

@Story("Проверка формы регистрации")
public class RegistrationTests extends TestBase {

    RegistrationFormPage registrationFormPage = new RegistrationFormPage();

    @Test
    @DisplayName("Успешное заполнение всей формы")
    void successfulFillFormTest() {

        // Заполнение полей в таблице
        registrationFormPage
                .openPage()
                .removeBanners()
                .typeFirstName(name)
                .typeLastName(surname)
                .typeUserEmail(userEmail)
                .setGender(gender)
                .typeUserNumber(phoneNumber)
                .setDateOfBirth(birthDay, birthMonth, birthYear)
                .setSubject(subject)
                .setHobby(hobby)
                .uploadPicture(picture)
                .typeCurrentAddress(currentAddress)
                .setStateAndCity(state, city)
                .submitForm();

        //Проверка заполненных полей
        registrationFormPage
                .checkResultTable(name + " " + surname)
                .checkResultTable(userEmail)
                .checkResultTable(phoneNumber)
                .checkResultTable(gender)
                .checkResultTable(birthDay + " " + birthMonth + "," + birthYear)
                .checkResultTable(picture)
                .checkResultTable(subject)
                .checkResultTable(state)
                .checkResultTable(city);
    }

    @Test
    @DisplayName("Успешное заполнение только обязательных полей формы")
    void onlyRequiredFieldsFillTest() {

        registrationFormPage
                .openPage()
                .typeFirstName(name)
                .typeLastName(surname)
                .setGender(gender)
                .typeUserNumber(phoneNumber)
                .setDateOfBirth(birthDay, birthMonth, birthYear)
                .submitForm();
        //Проверка заполненных полей
        registrationFormPage
                .checkResultTable(name + " " + surname)
                .checkResultTable(phoneNumber)
                .checkResultTable(gender);
    }

    @Test
    @DisplayName("Проверка валидации поля \"Имя\"")
    void firstNameValidationTest() {
        registrationFormPage
                .openPage()
                .removeBanners()
                .submitForm()
                .checkFormValidation()
                .checkFirstNameValidationError()
                .checkModalIsNotVisible();
    }

    @Test
    @DisplayName("Проверка валидации поля \"Фамилия\"")
    void lastNameValidationTest() {
        registrationFormPage
                .openPage()
                .removeBanners()
                .submitForm()
                .checkFormValidation()
                .checkLastNameValidationError()
                .checkModalIsNotVisible();
    }

    @Test
    @DisplayName("Проверка валидации поля \"Номер телефона\"")
    void userNumberValidationTest() {
        // Нажимаем Submit без заполнения формы
        registrationFormPage
                .openPage()
                .removeBanners()
                .submitForm()
                .checkFormValidation()
                .checkPhoneNumberValidationError()
                .checkModalIsNotVisible();
    }
}