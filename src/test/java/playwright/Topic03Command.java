package playwright;


import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Cookie;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class Topic03Command {
    Playwright playwright;
    BrowserType browserType;
    Browser browser;
    BrowserContext browserContext;
    Page page;

    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browserType = playwright.chromium();
        browserType = playwright.firefox();
        browserType = playwright.webkit();
        playwright.close();
        //web API testing
        APIRequest apiRequest = playwright.request();
        Selectors selectors = playwright.selectors();
        //Browser Type
        browserType.launch(new BrowserType.LaunchOptions().setHeadless(true));
        browserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
        browserType.launch(new BrowserType.LaunchOptions().setSlowMo(50)); //don vi ms
        browserType.launch(new BrowserType.LaunchOptions().setChannel("chrome")); //don vi ms
        browserType.launch(new BrowserType.LaunchOptions().setDownloadsPath(Path.of("D:\\Download"))); //set duong dan de download
        browserType.executablePath(); //lay ra duong dan cai dat cua trinh duyet
        browserType.connect(""); //cloud testing
        browserType.connectOverCDP(""); //chrome dev tool
        browserType.name(); //tra ve ten cua engine
        //Browser
        browser.isConnected(); //kiem tra browser co dang hoat dong hay kh
        browser.contexts(); //tra ve danh sach browser tab dang mo
        browser.browserType(); //tra ve type cua browser
        if(browser.browserType().name().equals("firefox")){
            //action
        }
        browser.close(); //dong browser
        browser.version(); //tra ve version cua browser
        browser.newPage(); //tra ve page de thao tac voi element
        browser.newContext(); //tra ve 1 context thao tac voi window/tab
        //Browser Context
        browserContext = browser.newContext();
        //Get ra cookie
        List<Cookie> cookieList = browserContext.cookies();
        //Gán cookie
        browserContext.addCookies(cookieList);
        browserContext.clearCookies();
        //Giả lập Internet offline
        browserContext.setOffline(true);

        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false).setSlowMo(50));
        page = browser.newPage();
        page.navigate("https://www.facebook.com/");
    }


    @Test
    public void TC_01_() {

    }

    @Test
    public void TC_02_() {

    }

    @Test
    public void TC_03_() {

    }

    @AfterClass
    public void afterClass(){
        browser.close();
        playwright.close();
    }

}