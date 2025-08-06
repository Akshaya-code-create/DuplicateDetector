//package com.appmanager.util;
//
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//public class LoggerService {
//
//    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//
//    /**
//     * Logs a message with timestamp.
//     *
//     * @param message Message to log
//     */
//    public void log(String message) {
//        String timestamp = LocalDateTime.now().format(formatter);
//        System.out.println("[LOG " + timestamp + "] " + message);
//    }
//
//    /**
//     * Logs an error message with timestamp.
//     *
//     * @param message Error message
//     */
//    public void error(String message) {
//        String timestamp = LocalDateTime.now().format(formatter);
//        System.err.println("[ERROR " + timestamp + "] " + message);
//    }
//}
package com.appmanager;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerService {
    private static final String LOG_FILE = "app-log.txt";

    public static void log(String message) {
        String logMessage = "[" + LocalDateTime.now() + "] " + message;
        System.out.println(logMessage);

        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(logMessage + "\n");
        } catch (IOException e) {
            System.err.println("Failed to write log.");
        }
    }
}
