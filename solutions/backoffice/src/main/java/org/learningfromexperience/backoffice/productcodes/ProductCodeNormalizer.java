package org.learningfromexperience.backoffice.productcodes;

import org.springframework.stereotype.Component;

import java.util.Locale;

/** Product codes arrive typed by hand or scanned from labels: "sku-208", " SKU 208", "SKU\u2013208". */
@Component
public class ProductCodeNormalizer {

    public String normalize(String code) {
        if (code == null) {
            return "";
        }
        // Fix for the pick-request-rejected scenario: the hyphen belongs to the code ("SKU-208"); removing it made
        // every code fail the validator. Separators are now turned into the hyphen instead.
        return code.strip()
                .toUpperCase(Locale.ROOT)
                .replace('\u2013', '-')
                .replace(' ', '-');
    }
}
