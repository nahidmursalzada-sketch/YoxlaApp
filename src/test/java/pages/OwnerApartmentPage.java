package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OwnerApartmentPage extends  BasePage{

    public OwnerApartmentPage(WebDriver driver){
        super(driver);
    }

    @FindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
    private WebElement allowButton;

    public void clickAllowButton(){
        waitVisibility(allowButton);
        waitAndClick(allowButton);
    }

    @FindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.view.ViewGroup/android.widget.TextView")
    private WebElement buraxmaqButton;

    public void clickBuraxmaqButton(){
        waitVisibility(buraxmaqButton);
        waitAndClick(buraxmaqButton);
    }

    @FindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.widget.LinearLayout[1]/android.widget.LinearLayout")
    private WebElement bakiButton;

    public void clickBakiButton(){
        waitVisibility(bakiButton);
        waitAndClick(bakiButton);
    }

    @FindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.widget.LinearLayout/androidx.viewpager.widget.ViewPager/androidx.recyclerview.widget.RecyclerView/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.widget.FrameLayout/android.widget.ScrollView/android.widget.LinearLayout/android.widget.LinearLayout[2]/androidx.cardview.widget.CardView[2]/android.widget.LinearLayout")
    private WebElement mulkiyyetcidenMenzillerButton;

    public void clickMulkiyyetcidenMenzillerButton(){
        waitVisibility(mulkiyyetcidenMenzillerButton);
        waitAndClick(mulkiyyetcidenMenzillerButton);
    }













}
