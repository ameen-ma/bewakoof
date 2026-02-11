package tests;

import org.testng.annotations.Test;
import testObjects.BaseTest;

public class MenPage extends BaseTest {

    @Test
    public void redirectMen(){


        homePage.goTo();
        homePage.menPage();


}
}