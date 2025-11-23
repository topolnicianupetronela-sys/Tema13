// Creăm clasă de test
package com.qaschool.validators;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PostValidatorTest {

    private PostValidator validator;

    //Metoda @BeforeClass
    @BeforeClass
    public void setup() {
        System.out.println("Se inițializează PostValidator...");
        validator = new PostValidator();
    }
    // DataProvider cu cel puțin 5 cazuri de testat (EMPTY, TOO_LONG, FORBIDDEN, VALID)
    @DataProvider(name = "postDataProvider")
    public Object[][] postDataProvider() {
        return new Object[][]{
               {"Acesta este un post valid", "POST_VALID"}, // Post valid
               {null, "ERROR_EMPTY"}, // Null post
               {"", "ERROR_EMPTY"}, // Empty post
               {"Acest post vorbește despre politică.", "ERROR_FORBIDDEN"}, // Conține "politică"
               {"Un post foarte lung...Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean massa. Cum sociis natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Donec quam felis, ultricies nec, pellentesque eu, pretium.", "ERROR_TOO_LONG"} // Un post foarte lung - peste 250 caractere
        };
    }
    // Test parametrizat ce compară rezultatul cu expectedStatus
    @Test(dataProvider = "postDataProvider")
    public void testPostValidationScenarios(String postBody, String expectedStatus) {
        String result = validator.getPostStatus(postBody);
        Assert.assertEquals(result, expectedStatus,"Result și Expected Status nu corespund: " + postBody);
    }
}
