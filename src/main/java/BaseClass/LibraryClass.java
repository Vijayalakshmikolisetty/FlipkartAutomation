package BaseClass;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LibraryClass {

    protected static WebDriver driver;
    public static Properties config = new Properties();
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);

    // initialize driver
    public static void initializeBrowser() {
        loadConfig(); // ✅ Load config before using

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Load properties file
    public static void loadConfig() {
        try {
            //FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        	FileInputStream fis = new FileInputStream("src/test/resources/Configuration.Properties/config.properties");


        	config.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // open url
    public static void openApplication() {
        String url = config.getProperty("url");
        driver.get(url);
        logger.info("Navigated to url");
    }

    // alternate open method
    public static void openApplication(String url) {
        driver.get(url);
    }

    // close browser
    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
