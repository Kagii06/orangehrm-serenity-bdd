package tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static ui.LoginPage.*;

public class Login {
    public static Performable withCredentials(String username, String password) {
        return Task.where("{0} enter into the username and password",
                //enter the value into the field
                Enter.theValue(username).into(USER_NAME),
                Enter.theValue(password).into(PASSWORD),
                //click the login button
                Click.on(BTN_LOGIN)
        );
    }
}
