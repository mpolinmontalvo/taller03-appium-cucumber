package runner;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    public static AppiumDriver driver;

    @Before
    public void beforeScenario(){
        System.out.println("-------Before Scenario-----");
    }

    @After
    public void takeScreenshot(Scenario scenario) {

        if (driver == null) return;

        byte[] screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS"));

        scenario.attach(
                screenshot,
                "image/png",
                "Paso: " + scenario.getName()
        );
    }
}