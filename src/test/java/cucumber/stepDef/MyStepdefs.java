package cucumber.stepDef;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import java.net.MalformedURLException;
import java.net.URL;
import cucumber.mobilePage.homePage;

public class MyStepdefs {
    public static AndroidDriver driver; //inisiasi android driver untuk appium
    public static String baseUrl = "http://127.0.0.1:4723/"; //base url mobile untuk appium v2

    @Given("Membuka Aplikasi")
    public void membuka_aplikasi() throws MalformedURLException{
        UiAutomator2Options options = new UiAutomator2Options(); //inisiasi disired capabilities
        options.setDeviceName("realme 6");
        options.setPlatformName("Android");
        options.setPlatformVersion("11.0");
        options.setAutomationName("UiAutomator2");
        options.setApp("E:\\CV\\MySkill\\Software Quality Assurance\\Case Studies\\Bab 7 Mobile Automation\\(6) Appium Java\\Practice\\MySkill-Appium-Java-Learning\\src\\main\\resources\\Diet_meal.apk"); // set apk file directory
        options.setAutoGrantPermissions(true); // set auto accept permission request setting
        options.setCapability("autoAcceptAlerts", true); // set auto accept all possible appearing alert

        URL url = new URL(baseUrl);
        driver = new AndroidDriver(url, options); // open app

        // Waiting
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(60));
    }

    @When("Input data")
    public void input_data() {
        homePage homePage = new homePage(driver);
//(1st code)        driver.findElement(By.id("com.fghilmany.dietmealapp:id/et_name")).sendKeys("Learning");
//        driver.findElement(By.id("com.fghilmany.dietmealapp:id/et_weight")).sendKeys("70");
//        driver.findElement(By.id("com.fghilmany.dietmealapp:id/et_height")).sendKeys("175");
//        driver.findElement(By.id("com.fghilmany.dietmealapp:id/rb_male")).click();
//        driver.findElement(By.id("com.fghilmany.dietmealapp:id/bt_next")).click();

        homePage.InputForm("Learning", "70","175"); // POM
        homePage.chooseGender(); // POM
        homePage.clickNext(); // POM
    }

    @And("Klik Lanjut")
    public void klik_lanjut() {
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/rb_very_very_low")).click();
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/bt_finish")).click();
    }

    @Then("User di hompepage Diet App")
    public void user_di_hompepage_Diet_App() {
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/tv_header_name")).isDisplayed();
        // Close
        driver.quit();
    }
}
