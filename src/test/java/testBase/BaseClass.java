package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups = { "Master", "Sanity", "Regression" })
    @Parameters({ "os", "browser" })
    public void setup(String os, String br) throws IOException {
        // load properties file
        try (FileReader file = new FileReader("./src/test/resources/config.properties")) {
            p = new Properties();
            p.load(file);
        }

        // load log4j logger
        logger = LogManager.getLogger(this.getClass());

        String env = p.getProperty("execution_env");

        if (env.equalsIgnoreCase("remote")) {
            DesiredCapabilities capabilities = new DesiredCapabilities();

            // os
            switch (os.toLowerCase()) {
                case "windows": capabilities.setPlatform(Platform.WIN11); break;
                case "mac":     capabilities.setPlatform(Platform.MAC); break;
                case "linux":   capabilities.setPlatform(Platform.LINUX); break;
                default: throw new IllegalArgumentException("No matching OS: " + os);
            }

            // browser
            switch (br.toLowerCase()) {
                case "chrome":  capabilities.setBrowserName("chrome"); break;
                case "edge":    capabilities.setBrowserName("MicrosoftEdge"); break;
                case "firefox": capabilities.setBrowserName("firefox"); break;
                default: throw new IllegalArgumentException("No matching browser: " + br);
            }

            driver = new RemoteWebDriver(new URL("http://localhost:4444"), capabilities);

        } else if (env.equalsIgnoreCase("local")) {
            switch (br.toLowerCase()) {
                case "chrome":  driver = new ChromeDriver(); break;
                case "edge":    driver = new EdgeDriver(); break;
                case "firefox": driver = new FirefoxDriver(); break;
                default: throw new IllegalArgumentException("Invalid browser name: " + br);
            }
        } else {
            throw new IllegalArgumentException("Invalid execution_env: " + env);
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(p.getProperty("appURL"));
    }

    @AfterClass(groups = { "Master", "Sanity", "Regression" }, alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();   
        }
    }

    public String randomeString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomeNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(3);
    }

    /** Returns the screenshot path, or null if the screenshot could not be taken. */
    public String captureScreen(String tname) {
        if (driver == null) {
            return null;
        }
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File targetFile = new File(System.getProperty("user.dir") + File.separator + "screenshots"
                    + File.separator + tname + "_" + timeStamp + ".png");
            FileUtils.copyFile(sourceFile, targetFile);   // creates the screenshots folder if needed

            return targetFile.getAbsolutePath();
        } catch (WebDriverException | IOException e) {
            System.out.println("Screenshot skipped for " + tname + ": " + e.getMessage());
            return null;
        }
    }
}
