package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Screenshot {

    public static void captureScreenshot(WebDriver driver,
                                         String testName) {

        File srcFile =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        String timestamp =
                new SimpleDateFormat("yyyyMMdd_HHmmss")
                        .format(new Date());

        String path = System.getProperty("user.dir")
                + "/Screenshots/"
                + testName + "_"
                + timestamp + ".png";

        File destFile = new File(path);

        try {

            FileUtils.copyFile(srcFile, destFile);

            System.out.println("Screenshot Saved : " + path);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}