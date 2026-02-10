package utils;

import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;
import java.io.File;

public class ScreenshotUtil {

    public static void capture(WebDriver driver, String name) {
        try {
            System.out.println("Attempting to take screenshot...");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\Users\\ADMIN\\eclipse-workspace\\cucumber2\\target\\screenshots\\" + name + ".png");
            dest.getParentFile().mkdirs(); // create folder if not exist
            FileUtils.copyFile(src, dest);
            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Screenshot failed!");
            e.printStackTrace();
        }
    }
}
