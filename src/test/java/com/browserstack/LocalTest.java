package com.browserstack;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LocalTest extends BrowserStackPlaywrightTest {

    @Test
    public void localTunnelIsUp() {
        // Only the title matters here, so don't wait for the page's fonts and scripts to load.
        page.navigate("http://bs-local.com:45454/",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.COMMIT));
        assertThat(page).hasTitle(Pattern.compile("BrowserStack Local"));
    }
}
