package stepDefinition;

import config.DriverConfig;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.UsageRulesPage;

public class UsageRulesStep {

    public UsageRulesPage usageRulesPage;

    private UsageRulesPage getUsageRulesPage(){
        if (usageRulesPage==null){
            usageRulesPage=new UsageRulesPage(DriverConfig.getDriver());
        }
        return usageRulesPage;
    }

    @Given("Lets the user access the site")
    public void lets_the_user_access_the_site(){
        getUsageRulesPage().clickAllowButton();
    }

    @And("The user triggers the release button")
    public void the_user_triggers_the_release_button(){
        getUsageRulesPage().clickBuraxmaqButton();
    }

    @And("The user engages the Baku button")
    public void the_user_engages_the_Baku_button(){
        getUsageRulesPage().clickBakiButton();
    }

    @And("Press the settings button")
    public void press_the_settings_button(){
        getUsageRulesPage().clickSettingsButton();
    }

    @Then("The user rules button is clicked")
    public void pthe_user_rules_button_is_clicked() throws InterruptedException{
        getUsageRulesPage().clickUsageRulesButton();
        Thread.sleep(500);
    }

















































}
