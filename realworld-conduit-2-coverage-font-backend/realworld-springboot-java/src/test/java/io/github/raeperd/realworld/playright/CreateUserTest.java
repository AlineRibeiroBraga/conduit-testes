package io.github.raeperd.realworld.playright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class CreateUserTest {

    //@Test
    public void should_access_login_page_and_sign_up_with_valid_user(){
         try(Playwright playwright = Playwright.create()){
             Browser browser = playwright.chromium().launch(
                     new BrowserType.LaunchOptions()
                     .setHeadless(false)
                     .setSlowMo(800)
                     .setArgs(java.util.List.of("--start-maximized")));

             Page page = browser.newPage();
             page.navigate("localhost:4200");
             create(page);
             page.waitForTimeout(3000);
             browser.close();
         }
    }

    public static void create(Page page){
        page.getByText("Sign up").click();

        page.locator("#username").fill("Aline Ribeiro Braga");
        page.locator("#email").fill("aline@ifscar.com");
        page.locator("#password").fill("aline123");
        page.locator("#passwordConfirmation").fill("aline123");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign up")).click();
    }
}
