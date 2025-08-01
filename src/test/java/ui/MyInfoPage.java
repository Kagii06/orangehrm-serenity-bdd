package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MyInfoPage {
    public static final Target TXT_FIRSTNAME = Target.the("the first name field").located(By.name("firstName"));
    public static final Target TXT_MIDDLENAME = Target.the("the middle name field").located(By.name("middleName"));
    public static final Target TXT_LASTNAME = Target.the("the last name field").located(By.name("lastName"));
    public static final Target TXT_EMPLOYEE_ID = Target.the("the employee id field").locatedBy("//label[text()='Employee Id']/../..//input");
    public static final Target TXT_OTHER_ID = Target.the("the other id field").locatedBy("//label[text()='Other Id']/../..//input");
    public static final Target TXT_DRIVERS_LICENSE_NUMBER = Target.the("the drivers license number field").locatedBy("//label[contains(text(),'License Number')]/../..//input");
    public static final Target TXT_LICENSE_EXPIRY_DATE = Target.the("the license expiry date field").locatedBy("//label[text()='License Expiry Date']/../..//input");
    public static final Target TXT_DATE_OF_BIRTHDAY = Target.the("the date of birthday field").locatedBy("//label[text()='Date of Birth']/../..//input");
    public static final Target SL_NATIONAL = Target.the("the select of nationality").locatedBy("//label[text()='Nationality']/../..//div[@tabindex=0]");
    public static final Target OPT_NATIONALITY = Target.the("the nationality option ").locatedBy("//label[text()='Nationality']/../..//div[@role='option']//span[text()='{0}']");
    public static final Target SL_MARITAL = Target.the("the select marital").locatedBy("//label[text()='Marital Status']/../..//div[@tabindex=0]");
    public static final Target OPT_MARITAL_STATUS = Target.the("the marital status").locatedBy("//label[text()='Marital Status']/../..//span[text()='{0}']");
    public static final Target CHECK_GENDER = Target.the("the gender").locatedBy("//label[text()='{0}']/..//input");
    public static final Target BTN_SAVE = Target.the("the save button").locatedBy("//p[text()=' * Required']/../button");
    public static final Target NOTIFICATION_SUCCESS = Target.the("the notification success").locatedBy("//div[contains(@class,'oxd-toast-container')]//p[text()='Success']");
    public static final Target IC_LOADING = Target.the("the loading icon").locatedBy("//div[@class='oxd-form-loader']/div/div");
    public static final Target RDO_GENDER = Target.the("the gender radio button").locatedBy("//label[text()='{0}']");
}
