package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Main {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // Развернуть окно
        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://ya.ru");

            System.out.println("Заголовок страницы: " + driver.getTitle());
            System.out.println("Текущий URL: " + driver.getCurrentUrl());
            System.out.println("Страница успешно загружена!");

            System.out.println("Браузер закроется через 10 секунд...");
            Thread.sleep(10000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("Браузер закрыт");
        }
    }
}