import org.junit.jupiter.api.Test;
import testdata.pageObjects.TextBoxPage;

import static testdata.TestData.*;

public class TextBoxTests extends TestBase {

    @Test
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