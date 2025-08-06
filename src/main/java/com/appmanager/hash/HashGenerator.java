package com.appmanager.hash;

import org.apache.commons.codec.digest.DigestUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class HashGenerator {

    /**
     * Generates a SHA-256 hash for the given file.
     *
     * @param file File to hash
     * @return Hexadecimal hash string, or null if error occurs
     */
    public String generateHash(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            return DigestUtils.sha256Hex(fis);
        } catch (IOException e) {
            System.err.println("Error hashing file: " + file.getAbsolutePath());
            return null;
        }
    }
}
