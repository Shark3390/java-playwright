import com.microsoft.playwright.*;
import org.testng.annotations.Test;

public class PracticeDemoQa {

    Playwright playwright;
    Browser browser;
    Page page;

    public void setup() {

        //launching browser================================================================
        playwright = Playwright.create();
        browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(500));

        page = browser.newPage();//new tab
    }

    public void openUrl(String url){
        page.navigate(url);

    }

    public void clickLink(){
        //click on elements field
        page.getByText("elements").click();
        //click on tect box field
        page.locator("//li[@class='btn btn-light active']").click();

    }






    @Test
    public void testDemoQa(){
        setup();
        openUrl("https://demoqa.com/");
        clickLink();
    }
}
