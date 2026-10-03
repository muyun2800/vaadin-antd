package com.muyun.vaadin.antd.test.avatar;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Avatar1
 *
 * @author muyun
 **/
class Avatar2IT {

    static ChromeDriver driver;

    @BeforeAll
    static void setup() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8091/ui/demo/avatar2");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("antd-avatar")));
    }


    @Test
    void checkIcon() {
        WebElement avatar1Icon = driver.findElement(By.xpath("(//antd-avatar[1])//antd-icon"));
        assertNotNull(avatar1Icon);
    }


    @Test
    void checkImage() {
        WebElement avatarImage = driver.findElement(By.xpath("(//antd-avatar[4])//img"));
        assertNotNull(avatarImage);
    }

    @Test
    void checkColor() {
        WebElement avatar6Span = driver.findElement(By.xpath("(//antd-avatar[6])//span"));
        Color color = Color.fromString(avatar6Span.getCssValue("background-color"));
        assertEquals("#87d068", color.asHex());
    }


    @AfterAll
    static void tearDown() {
        driver.quit();
    }
}