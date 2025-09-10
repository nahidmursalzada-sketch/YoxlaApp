package stepDefinition;

import config.DriverConfig;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.ChosenPage;

import static config.DriverConfig.driver;

public class ChosenStep {

    public ChosenPage chosenPage;

    private ChosenPage getChosenPage(){
        if (chosenPage==null){
            chosenPage=new ChosenPage(DriverConfig.getDriver());
        }
        return chosenPage;
    }

    @Given("The user is allowed to log in to the site.")
    public void the_user_is_allowed_to_log_in_to_the_site(){
        getChosenPage().clickAllowButton();
    }

    @And("The user presses the release button.")
    public void The_user_presses_the_release_button(){
        getChosenPage().clickBuraxmaqButton();
    }

    @And("The user activates the Baku button.")
    public void the_user_activates_the_baku_button(){
        getChosenPage().clickBakiButton();
    }

    @And("The user clicked chosen button.")
    public void the_user_clicked_chosen_button(){
        getChosenPage().clickChosenButton();
    }

    @And("The user clciked log in button.")
    public void the_user_clciked_log_in_button(){
        getChosenPage().clickLoginButton();
    }

    @And("The user clicks the cancel button.")
    public void the_user_clicks_the_cancel_button()throws InterruptedException{
        getChosenPage().clickCancelButton();
        Thread.sleep(2000);
    }

    @And("The user enters the number.")
    public void the_user_enters_the_number(){
        new TouchAction<>(driver)
                .tap(PointOption.point(509,566))
                .perform();
        driver.getKeyboard().sendKeys("507729119");
    }

    @Then("The user clicks the SMS button.")
    public void the_user_clicks_the_SMS_button()throws InterruptedException{
        new TouchAction<>(driver)
                .tap(PointOption.point(540,768))
                .perform();
        Thread.sleep(5000);
    }
























































}
