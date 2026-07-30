import org.junit.jupiter.api.*;
import pageObjects.RegistrationFormPage;

import static testdata.TestData.*;

public class RegistrationTests extends TestBase {

    RegistrationFormPage registrationFormPage = new RegistrationFormPage();

    @Test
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