package interactions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static ui.CommonPage.IC_LOADING;

public class IWaits {
    public static Performable sleep(long s) {
        return Task.where("{0} sleep",
                actor ->
                {
                    try {
                        Thread.sleep(s);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );
    }

    public static Performable elementVisible(Target target) {
        return Task.where("{0} wait element is visible",
                WaitUntil.the(target, isVisible())
        );
    }

    public static Performable iconLoadingPresent(int s) {
        return Task.where("{0} wait icon loading is visible",
                WaitUntil.the(IC_LOADING, isPresent())  // Kiểm tra sự tồn tại của phần tử
                        .forNoMoreThan(s).seconds()    // Đợi tối đa 5 giây
        );
    }
}

