package pageObjects.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class RegistrationResultComponent {

    private final SelenideElement resultTable = $(".table-responsive");


    public RegistrationResultComponent checkResultTable(String value) {
        resultTable.shouldHave(text(value));
        return this;
    }


}