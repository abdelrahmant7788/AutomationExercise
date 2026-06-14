package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class AdBlockHelper {

    /**
     * Removes all Google Ads iframes, overlays, and vignette popups from the page.
     * Should be called before interacting with page elements.
     */
    public static void removeAds(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                "// Remove all Google Ad iframes\n" +
                "document.querySelectorAll('iframe[id^=\"aswift_\"]').forEach(el => el.remove());\n" +
                "document.querySelectorAll('iframe[id^=\"google_ads\"]').forEach(el => el.remove());\n" +
                "document.querySelectorAll('iframe[src*=\"googleads\"]').forEach(el => el.remove());\n" +
                "document.querySelectorAll('iframe[src*=\"doubleclick\"]').forEach(el => el.remove());\n" +
                "\n" +
                "// Remove Google Vignette (interstitial ads)\n" +
                "var vignette = document.getElementById('google_vignette');\n" +
                "if (vignette) vignette.remove();\n" +
                "\n" +
                "// Remove AdSense containers\n" +
                "document.querySelectorAll('ins.adsbygoogle').forEach(el => el.remove());\n" +
                "document.querySelectorAll('div[id^=\"google_ads\"]').forEach(el => el.remove());\n" +
                "document.querySelectorAll('.google-auto-placed').forEach(el => el.remove());\n" +
                "\n" +
                "// Remove any fixed/absolute overlays that might block clicks\n" +
                "document.querySelectorAll('div[style*=\"position: fixed\"]').forEach(function(el) {\n" +
                "    if (el.querySelector('iframe') || el.id.includes('google') || el.id.includes('ad')) {\n" +
                "        el.remove();\n" +
                "    }\n" +
                "});\n" +
                "\n" +
                "// Remove modal backdrops that might be left over from ads\n" +
                "document.querySelectorAll('.modal-backdrop').forEach(el => el.remove());\n"
            );
        } catch (Exception e) {
            // Silently ignore - page might not have ads or JS might fail
        }
    }

    /**
     * Scrolls to an element and removes ads before interaction.
     */
    public static void scrollAndRemoveAds(WebDriver driver, org.openqa.selenium.WebElement element) {
        removeAds(driver);
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);
            // Brief pause to let scroll finish
            Thread.sleep(300);
            removeAds(driver); // Remove any ads that appeared after scroll
        } catch (Exception e) {
            // Ignore
        }
    }
}
