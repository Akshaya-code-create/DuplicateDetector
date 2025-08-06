//package com.appmanager;
//
//import com.appmanager.scanner.FileScanner;
//import com.appmanager.categorizer.Categorizer;
//import com.appmanager.duplicate.DuplicateDetector;
//import com.appmanager.ui.CLI;
//import com.appmanager.util.LoggerService;
//
//import java.io.File;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Map;
//
//public class Main {
//    public static void main(String[] args) {
//        // Initialize core services
//        LoggerService logger = new LoggerService();
//        FileScanner scanner = new FileScanner();
//        Categorizer categorizer = new Categorizer();
//        DuplicateDetector duplicateDetector = new DuplicateDetector();
//        CLI cli = new CLI();
//
//        // Step 1: Define scan location and extensions
//        String scanDirectory = "C:\\Users\\AKSHAYA\\Downloads";
//        List<String> extensions = Arrays.asList("exe", "jar");
//
//        logger.log("Scanning directory: " + scanDirectory);
//        List<File> appFiles = scanner.scanDirectory(scanDirectory, extensions);
//        logger.log("Total files found: " + appFiles.size());
//
//        // Step 2: Categorize applications
//        Map<String, List<File>> categorizedApps = categorizer.categorize(appFiles);
//        cli.displayCategorizedApps(categorizedApps);
//
//        // Step 3: Detect duplicates
//        Map<String, List<File>> duplicates = duplicateDetector.findDuplicates(appFiles);
//        cli.displayDuplicates(duplicates);
//    }
//}
