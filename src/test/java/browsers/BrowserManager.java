package browsers;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserManager {
    private static BrowserManager instance;
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    private static final String APP_URL = "https://www.saucedemo.com/";

    private BrowserManager() {
    }

    public static synchronized BrowserManager getInstance() {
        if (instance == null) {
            instance = new BrowserManager();
        }
        return instance;
    }

    public void initBrowser() {
        if (playwright == null) {
            playwright = Playwright.create();
        }
        if (browser == null) {
            // Default headless=true. Set to "false" for headed mode
            boolean isHeadless = !Boolean.parseBoolean(System.getProperty("headed", "true"));
            double slowMo = Double.parseDouble(System.getProperty("slowMo", "500"));
            browser = playwright.chromium().launch(new com.microsoft.playwright.BrowserType.LaunchOptions()
                    .setHeadless(isHeadless)
                    .setSlowMo(slowMo));
        }
        if (context == null) {
            context = browser.newContext();
        }
        if (page == null) {
            page = context.newPage();
        }
    }

    public void navigateTo(String url) {
        if (page != null) {
            page.navigate(url);
        }
    }

    public void navigateToApp() {
        navigateTo(APP_URL);
    }

    public Page getPage() {
        return page;
    }

    public void closeBrowser() {
        if (page != null) {
            page.close();
            page = null;
        }
        if (context != null) {
            context.close();
            context = null;
        }
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }

    public void resetPage() {
        closeBrowser();
        initBrowser();
        navigateToApp();
    }
}
