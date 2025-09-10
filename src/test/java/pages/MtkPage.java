package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.sql.Driver;

public class MtkPage extends BasePage {
    public MtkPage(WebDriver driver) {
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


    @FindBy(xpath ="//android.widget.FrameLayout[@content-desc=\"MTK\"]")
    private WebElement mtkButton;

    public void clickMtkButton(){
        waitVisibility(mtkButton);
        waitAndClick(mtkButton);
    }

    @FindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.view.ViewGroup/android.widget.FrameLayout/android.widget.LinearLayout/androidx.viewpager.widget.ViewPager/androidx.recyclerview.widget.RecyclerView/android.widget.FrameLayout/android.view.ViewGroup/android.widget.LinearLayout[2]/androidx.viewpager.widget.ViewPager/androidx.recyclerview.widget.RecyclerView/android.widget.FrameLayout/android.view.ViewGroup/androidx.recyclerview.widget.RecyclerView/android.widget.LinearLayout[6]/android.widget.LinearLayout")
    private WebElement complex;

    public void enterComplex(){
        waitVisibility(complex);
        waitAndClick(complex);
    }





















}
