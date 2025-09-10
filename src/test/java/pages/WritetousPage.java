package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WritetousPage extends BasePage {
    public WritetousPage(WebDriver driver){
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

    @FindBy(id = "az.yoxla:id/settingsTab")
    private WebElement settingsButton;

    public void clickSettingsButton(){
        waitVisibility(settingsButton);
        waitAndClick(settingsButton);
    }

    @FindBy(id = "com.google.android.gm:id/subject")
    private WebElement text;

    public void enterText(){
        waitVisibility(text);
        waitAndClick(text);
        text.sendKeys("Hello, it's a great program.");
    }
























}
