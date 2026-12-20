package pages;

import com.microsoft.playwright.Page;

public class Loginpage {

    private  Page page;

    private  final String UserNameTextbox="//input[@name='username']";
    private  final String PasswordTextbox="input[name='password']";
    private  final String LoginButton="button[type='submit']";

    public Loginpage(Page page){
        this.page= page;
    }

//    public  void addUsername( String username){
//        page.fill(UserNameTextbox,username);
//    }
//    public  void addPassword( String password){
//        page.fill(PasswordTextbox,password);
//    }
//    public  void loginButton(){
//        page.click(LoginButton);
//    }

    public  void loginButton(String username,String password){
        page.fill(UserNameTextbox,username);
        page.fill(PasswordTextbox,password);
        page.click(LoginButton);

    }
}
