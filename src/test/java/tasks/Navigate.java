package tasks;

import interactions.Actions;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Open;
import ui.LoginPage;

import static ui.CommonPage.ITEM_MENU;

public class Navigate {

    public static Performable toTheHomePage() {
        return Open.browserOn(new LoginPage());
    }

    /***
     *
     * @param menu: the menu item in the sidebar
     * @return A Performable object that performs the action , this action navigate to page you want
     */
    public static Performable toMenuPage(String menu) {
        return Actions.clickOnElement(ITEM_MENU.of(menu));
    }
}


