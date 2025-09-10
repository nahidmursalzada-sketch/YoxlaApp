package stepDefinition;

import com.aventstack.extentreports.Status;
import config.DriverConfig;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.OwnerApartmentPage;

import static config.DriverConfig.driver;

public class OwnerApartmentStep {

    public OwnerApartmentPage ownerApartmentPage;

    private OwnerApartmentPage getOwnerApartmentPage(){
        if (ownerApartmentPage==null){
            ownerApartmentPage=new OwnerApartmentPage(DriverConfig.getDriver());
        }
        return ownerApartmentPage;
    }

    @Given("Permission is granted to access the site.")
    public void permission_is_granted_to_access_the_site(){
        getOwnerApartmentPage().clickAllowButton();

    }

    @And("The buraxmaq button is clicked")
    public void the_buraxmaq_button_is_clicked(){
        getOwnerApartmentPage().clickBuraxmaqButton();

    }

    @And("The Baku button is clicked.")
    public void the_baku_button_is_clicked(){
        getOwnerApartmentPage().clickBakiButton();

    }

    @And("The Mulkiyetciden menziller button is clicked.")
    public void the_mulkiyetciden_menziller_button_is_clicked(){
        getOwnerApartmentPage().clickMulkiyyetcidenMenzillerButton();

    }

    @And("The filter button is clicked.")
    public void the_filter_button_is_clicked() throws InterruptedException{
      new TouchAction<>(driver)
              .tap(PointOption.point(977,339))
              .perform();

      Thread.sleep(500);
    }

    @And("Click the kiraye button")
    public void click_the_kiraye_button(){
        new TouchAction<>(driver)
                .tap(PointOption.point(519,338))
                .perform();

    }

    @And("Click the kohne tikili button")
    public void click_the_kohne_tikili_button(){
        new TouchAction<>(driver)
                .tap(PointOption.point(779,597))
                .perform();

    }

    @And("The minimum price is entered.")
    public void the_minimum_price_is_entered(){
        new TouchAction<>(driver)
                .tap(PointOption.point(296,1101))
                .perform();
        driver.getKeyboard().sendKeys("350");

    }

    @And("The maximum price is entered.")
    public void the_maximum_price_is_entered() {
        new TouchAction<>(driver).
                tap(PointOption.point(800,1137))
                .perform();
        driver.getKeyboard().sendKeys("600");


    }

    @And("The number of rooms is determined")
    public void the_number_of_rooms_is_determined() {
        new TouchAction<>(driver)
                .tap(PointOption.point(280,1578))
                .perform();

    }

    @And("The necessary conditions are entered.")
    public void the_necessary_conditions_are_entered() {
        new TouchAction<>(driver).tap(PointOption.point(909,1490)).perform();

    }


    @Then("Click the submit button")
    public void click_the_submit_button() throws InterruptedException{
        new TouchAction<>(driver)
                .tap(PointOption.point(467,2217))
                .perform();
        Thread.sleep(500);

    }
















}
