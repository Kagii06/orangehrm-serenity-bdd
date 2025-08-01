package questions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.ensure.web.ElementLocated;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Value;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class Questions {
    /***
     * Method to check if element is display or not
     * @param target which represents an element on the page.
     * @return represents an action
     */
    public static Performable verifyElementDisplay(Target target) {
        return Ensure.that(target).isDisplayed();
    }

    /***
     *
     * @param target which represents an element on the page.
     * @return a Performable object, an action, this action represents waiting until the element is visible on the page.
     */
    public static Performable verifyIconVisible(Target target) {
        return WaitUntil.the(target, WebElementStateMatchers.isVisible());
    }

    /***
     * The method to verify that the value of the element equal with expected value
     * @param target which represents an element on the page.
     * @param expected : the value expected
     * @return A Performable object that performs the verification action of checking if the value of the target is equal to the expected value.
     */
    public static Performable verifyValueElementEqual(Target target, String expected) {
        return Ensure.that(Value.of(target)).isEqualTo(expected);
    }

    /***
     * The method to verify that the text of the element equal with expected text
     * @param target which represents an element on the page.
     * @param expected : the text expected
     * @return A Performable object that performs the verification action of checking if the text of the target is equal to the expected text.
     */
    public static Performable verifyTextElementEqual(Target target, String expected) {
        return Ensure.that(Text.of(target)).isEqualTo(expected);
    }

    /***
     * The method to verify that the option is selected
     * @param target which represents an element on the page.
     * @return A Performable object that performs the verification action of checking if the option is selected
     */
    public static Performable verifyElementIsSelected(Target target) {
        return WaitUntil.the(target, WebElementStateMatchers.isSelected());
    }
}
