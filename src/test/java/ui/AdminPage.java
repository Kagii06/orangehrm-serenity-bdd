package ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class AdminPage extends PageObject {
    public static Target TXT_USERNAME = Target.the("the username field").locatedBy("//label[text()='Username']/../..//input");
    public static Target BTN_SEARCH = Target.the("the search button").locatedBy("css:button[type='submit']");
    public static Target LBL_USERNAME = Target.the("the username label").locatedBy("//div[@class='oxd-table-card']//div[text()='Admin']");
    public static Target BTN_ADD = Target.the("the add button").locatedBy("//button[text()= ' Add ']");
    public static Target IC_USER_ROLE = Target.the("the user role icon").locatedBy("//label[text()='User Role']/../..//i");
    public static Target OPT_USER_ROLE = Target.the("the user role option").locatedBy("//label[text()='User Role']/../..//span[text()='{0}']");
    public static Target TXT_EMPLOYEE_NAME = Target.the("the employee name field").locatedBy("//label[text()='Employee Name']/../..//input");
    public static Target IC_STATUS = Target.the("the status icon").locatedBy("//label[text()='Status']/../..//i");
    public static Target OPT_STATUS = Target.the("the status option").locatedBy("//label[text()='Status']/../..//span[text()='{0}']");
    public static Target TXT_PASSWORD = Target.the("the password field").locatedBy("//label[text()='Password']/../..//input");
    public static Target TXT_CONFIRM_PASSWORD = Target.the("the confirm password field").locatedBy("//label[text()='Confirm Password']/../..//input");
    public static Target BTN_SAVE = Target.the("the save button").locatedBy("//button[@type='submit']");
    public static Target LBL_USER_ROLE = Target.the("the result label").locatedBy("//div[@class='oxd-table-card']//div[text()='{0}']/../..//div[text()='{1}']");
    public static Target LBL_STATUS = Target.the("the result label").locatedBy("//div[@class='oxd-table-card']//div[text()='{0}']/../..//div[text()='{1}']");
    public static Target LBL_EMPLOYEE_NAME = Target.the("the employee name label").locatedBy("//label[text()='User Role']/../..//i");
    public static Target FIND_NAME = Target.the("name find").locatedBy("//div[@role='cell']//div[text()='{0}']");
    public static Target OPT_EMPLOYEE_NAME = Target.the("the employee name option").locatedBy("//div[@role='listbox']//span[contains(text(),'{0}')]");
}
