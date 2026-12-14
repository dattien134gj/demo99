package com.example.demo9;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CanifaWebTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        // Tự động tải và cấu hình ChromeDriver
        WebDriverManager.chromedriver().setup();
        
        // Cấu hình Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Mở trang web Canifa
        driver.get("https://canifa.com");
    }

    @Test
    @DisplayName("Tìm kiếm 1 sản phẩm trên tìm kiếm - 1 điểm")
    void testTimKiemSanPham() throws InterruptedException {
        try {
            // Chờ trang load xong
            Thread.sleep(2000);
            
            // Tìm ô tìm kiếm - thử nhiều selector
            WebElement searchBox = null;
            try {
                searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[type='search'], input[placeholder*='Tìm'], input[name='q']")
                ));
            } catch (Exception e) {
                // Thử selector khác
                searchBox = driver.findElement(By.cssSelector("input[type='text']"));
            }
            
            assertNotNull(searchBox, "Không tìm thấy ô tìm kiếm");
            
            // Nhập từ khóa tìm kiếm
            String tuKhoaTimKiem = "áo thun";
            searchBox.clear();
            searchBox.sendKeys(tuKhoaTimKiem);
            Thread.sleep(1000);
            
            // Nhấn Enter hoặc click nút search
            searchBox.submit();
            
            // Chờ kết quả tìm kiếm xuất hiện
            Thread.sleep(3000);
            
            // Kiểm tra có kết quả tìm kiếm
            String currentUrl = driver.getCurrentUrl();
            assertTrue(
                currentUrl.contains("search") || currentUrl.contains("tim-kiem") || 
                currentUrl.contains(tuKhoaTimKiem.replace(" ", "-")) ||
                currentUrl.contains(tuKhoaTimKiem.replace(" ", "+")),
                "URL không chứa từ khóa tìm kiếm. URL hiện tại: " + currentUrl
            );
            
            // Kiểm tra có sản phẩm trong kết quả
            List<WebElement> products = driver.findElements(By.cssSelector(
                ".product-item, .product, [class*='product'], .item, [data-product]"
            ));
            
            assertTrue(products.size() > 0, 
                "Tìm kiếm thành công nhưng không có sản phẩm nào. Tìm thấy: " + products.size() + " sản phẩm");
            
            System.out.println("✅ Test tìm kiếm PASS: Tìm thấy " + products.size() + " sản phẩm với từ khóa '" + tuKhoaTimKiem + "'");
            
        } catch (Exception e) {
            fail("Lỗi khi tìm kiếm sản phẩm: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Thêm 1 sản phẩm vào giỏ hàng - 1 điểm")
    void testThemSanPhamVaoGioHang() throws InterruptedException {
        try {
            // Chờ trang load
            Thread.sleep(2000);
            
            // Tìm kiếm sản phẩm trước
            WebElement searchBox = null;
            try {
                searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[type='search'], input[placeholder*='Tìm'], input[name='q']")
                ));
            } catch (Exception e) {
                searchBox = driver.findElement(By.cssSelector("input[type='text']"));
            }
            
            searchBox.clear();
            searchBox.sendKeys("áo");
            searchBox.submit();
            Thread.sleep(3000);
            
            // Click vào sản phẩm đầu tiên
            List<WebElement> products = driver.findElements(By.cssSelector(
                ".product-item a, .product a, [class*='product'] a, .item a"
            ));
            
            assertTrue(products.size() > 0, "Không tìm thấy sản phẩm nào");
            
            // Click vào sản phẩm đầu tiên
            products.get(0).click();
            Thread.sleep(3000);
            
            // Tìm nút "Thêm vào giỏ hàng"
            WebElement addToCartButton = null;
            try {
                addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(
                        "button[class*='add-to-cart'], " +
                        "button[class*='addtocart'], " +
                        "button:contains('Thêm vào giỏ'), " +
                        ".add-to-cart, " +
                        "[data-action='add-to-cart']"
                    )
                ));
            } catch (Exception e) {
                // Thử tìm bằng text
                List<WebElement> buttons = driver.findElements(By.tagName("button"));
                for (WebElement btn : buttons) {
                    if (btn.getText().toLowerCase().contains("thêm") || 
                        btn.getText().toLowerCase().contains("add")) {
                        addToCartButton = btn;
                        break;
                    }
                }
            }
            
            assertNotNull(addToCartButton, "Không tìm thấy nút 'Thêm vào giỏ hàng'");
            
            // Click nút thêm vào giỏ
            addToCartButton.click();
            Thread.sleep(3000);
            
            // Kiểm tra giỏ hàng có sản phẩm
            // Tìm icon giỏ hàng hoặc số lượng sản phẩm
            List<WebElement> cartIndicators = driver.findElements(By.cssSelector(
                ".cart-count, .cart-quantity, [class*='cart'] .count, " +
                "[class*='basket'] .count, .minicart-quantity"
            ));
            
            boolean hasCartItem = false;
            for (WebElement indicator : cartIndicators) {
                String text = indicator.getText().trim();
                if (!text.isEmpty() && !text.equals("0")) {
                    hasCartItem = true;
                    System.out.println("✅ Test thêm giỏ hàng PASS: Giỏ hàng có " + text + " sản phẩm");
                    break;
                }
            }
            
            // Nếu không tìm thấy indicator, kiểm tra popup thành công
            if (!hasCartItem) {
                List<WebElement> successMessages = driver.findElements(By.cssSelector(
                    ".success, .message-success, [class*='success'], .added-to-cart"
                ));
                hasCartItem = successMessages.size() > 0;
                if (hasCartItem) {
                    System.out.println("✅ Test thêm giỏ hàng PASS: Hiển thị thông báo thành công");
                }
            }
            
            assertTrue(hasCartItem, "Không xác nhận được sản phẩm đã thêm vào giỏ hàng");
            
        } catch (Exception e) {
            fail("Lỗi khi thêm sản phẩm vào giỏ hàng: " + e.getMessage());
        }
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
