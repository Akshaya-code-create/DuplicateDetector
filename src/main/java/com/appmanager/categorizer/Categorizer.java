package com.appmanager.categorizer;

import java.io.File;
import java.util.*;

public class Categorizer {

    /**
     * Categorizes files based on keyword matching in filename or path.
     *
     * @param files List of application files
     * @param rules Map of category → list of keywords
     * @return Map of category → list of matching files
     */
    public Map<String, List<File>> categorize(List<File> files, Map<String, List<String>> rules) {
        Map<String, List<File>> categorizedApps = new HashMap<>();

        for (File file : files) {
            String fileName = file.getName().toLowerCase();
            String filePath = file.getAbsolutePath().toLowerCase();

            for (Map.Entry<String, List<String>> entry : rules.entrySet()) {
                String category = entry.getKey();
                List<String> keywords = entry.getValue();

                for (String keyword : keywords) {
                    if (fileName.contains(keyword.toLowerCase()) || filePath.contains(keyword.toLowerCase())) {
                        categorizedApps.computeIfAbsent(category, k -> new ArrayList<>()).add(file);
                        break; // Stop at first match to avoid duplication
                    }
                }
            }
        }

        return categorizedApps;
    }
}
