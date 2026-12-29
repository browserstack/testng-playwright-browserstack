package com.browserstack;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.json.JSONObject;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

/**
 * Base class for the samples. The BrowserStack Java SDK (attached as a -javaagent in pom.xml)
 * reads browserstack.yml and applies the platforms, build name and Local settings to this
 * connection, so the tests stay plain Playwright code.
 */
public class BrowserStackPlaywrightTest {
    private static final String CDP_ENDPOINT = "wss://cdp.browserstack.com/playwright?caps=";

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws UnsupportedEncodingException {
        Map<String, Object> config = loadBrowserStackYaml();
        HashMap<String, String> caps = new HashMap<>();
        caps.put("browserstack.user", envOrYaml("BROWSERSTACK_USERNAME", config, "userName"));
        caps.put("browserstack.key", envOrYaml("BROWSERSTACK_ACCESS_KEY", config, "accessKey"));
        caps.put("browserstack.source", "testng-playwright-browserstack:sample-sdk:v1.0");
        caps.put("browser", "chrome");

        playwright = Playwright.create();
        BrowserType browserType = playwright.chromium();
        String encoded = URLEncoder.encode(new JSONObject(caps).toString(), "utf-8");
        browser = browserType.connect(CDP_ENDPOINT + encoded);
        page = browser.newPage();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    private Map<String, Object> loadBrowserStackYaml() {
        File file = new File(System.getProperty("user.dir") + "/browserstack.yml");
        try (InputStream in = Files.newInputStream(file.toPath())) {
            Map<String, Object> config = new Yaml().load(in);
            return config == null ? new HashMap<>() : config;
        } catch (Exception e) {
            throw new RuntimeException("Could not read browserstack.yml: " + e.getMessage(), e);
        }
    }

    private String envOrYaml(String envKey, Map<String, Object> yaml, String yamlKey) {
        String fromEnv = System.getenv(envKey);
        if (fromEnv != null && !fromEnv.isEmpty()) return fromEnv;
        Object fromYaml = yaml.get(yamlKey);
        return fromYaml == null ? null : fromYaml.toString();
    }
}
