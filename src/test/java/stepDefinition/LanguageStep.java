package stepDefinition;

import com.aventstack.extentreports.Status;
import config.DriverConfig;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebElement;
import pages.LanguagePage;

public class LanguageStep {

    public LanguagePage languagePage;

    private LanguagePage getLanguagePage(){
        if (languagePage==null){
            languagePage=new LanguagePage(DriverConfig.getDriver());
        }
        return languagePage;
    }

    @Given("Grants user permission to access the site")
    public void grants_user_permission_to_access_the_site(){
        getLanguagePage().clickAllowButton();
    }

    @And("The user clicks the release button")
    public void the_user_clicks_the_release_button(){
        getLanguagePage().clickBuraxmaqButton();
    }

    @And("The user presses the Baku button")
    public void the_user_presses_the_baku_button(){
        getLanguagePage().clickBakiButton();
    }

    @And("Click the settings button")
    public void click_the_settings_button(){
        getLanguagePage().clickSettingsButton();
    }

    @And("Click the language button")
    public void click_the_language_button(){
        getLanguagePage().clickLanguageButton();
    }

    @Then("The language is chosen according to the request")
    public void the_language_is_chosen_according_to_the_request() throws  InterruptedException{
        getLanguagePage().chooseLanguage();
        Thread.sleep(5000);
    }



























}
