import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObjects.TextBoxPage;

import static testdata.TestData.*;

@Story("Проверка текстового поля")
public class TextBoxTests extends TestBase {

    @Test
    @DisplayName("Успешное заполнение всей формы")
    void successfulFillFormTest() {
        TextBoxPage textBoxPage = new TextBoxPage();
        textBoxPage.openPage();

        textBoxPage.typeUsername(name + " " + surname);
        textBoxPage.typeUserEmail(userEmail);
        textBoxPage.typeCurrentAddress(currentAddress);
        textBoxPage.typePermanentAddress(permanentAddress);
        textBoxPage.pressSubmitButton();

        textBoxPage
                .checkName(name + " " + surname)
                .checkEmail(userEmail)
                .checkCurrentAddress(currentAddress)
                .checkPermanentAddress(permanentAddress);
    }
}