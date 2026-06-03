package a1.sessionQuestions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BOpenAndCloseAllPPrivateBrowsers {
    public static void main(String[] args) {

        /*
        In following code file
        we have opened different browsers and launched google.com and closed the browser.
         */


        // Open Chrome Browser,  launched google.com and closed the browser.
        ChromeDriver openChromeBrowser = new ChromeDriver(); // Google Chrome Browser is opened
        openChromeBrowser.get("https://www.google.com/"); // Navigate to google.com
        openChromeBrowser.close(); // Close the browser


       //  Open FireFox Browser,  launched google.com and closed the browser.
        FirefoxDriver openFireFoxBrowser = new FirefoxDriver();
        openFireFoxBrowser.get("https://www.google.com/");
        openFireFoxBrowser.close();


        // Open Edge Browser,  launched google.com and closed the browser.
        ChromeDriver openEdgeBrowser = new ChromeDriver();
        openEdgeBrowser.get("https://www.google.com/");
        openEdgeBrowser.close();


        // Open InternetExplorer Browser,  launched google.com and closed the browser.
        InternetExplorerDriver openInternetExplorerBrowserDriver = new InternetExplorerDriver();
        openInternetExplorerBrowserDriver.get("https://www.google.com/");
        openInternetExplorerBrowserDriver.close();
    }
}
