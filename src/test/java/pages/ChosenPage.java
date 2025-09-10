package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ChosenPage extends BasePage {
    public ChosenPage(WebDriver driver){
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

    @FindBy(id="az.yoxla:id/favoriteTab")
    private WebElement chosenButton;

    public void clickChosenButton(){
        waitVisibility(chosenButton);
        waitAndClick(chosenButton);
    }

    @FindBy(id = "az.yoxla:id/btnLogin")
    private WebElement loginButton;

    public void clickLoginButton(){
        waitVisibility(loginButton);
        waitAndClick(loginButton);
    }

    @FindBy(id = "com.google.android.gms:id/cancel")
    private WebElement cancelButton;

    public void clickCancelButton(){
        waitVisibility(cancelButton);
        waitAndClick(cancelButton);
    }















































































}
