package stepDefinition;

import com.aventstack.extentreports.Status;
import config.DriverConfig;

import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.WrongPage;

import static config.DriverConfig.driver;

public class WrongStep {

    public WrongPage wrongPage;

    private WrongPage getWrongPage(){
        if (wrongPage==null){
            wrongPage=new WrongPage(DriverConfig.getDriver());
        }
        return wrongPage;
    }

    @Given("Access to the site is permitted")
    public void acces_to_the_site_is_permitted(){
        getWrongPage().clickAllowButton();

    }

    @And("Click the buraxmaq button")
    public void click_the_buraxmaq_button(){
        getWrongPage().clickBuraxmaqButton();

    }

    @And("Click the Baki button")
    public void click_the_Baki_button(){
        getWrongPage().clickBakiButton();

    }


    @And("Click the wrong button")
    public void click_the_wrong_button(){
        getWrongPage().clickWrongButton();

    }

    @Then("Click the siyahi button")
    public void click_the_siyahi_button() throws InterruptedException{
    new TouchAction<>((AndroidDriver)driver)
            .tap(PointOption.point(419 ,359))
            .perform();
    Thread.sleep(500);
    }































}
