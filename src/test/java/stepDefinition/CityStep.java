package stepDefinition;

import config.DriverConfig;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.CityPage;

import static config.DriverConfig.driver;

public class CityStep {

    public CityPage cityPage;

    private CityPage getCityPage(){
        if (cityPage==null){
            cityPage=new CityPage(DriverConfig.getDriver());
        }
        return cityPage;
    }

    @Given("Permits the user to log into the site")
    public void permits_the_user_to_log_into_the_site(){
        getCityPage().clickAllowButton();
    }
    @And("The user engages the release button")
        public void the_user_engages_the_release_button(){
        getCityPage().clickBuraxmaqButton();
    }

    @And("The user triggers the Baku button")
    public void the_user_triggers_the_baku_button()throws InterruptedException{
        getCityPage().clickBakiButton();
        Thread.sleep(2000);
    }

    @And("Click the city choose button")
    public void click_the_city_choose_button(){
        new TouchAction<>(driver)
                .tap(PointOption.point(441,249))
                .perform();
    }

    @Then("Enter the city name")
    public void enter_the_city_name() throws InterruptedException{
        getCityPage().enterCity();
        Thread.sleep(5000);
    }





}
