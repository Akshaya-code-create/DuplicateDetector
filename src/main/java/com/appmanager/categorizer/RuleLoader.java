package com.appmanager.categorizer;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class RuleLoader {

    /**
     * Loads rules from a JSON file located in the resources folder.
     *
     * @return Map of category → list of keywords
     */
    public Map<String, List<String>> loadRules() {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("rules.json")) {
            if (is == null) {
                System.err.println("rules.json not found in resources folder.");
                return null;
            }
            return mapper.readValue(is, Map.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
