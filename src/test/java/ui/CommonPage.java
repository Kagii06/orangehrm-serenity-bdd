package ui;

import net.serenitybdd.screenplay.targets.Target;

public class CommonPage {
    public static Target ITEM_MENU = Target.the("item menu on sidebar").locatedBy("//span[text()='{0}']");
    public static Target IC_LOADING = Target.the("icon loading").locatedBy("//div[@class='oxd-loading-spinner']");
}
