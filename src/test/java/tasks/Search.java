package tasks;

import interactions.Actions;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class Search {
    /***
     *
     * @param keyword : the key you want to search
     * @param field: the field to you enter the key
     * @param searchButton: the search button
     * @return A Performable
     */
    public static Performable byKeyword(String keyword, Target field, Target searchButton) {
        return Task.where("{0} search with keyword " + keyword,
                Enter.theValue(keyword).into(field),
                WaitUntil.the(searchButton, WebElementStateMatchers.isVisible()),
                Click.on(searchButton)
        );
    }

    /***
     *
     * @param keyword: the key you want to search
     * @param field: the field to you enter the key
     * @param option: the option you want to find and choose
     * @param searchButton : the search button
     * @return A Performable
     */
    public static Performable byKeywordToOption(String keyword, Target field, Target option, Target searchButton) {
        return Task.where("{0} search with keyword " + keyword,
                Enter.theValue(keyword).into(field),
                Actions.clickOnElement(option),
                WaitUntil.the(searchButton, WebElementStateMatchers.isVisible()),
                Click.on(searchButton)
        );
    }
}
