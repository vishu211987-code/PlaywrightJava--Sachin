package pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private final Page page;
    private final  String timeLink="//span[@class ='oxd-text oxd-text--span oxd-main-menu-item--name']";

    public HomePage(Page page){
        this.page=page;
    }
    public void clickTimeLink(){
        page.click(timeLink);
    }
}
