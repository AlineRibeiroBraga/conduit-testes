package io.github.raeperd.realworld.playright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class CreateArticle {

    @Test
    public void should__sign_up_and_create_new_article(){
        try(Playwright playwright = Playwright.create()){
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(800)
                            .setArgs(java.util.List.of("--start-maximized")));

            Page page = browser.newPage();
            page.navigate("localhost:4200");

            CreateUserTest.create(page);
            create(page);

            page.waitForTimeout(3000);
            browser.close();
        }
    }

    public static void create(Page page) {
        page.getByText(" New Article ").click();

        page.getByPlaceholder("Article Title").fill("Aline Ribeiro Braga");
        page.getByPlaceholder("What's this article about?").fill("aline@ifscar.com");
        page.getByPlaceholder("Write your article (in markdown)").fill("aline123");
        page.getByPlaceholder("Enter tags (separated by spaces)").fill("TAG");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Publish article ")).click();
    }
}
