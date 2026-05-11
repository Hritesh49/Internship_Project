package org.example.pages;

import org.example.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class BookShelvesPage extends BasePage {

    public BookShelvesPage(WebDriver driver){

        super(driver);
    }

    @FindBy(id = "productsContainer")
    private WebElement filtersButton;

    @FindBy(xpath = "//div[text()='Filter and Sort']")
    private WebElement filterContainer;

    @FindBy(css = "[aria-label='Storage Type']")
    private WebElement storageType;

    @FindBy(xpath = "//div[@role='checkbox' and contains(.,'Open Storage')]")
    private WebElement openStorage;

    @FindBy(css = "[aria-label='Storage Availability']")
    private WebElement availability;

    @FindBy(xpath = "//div[@role='checkbox' and contains(.,'With Storage')]")
    private WebElement withStorage;

    @FindBy(css = "[aria-label='Price']")
    private WebElement priceFilter;

    @FindBy(css = "[aria-label='Maximum value ₹99,999']")
    private WebElement maxPrice;

    @FindBy(xpath = "//*[@data-testid='plp-filter-apply-button']")
    private WebElement applyButton;

    @FindBy(xpath = "//div[@role='link']")
    private List<WebElement> products;

    public void searchBookshelves(){

        HomePage home =
                new HomePage(driver);

        home.goToBookshelvesPage();

        log.info("Navigated to Bookshelves Page");
    }

    public String openFilters(){

        utils.click(filtersButton);

        log.info("Filter button clicked");

        return utils.getText(filterContainer);
    }

    public void applyFilter(String price){

        log.info("Applying filters");

        utils.actionClick(storageType);

        utils.actionClick(openStorage);

        utils.actionClick(availability);

        utils.actionClick(withStorage);

        utils.actionClick(priceFilter);

        utils.type(maxPrice, price, Keys.TAB);

        utils.actionClick(applyButton);

        utils.waitForVisibilityOfAll(products);

        log.info("Filters applied");
    }

    public List<WebElement> getProducts(){

        return products;
    }

    public String getProductName(WebElement product){

        return product
                .findElement(
                        By.xpath(".//h3[@class='XxwSy']")
                )
                .getText()
                .trim();
    }

    public int getProductPrice(WebElement product){

        WebElement priceEl =
                product.findElement(
                        By.xpath(".//div[@class='UYQNp']")
                );

        return Integer.parseInt(
                priceEl.getText()
                        .replaceAll("[^0-9]", "")
        );
    }

    public void topThreeProducts(){

        log.info("Top 3 Products");

        int count = 0;

        for(WebElement product : products){

            String name =
                    getProductName(product);

            int price =
                    getProductPrice(product);

            if(price <= 15000){

                System.out.println(
                        (count + 1)
                                + ". "
                                + name
                                + " - Rs. "
                                + price
                );

                count++;
            }

            if(count == 3)
                break;
        }

        utils.scrollIntoView(products.getFirst());

        utils.screenShot("Top_Three_Products");
    }
}