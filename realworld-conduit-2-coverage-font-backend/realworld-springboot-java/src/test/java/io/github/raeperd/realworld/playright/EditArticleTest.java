package io.github.raeperd.realworld.playright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class EditArticleTest {

    public void should_(){
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(800)
                            .setArgs(java.util.List.of("--start-maximized")));

            Page page = browser.newPage();
            page.navigate("localhost:4200");

            CreateUserTest.create(page);
            CreateArticle.create(page);

            page.getByText("Edit").click();


            page.waitForTimeout(3000);
            browser.close();
        }
    }
}
