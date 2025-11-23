//Clasă SUT ce va simula logica de validare a unei postări noi pe hapifyme (https://test.hapifyme.com/index.php)
package com.qaschool.validators;

public class PostValidator {

    public String getPostStatus(String postBody) {

        // 1. Verifică dacă postBody este null sau gol
        if (postBody == null || postBody.isEmpty()) {
            return "ERROR_EMPTY";
        }

        // 2. Verifică dacă postBody depășește 250 caractere
        if (postBody.length() > 250) {
            return "ERROR_TOO_LONG";
        }

        // 3. Verifică dacă postBody conține cuvântul "politică"
        if (postBody.contains("politică")) {
            return "ERROR_FORBIDDEN";
        }

        // 4. Returnează "POST_VALID" în toate celelalte cazuri
        return "POST_VALID";
    }
}