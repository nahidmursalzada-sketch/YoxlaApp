package stepDefinition;

import com.aventstack.extentreports.Status;
import config.DriverConfig;

import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.WritetousPage;

import static config.DriverConfig.driver;

public class WritetousStep {

    public WritetousPage writetousPage;

    private WritetousPage getWritetousPage(){
        if (writetousPage==null){
            writetousPage=new WritetousPage(DriverConfig.getDriver());
        }
        return writetousPage;
    }


    @Given("Allows the user to access the site")
    public void allows_the_user_to_access_the_site(){
        getWritetousPage().clickAllowButton();

    }

    @And("The user selects the release button")
    public void the_user_selects_the_release_button(){
        getWritetousPage().clickBuraxmaqButton();

    }

    @And("The user taps the Baku button")
    public void the_user_taps_the_baku_button(){
        getWritetousPage().clickBakiButton();

    }

    @And("Select the settings button")
    public void select_the_settings_button() throws InterruptedException{
        getWritetousPage().clickSettingsButton();

        Thread.sleep(500);
    }

    @And("Click the bize yazmaq button")
    public void click_the_bize_yazmaq_button(){
        new TouchAction<>(driver)
                .tap(PointOption.point(405,665))
                .perform();

    }

    @Then("Text is being entered")
    public void text_is_being_entered()throws  InterruptedException{
        getWritetousPage().enterText();

        Thread.sleep(5000);
    }






}
