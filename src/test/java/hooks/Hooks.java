package hooks;

import browsers.BrowserManager;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {
    private BrowserManager browserManager;

    public Hooks() {
        browserManager = BrowserManager.getInstance();
    }

    @Before
    public void setUp() {
        browserManager.initBrowser();
        browserManager.navigateToApp();
    }

    @After
    public void tearDown() {
        browserManager.closeBrowser();
    }
}
