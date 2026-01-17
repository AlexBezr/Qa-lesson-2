import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class SearchTests {
    @Test
    void successfulSearchTest() {
        open("https://ya.ru/");
        $("#text")
                .setValue("vk")
                .pressEnter();
        $("body").shouldHave(text("vk.com"));
        $$("a")
                .findBy(text("vk.com"))
                .click();
    }