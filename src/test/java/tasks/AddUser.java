package tasks;

import interactions.Actions;
import interactions.IWaits;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;

import java.util.Map;

import static ui.AdminPage.*;

public class AddUser {
    public static Performable withInformationUser(Map<String, String> account) {
        return Task.where("{0} enter information of account",
                //click the element
                Actions.clickOnElement(IC_USER_ROLE),
                Actions.clickOnElement(OPT_USER_ROLE.of(account.get("userRole"))),
                Actions.clickOnElement(TXT_EMPLOYEE_NAME),
                //enter the value into the field
                Actions.enterField(account.get("employeeName"), TXT_EMPLOYEE_NAME),
                //wait until element is clickable
                Actions.clickOnElement(OPT_EMPLOYEE_NAME.of(account.get("employeeName"))),
                Actions.clickOnElement(IC_STATUS),
                Actions.clickOnElement(OPT_STATUS.of(account.get("status"))),
                Actions.enterField(account.get("userName"), TXT_USERNAME),
                Actions.enterField(account.get("password"), TXT_PASSWORD),
                Actions.enterField(account.get("confirmPassword"), TXT_CONFIRM_PASSWORD),
                Actions.clickOnElement(BTN_SAVE),
                //wait load the page
                IWaits.iconLoadingPresent(5)
        );
    }
}
