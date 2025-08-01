package test;

import tasks.Login;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.annotations.CastMember;
import org.junit.jupiter.api.BeforeEach;
import tasks.Navigate;

import static constants.KeyValue.PASSWORD;
import static constants.KeyValue.USER_NAME;

public class BaseTest {

    @CastMember(name = "Kag")
    Actor kag;

    @BeforeEach
    void loginOrangeHRMWeb() {
        kag.attemptsTo(
                Navigate.toTheHomePage(),
                Login.withCredentials(USER_NAME, PASSWORD)
        );
    }
}

