package com.conversor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ConversorSeleniumTest {

    private WebDriver driver;
    private final String URL = "http://localhost:8080/ConversorTemperatura/index.html";

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testCelsiusParaFahrenheit() {
        driver.get(URL);

        Select select = new Select(driver.findElement(By.id("tipo")));
        select.selectByValue("C_TO_F");

        driver.findElement(By.id("temperatura")).sendKeys("100");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String resultado = driver.findElement(By.id("resultado")).getText();
        assertEquals("212", resultado);
    }

    @Test
    public void testFahrenheitParaCelsius() {
        driver.get(URL);

        Select select = new Select(driver.findElement(By.id("tipo")));
        select.selectByValue("F_TO_C");

        driver.findElement(By.id("temperatura")).sendKeys("212");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String resultado = driver.findElement(By.id("resultado")).getText();
        assertEquals("100", resultado);
    }
}