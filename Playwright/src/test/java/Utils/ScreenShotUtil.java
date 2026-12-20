package Utils;

import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShotUtil {
    public static  String takeSchreenshot(Page page,String testName){
        String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path ="test-output/screenshots/"+testName+"_"+timestamp+".png";
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
        return  path;
    }
}
