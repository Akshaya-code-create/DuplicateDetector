package com.appmanager.scanner;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class FileScanner {

    // Default supported application file extensions
    private static final String[] DEFAULT_EXTENSIONS = {
            "exe",    // Windows Executable
            "jar",    // Java Archive
            "msi",    // Windows Installer
            "apk",    // Android Package
            "bat",    // Batch script (Windows)
            "sh",     // Shell script (Unix/Linux)
            "app",    // macOS application bundle
            "deb",    // Debian package
            "rpm",    // Red Hat package
            "dmg",    // macOS Disk Image
            "py",     // Python scripts
            "bin",    // Binary files
            "com",    // Command file
            "vb",     // Visual Basic script
            "ps1",    // PowerShell script
            "run", "txt"     // Linux run installer
    };


    /**
     * Recursively scans the given directory for files matching the specified extensions.
     *
     * @param path       Root directory to scan
     * @param extensions List of extensions (e.g., ["exe", "jar"]); if null, defaults are used
     * @return List of matching application files
     */
    public List<File> scanDirectory(String path, List<String> extensions) {
        List<File> appFiles = new ArrayList<>();
        File root = new File(path);

        if (!root.exists() || !root.isDirectory()) {
            System.err.println("❌ Invalid directory: " + path);
            return appFiles;
        }

        // Use provided extensions or fallback to default
        String[] exts = (extensions != null && !extensions.isEmpty())
                ? extensions.toArray(new String[0])
                : DEFAULT_EXTENSIONS;

        // Recursively scan files using Apache Commons IO
        Collection<File> files = FileUtils.listFiles(root, exts, true);
        appFiles.addAll(files);

        return appFiles;
    }
}
