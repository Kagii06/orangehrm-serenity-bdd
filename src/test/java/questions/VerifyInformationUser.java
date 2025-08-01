package questions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Value;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Map;

import static ui.MyInfoPage.*;

public class VerifyInformationUser {

    public static Performable withResult(Map<String, String> user) {
        return Task.where("{0} compares the result with the information",
                // Ensure that the text in the fields matches the values from the map
                Ensure.that(Value.of(TXT_FIRSTNAME)).isEqualTo(user.get("firstName")),
                Ensure.that(Value.of(TXT_MIDDLENAME)).isEqualTo(user.get("middleName")),
                Ensure.that(Value.of(TXT_LASTNAME)).isEqualTo(user.get("lastName")),
                Ensure.that(Value.of(TXT_EMPLOYEE_ID)).isEqualTo(user.get("employeeId")),
                Ensure.that(Value.of(TXT_OTHER_ID)).isEqualTo(user.get("otherId")),
                Ensure.that(Value.of(TXT_DRIVERS_LICENSE_NUMBER)).isEqualTo(user.get("driversLicenseNumber")),
                Ensure.that(Value.of(TXT_LICENSE_EXPIRY_DATE)).isEqualTo(user.get("licenseExpiryDate")),
                Ensure.that(Value.of(TXT_DATE_OF_BIRTHDAY)).isEqualTo(user.get("dateOfBirth")),
                Ensure.that(Text.of(SL_MARITAL)).isEqualTo(user.get("maritalStatus")),
                Ensure.that(Text.of(SL_NATIONAL)).isEqualTo(user.get("nationality")),
                WaitUntil.the(CHECK_GENDER.of(user.get("gender")), WebElementStateMatchers.isSelected())
        );
    }
}
