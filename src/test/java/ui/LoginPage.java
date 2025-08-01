package ui;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("page:webdriver.base.url")
public class LoginPage extends PageObject {
    public static Target USER_NAME = Target.the("User name field").located(By.name("username"));
    public static Target PASSWORD = Target.the("Password field").located(By.name("password"));
    public static Target BTN_LOGIN = Target.the("Login button").locatedBy("css:button[type='submit']");
}
