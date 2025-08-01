package questions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;

import java.util.Map;

import static ui.AdminPage.*;

public class VerifyInformationAccount {
    public static Performable withResult(Map<String, String> account) {
        return Task.where("{0} compares the result with the information",
//                 Ensure that the text in the fields matches the values from the map
                Ensure.that(LBL_USERNAME.of(account.get("userName"))).isDisplayed(),
                Ensure.that(LBL_EMPLOYEE_NAME.of(account.get("userName"), account.get("employeeName"))).isDisplayed(),
                Ensure.that(LBL_USER_ROLE.of(account.get("userName"), account.get("userRole"))).isDisplayed(),
                Ensure.that(LBL_STATUS.of(account.get("userName"), account.get("status"))).isDisplayed()
        );
    }
}
