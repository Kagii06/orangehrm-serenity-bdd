package browsers;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Browser;
import net.serenitybdd.screenplay.actions.Evaluate;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class BrowserManage {
    /***
     * This method opens a new browser tab with the provided URL.
     * @param targetUrl : url you want to open
     * @return a Performable task that, when executed, opens a new tab with the given URL.
     */
    public static Performable openNewTab(String targetUrl) {
        return Task.where(
                Evaluate.javascript("window.open(arguments[0], '_blank');", targetUrl)
        );
    }

    /***
     * The method to switch to the other tab when browser has two tabs
     * @return a Performable task that switches the browser context to the other open tab.
     */
    public static Performable switchOtherTab() {
        return Switch.toTheOtherWindow();
    }

    /***
     * The method to switch to the other tab when browser has two tabs
     * @return a Performable task that switches the browser context to the other open tab.
     */
    public static Performable switchToTabByIndex(int index) {
        return Task.where("{0} switches to tab by index",
                actor -> {
                    // Sử dụng Serenity.getDriver() để lấy WebDriver
                    WebDriver driver = Serenity.getDriver();

                    // Lấy tất cả các window handles
                    List<String> windowHandles = driver.getWindowHandles().stream().toList();

                    if (index < windowHandles.size()) {
                        // Chuyển qua tab tại index đã cho
                        driver.switchTo().window(windowHandles.get(index));
                    } else {
                        throw new IndexOutOfBoundsException("Invalid tab index: " + index);
                    }
                }
        );
    }

    /***
     * The method to refresh the page
     * @return a Performable task that refresh the page
     */
    public static Performable freshPage() {
        return Browser.refreshPage();
    }
}
