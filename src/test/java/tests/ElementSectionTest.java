package tests;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import pages.BaseClass;
import pages.ElementPage;

public class ElementSectionTest extends BaseClass {


    @BeforeMethod
    public void runBeforeEachMethod(){
        setUp();
        openUrl("https://demoqa.com/");

    }

    @AfterMethod//will close all tabs
    public void closeBrowser(){
        tearDown();
    }

    @Test
// (groups ="smoke", description = "This test click element links")
    public void fillingTextboxTest() throws InterruptedException {
        ElementPage elementPage = new ElementPage(page);
        elementPage.textBoxFunction();


    }



    @Test
// (groups ="regression", description = "This test clicks element links")
    public void  checkBoxTest() throws InterruptedException {


        ElementPage elementPage = new ElementPage(page);
        elementPage.checkBoxTest();
    }
    @Test
//            (groups ="regression1", description = "This test clicks element links")
    public void   radioButtonTest() throws InterruptedException {

        ElementPage elementPage = new ElementPage(page);
        elementPage.radioButtonTest();

    }
    @Test
    public void  buttonsTest() throws InterruptedException {
        ElementPage elementPage = new ElementPage(page);
        elementPage.buttonsTest();
    }
    @Test
    public void  clickOnRadioButton() throws InterruptedException {
        ElementPage elementPage = new ElementPage(page);
        elementPage.clickOnRadioButton();
    }
    @Test
    public void  webTableTest() throws InterruptedException {
        ElementPage elementPage = new ElementPage(page);
        elementPage.webTableTest();
    }
    @Test
    public void  validateValidAndBrokenLinks() throws InterruptedException {
        ElementPage elementPage = new ElementPage(page);
        elementPage.validateValidAndBrokenLinks();
    }

//    @Test
//    public void runner() throws InterruptedException {
//        setUp();
//        openUrl("https://demoqa.com/");
//        clickElementLinkTest();
//        checkBoxTest();
//        radioButtonTest();
//        buttonsTest();
//        clickOnRadioButton();
//        webTableTest();
//        validateValidAndBrokenLinks();
//
//    }


}












