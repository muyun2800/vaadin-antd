package com.muyun.vaadin.antd.test.avatar;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Avatar1
 *
 * @author muyun
 **/
class Avatar1IT {

    static ChromeDriver driver;

    @BeforeAll
    static void setup() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8091/ui/demo/avatar1");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("antd-avatar")));
    }


    @Test
    void checkSize() {
        WebElement avatar1 = driver.findElement(By.xpath("(//antd-avatar)[1]"));
        assertEquals(64, avatar1.getSize().width);
        assertEquals(64, avatar1.getSize().height);

        WebElement avatar2 = driver.findElement(By.xpath("(//antd-avatar)[2]"));
        assertEquals(40, avatar2.getSize().width);
        assertEquals(40, avatar2.getSize().height);

        WebElement avatar3 = driver.findElement(By.xpath("(//antd-avatar)[3]"));
        assertEquals(32, avatar3.getSize().width);
        assertEquals(32, avatar3.getSize().height);


    }


    @Test
    void checkRadius() {
        WebElement avatar1 = driver.findElement(By.xpath("(//antd-avatar)[1]/span"));
        // 圆形的边框半径为 50%
        assertEquals("50%", avatar1.getCssValue("border-bottom-left-radius"));

        WebElement avatar2 = driver.findElement(By.xpath("(//antd-avatar)[6]/span"));
        // 方形的边框半径为 6px
        assertEquals("6px", avatar2.getCssValue("border-radius"));

    }

    @AfterAll
    static void tearDown() {
        driver.quit();
    }
}