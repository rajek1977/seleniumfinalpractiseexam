package selefour.seleniumfourth.CucumberOptions;

import org.openqa.selenium.WebDriver;

public class Hooks {

    private WebDriver driver;

    // Use Dependency Injection or a Base class to get your driver instance
//    public Hooks() {
//        this.driver = DriverManager.getDriver(); 
//    }
//
//    @AfterStep
//    public void addScreenshot(Scenario scenario) {
//        // Capture screenshot as a byte array
//        final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//        
//        // Attach it to the report
//        // Parameters: (byte array, media type, name for the attachment)
//        scenario.attach(screenshot, "image/png", "Step Screenshot");
//    }
}

