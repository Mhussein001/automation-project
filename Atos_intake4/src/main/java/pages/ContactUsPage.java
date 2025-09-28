package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.DriverMange.DriverManager;
import utiles.commonHelper.ElementHelper;

public class ContactUsPage {
    WebDriver driver;

    By contactUsLink = By.linkText("Contact Us");
    By nameInput = By.name("name");
    By emailInput = By.name("email");
    By subjectInput = By.name("subject");
    By messageInput = By.name("message");
    By submitButton = By.xpath("//input[@type='submit']");
    By successMessage = By.xpath("//div[contains(@class,'status alert-success')]");

    public ContactUsPage() {
        this.driver = DriverManager.getDriver();
    }

    public void openContactUsPage() {
        ElementHelper.click(driver, contactUsLink);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        ElementHelper.sendText(driver, nameInput, name);
        ElementHelper.sendText(driver, emailInput, email);
        ElementHelper.sendText(driver, subjectInput, subject);
        ElementHelper.sendText(driver, messageInput, message);
    }

    public void submitForm() {
        ElementHelper.click(driver, submitButton);
    }

    public boolean isSuccessMessageDisplayed() {
        return ElementHelper.isElementDisplayed(driver, successMessage);
    }
}

