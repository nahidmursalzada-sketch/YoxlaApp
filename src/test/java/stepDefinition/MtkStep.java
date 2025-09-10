package stepDefinition;

import com.aventstack.extentreports.Status;
import config.DriverConfig;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en_scouse.An;
import pages.BasePage;
import pages.MtkPage;

import static config.DriverConfig.driver;

public class MtkStep {

    public MtkPage mtkPage;

    private MtkPage getMtkPage(){
        if (mtkPage==null){
            mtkPage=new MtkPage(DriverConfig.getDriver());
        }
        return mtkPage;
    }

    @Given("Access is granted to enter the site")
    public void acces_is_granted_to_enter_the_site(){
        getMtkPage().clickAllowButton();
    }

    @And("The release button is clicked")
    public void the_relaease_button_is_clicked(){
        getMtkPage().clickBuraxmaqButton();
    }

    @And("Click the Baku button")
    public void click_the_baku_button(){
        getMtkPage().clickBakiButton();
    }

    @And("The MTK button is clicked")
    public void the_mtk_button_is_clicked(){
        getMtkPage().clickMtkButton();
    }

    @And("Residential complex is chosen")
    public void residential_complex_is_chosen(){
        getMtkPage().enterComplex();
    }

    @Then("The back button is clicked")
    public void the_back_button_is_clicked()throws InterruptedException{
        new TouchAction<>(driver)
                .tap(PointOption.point(109,213))
                .perform();
        Thread.sleep(500);
    }






}
