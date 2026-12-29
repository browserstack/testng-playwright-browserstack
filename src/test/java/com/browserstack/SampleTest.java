package com.browserstack;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest extends BrowserStackPlaywrightTest {

    @Test
    public void addProductToCart() {
        page.navigate("https://bstackdemo.com/");
        String productName = page.locator("//*[@id='1']/p").textContent();
        page.locator("//*[@id='1']/div[4]").click();
        page.locator(".float-cart__content").waitFor();
        String productInCart = page.locator("//*[@id='__next']/div/div/div[2]/div[2]/div[2]/div/div[3]/p[1]")
                .textContent();
        Assert.assertEquals(productInCart, productName);
    }
}
