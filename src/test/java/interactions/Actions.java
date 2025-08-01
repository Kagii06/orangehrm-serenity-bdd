package interactions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.Keys;

public class Actions {
    public static Performable clickOnElement(Target target) {
        return Task.where("{0} click on the element",
                IWaits.elementVisible(target),
                Click.on(target)
        );
    }

    public static Performable clearField(Target target) {
        return Task.where("{0} clear data in the field",
           SendKeys.of(Keys.CONTROL + "a" + Keys.DELETE).into(target)
        );
    }

    public static Performable enterField(String value, Target target) {
        return Enter.theValue(value).into(target);
    }

    public static Performable enterDataInFIeld(Target target, CharSequence text) {
        return Task.where("{0} send data in the field", SendKeys.of(text).into(target)
            );
    }
}
