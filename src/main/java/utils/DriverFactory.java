package utils;

import com.microsoft.playwright.*;

public class DriverFactory {
    private static final ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThread = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThread = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThread = new ThreadLocal<>();

    public static void initDriver(String browserName) {
        Playwright playwright = Playwright.create();
        playwrightThread.set(playwright);

        String headlessProp = ConfigReader.getProperty("headless");
        boolean isHeadless = headlessProp != null && Boolean.parseBoolean(headlessProp.trim());

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(isHeadless);

        Browser browser;
        if ("firefox".equalsIgnoreCase(browserName)) {
            browser = playwright.firefox().launch(options);
        } else if ("webkit".equalsIgnoreCase(browserName) || "safari".equalsIgnoreCase(browserName)) {
            browser = playwright.webkit().launch(options);
        } else {
            browser = playwright.chromium().launch(options);
        }
        browserThread.set(browser);

        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1440, 900));
        contextThread.set(context);

        Page page = context.newPage();
        page.setDefaultTimeout(15000);
        pageThread.set(page);
    }

    public static Page getPage() {
        return pageThread.get();
    }

    public static BrowserContext getContext() {
        return contextThread.get();
    }

    public static void quitDriver() {
        try {
            if (pageThread.get() != null) {
                pageThread.get().close();
            }
        } catch (Exception ignored) {
        } finally {
            pageThread.remove();
        }

        try {
            if (contextThread.get() != null) {
                contextThread.get().close();
            }
        } catch (Exception ignored) {
        } finally {
            contextThread.remove();
        }

        try {
            if (browserThread.get() != null) {
                browserThread.get().close();
            }
        } catch (Exception ignored) {
        } finally {
            browserThread.remove();
        }

        try {
            if (playwrightThread.get() != null) {
                playwrightThread.get().close();
            }
        } catch (Exception ignored) {
        } finally {
            playwrightThread.remove();
        }
    }
}