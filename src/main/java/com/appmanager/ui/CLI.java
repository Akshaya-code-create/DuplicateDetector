package com.appmanager.ui;

import java.io.File;
import java.util.List;
import java.util.Map;

public class CLI {

    public void displayCategorizedApps(Map<String, List<File>> categorizedApps) {
        System.out.println("\n📂 Categorized Applications:");

        if (categorizedApps.isEmpty()) {
            System.out.println("No applications matched the categories.");
            return;
        }

        for (Map.Entry<String, List<File>> entry : categorizedApps.entrySet()) {
            System.out.println("- " + entry.getKey() + ":");
            for (File file : entry.getValue()) {
                System.out.println("  -> " + file.getName());
            }
        }
    }

    public void displayDuplicates(Map<String, List<File>> duplicates) {
        System.out.println("\n♻️ Duplicate Applications:");

        boolean found = false;
        for (Map.Entry<String, List<File>> entry : duplicates.entrySet()) {
            List<File> files = entry.getValue();
            if (files.size() > 1) {
                found = true;
                System.out.println("Hash: " + entry.getKey());
                for (File file : files) {
                    System.out.println("  -> " + file.getAbsolutePath());
                }
            }
        }

        if (!found) {
            System.out.println("No duplicates found.");
        }
    }
}
