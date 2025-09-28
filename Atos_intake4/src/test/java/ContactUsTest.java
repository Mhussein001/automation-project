package test.java;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import utiles.DriverMange.DriverManager;
import utiles.datareaders.JSONReaderUtil;

import java.io.IOException;
import java.util.Iterator;

public class ContactUsTest {
    ContactUsPage contactUsPage;

    @BeforeClass
    public void setUp() {
        DriverManager.getDriver();
        contactUsPage = new ContactUsPage();
    }

    @DataProvider(name = "contactData")
    public Iterator<Object[]> contactData() throws IOException {
        return JSONReaderUtil.readJson("src/test/resources/ContactUsTestData.json");
    }

    @Test(dataProvider = "contactData")
    public void testContactUs(String name, String email, String subject, String message) {
        contactUsPage.openContactUsPage();
        contactUsPage.fillContactForm(name, email, subject, message);
        contactUsPage.submitForm();
        Assert.assertTrue(contactUsPage.isSuccessMessageDisplayed(), "Success confirmation message not displayed");
    }
}

