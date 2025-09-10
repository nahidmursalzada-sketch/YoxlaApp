package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LanguagePage extends BasePage {

    public LanguagePage (WebDriver driver){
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

    @FindBy(id = "az.yoxla:id/langBtn")
    private WebElement languageButton;

    public void clickLanguageButton(){
        waitVisibility(languageButton);
        waitAndClick(languageButton);
    }

    @FindBy(xpath = "/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/androidx.appcompat.widget.LinearLayoutCompat/android.widget.FrameLayout/android.widget.ListView/android.widget.TextView[1]")
    private WebElement languageInput;

    public void chooseLanguage(){
        waitVisibility(languageInput);
        waitAndClick(languageInput);
    }





















}
