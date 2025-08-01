package driver;

import constants.Paths;
import net.thucydides.core.webdriver.DriverSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;

public class DriverManager implements DriverSource {

    // Method to configure ChromeOptions for setting the default download directory
    public WebDriver newDriver() {
        try {
            ChromeOptions options = new ChromeOptions();

            HashMap<String, Object> chromePrefs = new HashMap<>();

            // Set the default download directory preference (you can modify this based on serenity.conf)
            String downloadPath = Paths.DOWNLOAD_PATH; // Fallback to default path if not set in serenity.conf

            // Configure download preferences
            chromePrefs.put("download.default_directory", downloadPath);
            chromePrefs.put("download.prompt_for_download", false);
            chromePrefs.put("download.directory_upgrade", true);

            // Apply the preferences to ChromeOptions
            options.setExperimentalOption("prefs", chromePrefs);

            // Add additional Chrome options (as per your original requirements)
            options.addArguments("start-maximized");
            options.addArguments("test-type");
            options.addArguments("no-sandbox");
            options.addArguments("ignore-certificate-errors");
            options.addArguments("disable-popup-blocking");
            options.addArguments("disable-default-apps");
            options.addArguments("disable-extensions-file-access-check");
            options.addArguments("disable-infobars");
            options.addArguments("disable-gpu");
            options.addArguments("remote-allow-origins=*");

            return new ChromeDriver(options);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean takesScreenshots() {
        return false;
    }
}

