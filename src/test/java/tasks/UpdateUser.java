package tasks;

import interactions.Actions;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.Map;

import static ui.MyInfoPage.*;

public class UpdateUser {

    public static Performable withInformation(Map<String, String> user) {
        return Task.where("{0} enters information",
                Actions.clickOnElement(TXT_FIRSTNAME),
                Actions.clearField(TXT_FIRSTNAME), Enter.theValue(user.get("firstName")).into(TXT_FIRSTNAME),
                Actions.clearField(TXT_MIDDLENAME), Enter.theValue(user.get("middleName")).into(TXT_MIDDLENAME),
                Actions.clearField(TXT_LASTNAME), Enter.theValue(user.get("lastName")).into(TXT_LASTNAME),
                Actions.clearField(TXT_EMPLOYEE_ID), Enter.theValue(user.get("employeeId")).into(TXT_EMPLOYEE_ID),
                Actions.clearField(TXT_OTHER_ID), Enter.theValue(user.get("otherId")).into(TXT_OTHER_ID),
                Actions.clearField(TXT_DRIVERS_LICENSE_NUMBER), Enter.theValue(user.get("driversLicenseNumber")).into(TXT_DRIVERS_LICENSE_NUMBER),
                Actions.clearField(TXT_LICENSE_EXPIRY_DATE), Enter.theValue(user.get("licenseExpiryDate")).into(TXT_LICENSE_EXPIRY_DATE),
                Actions.clearField(TXT_DATE_OF_BIRTHDAY), Enter.theValue(user.get("dateOfBirth")).into(TXT_DATE_OF_BIRTHDAY),
                Click.on(SL_NATIONAL),
                Click.on(OPT_NATIONALITY.of(user.get("nationality"))),
                Click.on(SL_MARITAL),
                Click.on(OPT_MARITAL_STATUS.of(user.get("maritalStatus"))),
                Click.on(RDO_GENDER.of(user.get("gender")))
        );
    }
}
