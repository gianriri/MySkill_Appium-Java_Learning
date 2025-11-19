package cucumber.mobilePage;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class homePage {
    AndroidDriver driver;

    By nameForm = By.id("com.fghilmany.dietmealapp:id/et_name");
    By weightForm = By.id("com.fghilmany.dietmealapp:id/et_weight");
    By heightForm = By.id("com.fghilmany.dietmealapp:id/et_height");
    By genderChoice = By.id("com.fghilmany.dietmealapp:id/rb_male");
    By nextButton = By.id("com.fghilmany.dietmealapp:id/bt_next");

    public homePage(AndroidDriver driver){
        this.driver = driver;
    }

    public void InputForm(String name, String weight, String height){
        driver.findElement(nameForm).sendKeys(name);
        driver.findElement(weightForm).sendKeys(weight);
        driver.findElement(heightForm).sendKeys(height);
    }

    public void chooseGender(){
        driver.findElement(genderChoice).click();
    }

    public void clickNext(){
        driver.findElement(nextButton).click();
    }
}
