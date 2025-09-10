package stepDefinition;

import config.DriverConfig;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.SubscriberPage;

public class SubscriberStep {


    public SubscriberPage subscriberPage;

    private SubscriberPage getSubscriberPage(){
        if (subscriberPage==null){
            subscriberPage=new SubscriberPage(DriverConfig.getDriver());
        }
        return subscriberPage;
    }

    @Given("Access to the site has been granted.")
    public void access_to_the_site_has_been_granted(){
        getSubscriberPage().clickAllowButton();
    }

    @And("The Buraxmaq button was clicked.")
    public void the_Buraxmaq_button_was_clicked(){
        getSubscriberPage().clickBuraxmaqButton();
    }

    @And("The Baku button was selected.")
    public void the_Baku_button_was_selected(){
        getSubscriberPage().clickBakiButton();
    }

    @Then("The Subscriber button.")
    public void the_Subscriber_button(){
        getSubscriberPage().clickSubscriberButton();
    }














































































}
