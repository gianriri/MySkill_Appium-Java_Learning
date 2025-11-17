import io.appium.java_client.android.AndroidDriver;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class mobile {
    public static AndroidDriver driver; //inisiasi android driver untuk appium
    public static String baseUrl = "http://127.0.0.1:4723/"; //base url mobile untuk appium v2

    @Test
    public void main() throws MalformedURLException {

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

        // Process flow
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/et_name")).sendKeys("Learning");
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/et_weight")).sendKeys("70");
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/et_height")).sendKeys("175");
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/rb_male")).click();
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/bt_next")).click();
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/rb_very_very_low")).click();
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/bt_finish")).click();

        // Assertion
        driver.findElement(By.id("com.fghilmany.dietmealapp:id/tv_header_name")).isDisplayed();

    }
}