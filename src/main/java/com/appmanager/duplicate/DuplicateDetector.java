//////package com.appmanager.duplicate;
//////
//////import com.appmanager.hash.HashGenerator;
//////
//////import java.io.File;
//////import java.util.*;
//////
//////public class DuplicateDetector {
//////
//////    private final HashGenerator hashGenerator = new HashGenerator();
//////
//////    /**
//////     * Finds duplicate files based on hash.
//////     *
//////     * @param files List of files to check
//////     * @return Map of hash to list of duplicate files
//////     */
//////    public Map<String, List<File>> findDuplicates(List<File> files) {
//////        Map<String, List<File>> hashToFileList = new HashMap<>();
//////
//////        for (File file : files) {
//////            String hash = hashGenerator.generateHash(file);
//////            if (hash != null) {
//////                hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
//////            }
//////        }
//////
//////        // Filter and return only actual duplicates (hashes with more than one file)
//////        Map<String, List<File>> duplicates = new HashMap<>();
//////        for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
//////            if (entry.getValue().size() > 1) {
//////                duplicates.put(entry.getKey(), entry.getValue());
//////            }
//////        }
//////
//////        return duplicates;
//////    }
//////}
////
////package com.appmanager.duplicate;
////
////import com.appmanager.hash.HashGenerator;
////
////import java.io.File;
////import java.util.*;
////
////public class DuplicateDetector {
////
////    private final HashGenerator hashGenerator = new HashGenerator();
////
////    /**
////     * Finds duplicate files based on hash.
////     *
////     * @param files List of files to check
////     * @return Map of hash to list of duplicate files
////     */
////    public Map<String, List<File>> findDuplicates(List<File> files) {
////        Map<String, List<File>> hashToFileList = new HashMap<>();
////
////        for (File file : files) {
////            String hash = hashGenerator.generateHash(file);
////            if (hash != null) {
////                hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
////            }
////        }
////
////        // Filter and return only actual duplicates (hashes with more than one file)
////        Map<String, List<File>> duplicates = new HashMap<>();
////        for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
////            if (entry.getValue().size() > 1) {
////                duplicates.put(entry.getKey(), entry.getValue());
////            }
////        }
////
////        return duplicates;
////    }
////}
////package com.appmanager.duplicate;
////
////import org.apache.commons.codec.digest.DigestUtils;
////
////import java.io.File;
////import java.io.FileInputStream;
////import java.io.IOException;
////import java.util.*;
////
////public class DuplicateDetector {
////
////    /**
////     * Finds duplicate files based on SHA-256 hash of their contents.
////     *
////     * @param files List of files to scan
////     * @return Map of hash to list of duplicate files
////     */
////    public Map<String, List<File>> findDuplicates(List<File> files) {
////        Map<String, List<File>> hashToFileList = new HashMap<>();
////
////        for (File file : files) {
////            try (FileInputStream fis = new FileInputStream(file)) {
////                String hash = DigestUtils.sha256Hex(fis);
////                hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
////            } catch (IOException e) {
////                System.err.println("Error reading file: " + file.getAbsolutePath());
////            }
////        }
////
////        // Filter and return only those hashes with more than one file (duplicates)
////        Map<String, List<File>> duplicates = new HashMap<>();
////        for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
////            if (entry.getValue().size() > 1) {
////                duplicates.put(entry.getKey(), entry.getValue());
////            }
////        }
////
////        return duplicates;
////    }
////}
//
//package com.appmanager.duplicate;
//
//import org.apache.commons.codec.digest.DigestUtils;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.util.*;
//
//public class DuplicateDetector {
//
//    public Map<String, List<File>> findDuplicates(List<File> files) {
//        Map<String, List<File>> hashToFileList = new HashMap<>();
//
//        for (File file : files) {
//            try (FileInputStream fis = new FileInputStream(file)) {
//                String hash = DigestUtils.sha256Hex(fis);
//                hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
//            } catch (IOException e) {
//                com.appmanager.LoggerService.log("Error reading: " + file.getAbsolutePath());
//            }
//        }
//
//        Map<String, List<File>> duplicates = new HashMap<>();
//        for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
//            if (entry.getValue().size() > 1) {
//                duplicates.put(entry.getKey(), entry.getValue());
//                LoggerService.log("Duplicate group found: " + entry.getValue().size() + " files");
//                for (File file : entry.getValue()) {
//                    LoggerService.log(" → " + file.getAbsolutePath());
//                }
//            }
//        }
//
//        return duplicates;
//    }
//}
//
//
package com.appmanager.duplicate;

import com.appmanager.LoggerService;
import org.apache.commons.codec.digest.DigestUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class DuplicateDetector {

    /**
     * Scans the list of files and finds duplicates based on SHA-256 hash.
     * Logs every step for transparency.
     *
     * @param files List of files to scan
     * @return Map of hash to list of duplicate files
     */
    public Map<String, List<File>> findDuplicates(List<File> files) {
        Map<String, List<File>> hashToFileList = new HashMap<>();
        LoggerService.log("🔍 Starting duplicate scan...");

        for (File file : files) {
            if (file == null || !file.exists() || !file.isFile()) {
                LoggerService.log("⚠️ Skipping invalid file: " + (file != null ? file.getAbsolutePath() : "null"));
                continue;
            }

            try (FileInputStream fis = new FileInputStream(file)) {
                String hash = DigestUtils.sha256Hex(fis);
                hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
            } catch (IOException e) {
                LoggerService.log("❌ Error reading: " + file.getAbsolutePath() + " - " + e.getMessage());
            }
        }

        Map<String, List<File>> duplicates = new HashMap<>();
        for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
            List<File> duplicateFiles = entry.getValue();
            if (duplicateFiles.size() > 1) {
                duplicates.put(entry.getKey(), duplicateFiles);
                LoggerService.log("✅ Duplicate group found (" + duplicateFiles.size() + " files):");
                for (File file : duplicateFiles) {
                    LoggerService.log("    → " + file.getAbsolutePath());
                }
            }
        }

        if (duplicates.isEmpty()) {
            LoggerService.log("✅ No duplicates found.");
        } else {
            LoggerService.log("🗂️ Total duplicate groups found: " + duplicates.size());
        }

        return duplicates;
    }
}

