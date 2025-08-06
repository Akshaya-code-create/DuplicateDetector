//package com.appmanager;
//
//import org.apache.commons.codec.digest.DigestUtils;
//
//import java.io.*;
//import java.util.*;
//
//public class Main {
//
//    // --- Duplicate Detection Logic ---
//    static class DuplicateDetector {
//        public Map<String, List<File>> findDuplicates(List<File> files) {
//            Map<String, List<File>> hashToFileList = new HashMap<>();
//
//            for (File file : files) {
//                try (FileInputStream fis = new FileInputStream(file)) {
//                    String hash = DigestUtils.sha256Hex(fis);
//                    hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
//                } catch (IOException e) {
//                    System.err.println("Error reading file: " + file.getAbsolutePath());
//                }
//            }
//
//            Map<String, List<File>> duplicates = new HashMap<>();
//            for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
//                if (entry.getValue().size() > 1) {
//                    duplicates.put(entry.getKey(), entry.getValue());
//                }
//            }
//
//            return duplicates;
//        }
//    }
//
//    // --- Main Method ---
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter the folder path to scan for duplicates: ");
//        String path = scanner.nextLine();
//        File folder = new File(path);
//
//        if (!folder.exists() || !folder.isDirectory()) {
//            System.err.println("Invalid folder path. Please provide a valid directory.");
//            return;
//        }
//
//        List<File> files = listFilesRecursively(folder);
//
//        DuplicateDetector detector = new DuplicateDetector();
//        Map<String, List<File>> duplicates = detector.findDuplicates(files);
//
//        if (duplicates.isEmpty()) {
//            System.out.println("No duplicate files found.");
//        } else {
//            System.out.println("Duplicate files found:");
//            for (List<File> group : duplicates.values()) {
//                System.out.println("--- Duplicate Group ---");
//                for (File file : group) {
//                    System.out.println(file.getAbsolutePath());
//                }
//            }
//
//            // Ask user if they want to delete
//            System.out.print("Do you want to delete the duplicate files? (yes/no): ");
//            String confirm = scanner.nextLine();
//            if (confirm.equalsIgnoreCase("yes")) {
//                deleteDuplicates(duplicates);
//            } else {
//                System.out.println("Duplicate files were not deleted.");
//            }
//        }
//    }
//
//    private static List<File> listFilesRecursively(File directory) {
//        List<File> files = new ArrayList<>();
//        File[] entries = directory.listFiles();
//
//        if (entries != null) {
//            for (File entry : entries) {
//                if (entry.isDirectory()) {
//                    files.addAll(listFilesRecursively(entry));
//                } else {
//                    files.add(entry);
//                }
//            }
//        }
//
//        return files;
//    }
//
//    private static void deleteDuplicates(Map<String, List<File>> duplicates) {
//        int deletedCount = 0;
//
//        for (List<File> group : duplicates.values()) {
//            for (int i = 1; i < group.size(); i++) {
//                File file = group.get(i);
//                if (file.delete()) {
//                    deletedCount++;
//                    System.out.println("Deleted: " + file.getAbsolutePath());
//                } else {
//                    System.err.println("Failed to delete: " + file.getAbsolutePath());
//                }
//            }
//        }
//
//        System.out.println(deletedCount + " duplicate files deleted.");
//    }
//}
//package com.appmanager;
//
//import com.appmanager.ui.GUI;
//import org.apache.commons.codec.digest.DigestUtils;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.io.*;
//import java.util.*;
//import java.util.List;
//
//public class Main {
//
//    // --- Duplicate Detection Logic ---
//    static class DuplicateDetector {
//        public Map<String, List<File>> findDuplicates(List<File> files) {
//            Map<String, List<File>> hashToFileList = new HashMap<>();
//
//            for (File file : files) {
//                try (FileInputStream fis = new FileInputStream(file)) {
//                    String hash = DigestUtils.sha256Hex(fis);
//                    hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
//                } catch (IOException e) {
//                    System.err.println("Error reading file: " + file.getAbsolutePath());
//                }
//            }
//
//            Map<String, List<File>> duplicates = new HashMap<>();
//            for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
//                if (entry.getValue().size() > 1) {
//                    duplicates.put(entry.getKey(), entry.getValue());
//                }
//            }
//
//            return duplicates;
//        }
//    }
//
//    // --- GUI Code ---
//    static class DuplicateAppUI {
//        private JFrame frame;
//        private JTable table;
//        private DefaultTableModel model;
//        private JLabel folderLabel;
//        private File selectedFolder;
//
//        public void launchUI() {
//            frame = new JFrame("Duplicate File Detector");
//            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//            frame.setSize(700, 500);
//            frame.setLayout(new BorderLayout());
//
//            JButton selectFolderButton = new JButton("Select Folder");
//            selectFolderButton.addActionListener(e -> chooseFolder());
//
//            folderLabel = new JLabel("No folder selected");
//            JPanel topPanel = new JPanel(new BorderLayout());
//            topPanel.add(selectFolderButton, BorderLayout.WEST);
//            topPanel.add(folderLabel, BorderLayout.CENTER);
//
//            model = new DefaultTableModel(new String[]{"Duplicate File Path"}, 0);
//            table = new JTable(model);
//            JScrollPane scrollPane = new JScrollPane(table);
//
//            frame.add(topPanel, BorderLayout.NORTH);
//            frame.add(scrollPane, BorderLayout.CENTER);
//
//            frame.setVisible(true);
//        }
//
//        private void chooseFolder() {
//            JFileChooser fileChooser = new JFileChooser();
//            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
//
//            int result = fileChooser.showOpenDialog(frame);
//            if (result == JFileChooser.APPROVE_OPTION) {
//                selectedFolder = fileChooser.getSelectedFile();
//                folderLabel.setText("Selected: " + selectedFolder.getAbsolutePath());
//                scanAndDisplayDuplicates();
//            }
//        }
//
//        private void scanAndDisplayDuplicates() {
//            model.setRowCount(0);
//            DuplicateDetector detector = new DuplicateDetector();
//            List<File> files = listFilesRecursively(selectedFolder);
//            Map<String, List<File>> duplicates = detector.findDuplicates(files);
//
//            if (duplicates.isEmpty()) {
//                JOptionPane.showMessageDialog(frame, "No duplicate files found.");
//            } else {
//                for (List<File> group : duplicates.values()) {
//                    model.addRow(new Object[]{"--- Duplicate Group ---"});
//                    for (File file : group) {
//                        model.addRow(new Object[]{file.getAbsolutePath()});
//                    }
//                }
//            }
//        }
//    }
//
//    // --- File Listing ---
//    private static List<File> listFilesRecursively(File directory) {
//        List<File> files = new ArrayList<>();
//        File[] entries = directory.listFiles();
//
//        if (entries != null) {
//            for (File entry : entries) {
//                if (entry.isDirectory()) {
//                    files.addAll(listFilesRecursively(entry));
//                } else {
//                    files.add(entry);
//                }
//            }
//        }
//
//        return files;
//    }
//
//    // --- Main Method ---
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            DuplicateAppUI appUI = new DuplicateAppUI();
//            appUI.launchUI();
//            new GUI().launchUI();
//        });
//    }
////}
package com.appmanager;

import com.appmanager.ui.GUI;
import org.apache.commons.codec.digest.DigestUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class Main {

    // --- Duplicate Detection Logic ---
    static class DuplicateDetector {
        public Map<String, List<File>> findDuplicates(List<File> files) {
            Map<String, List<File>> hashToFileList = new HashMap<>();

            for (File file : files) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    String hash = DigestUtils.sha256Hex(fis);
                    hashToFileList.computeIfAbsent(hash, k -> new ArrayList<>()).add(file);
                } catch (IOException e) {
                    System.err.println("Error reading file: " + file.getAbsolutePath());
                }
            }

            Map<String, List<File>> duplicates = new HashMap<>();
            for (Map.Entry<String, List<File>> entry : hashToFileList.entrySet()) {
                if (entry.getValue().size() > 1) {
                    duplicates.put(entry.getKey(), entry.getValue());
                }
            }

            return duplicates;
        }
    }

    // --- GUI Code ---
    static class DuplicateAppUI {
        private JFrame frame;
        private JTable table;
        private DefaultTableModel model;
        private JLabel folderLabel;
        private File selectedFolder;
        private List<File> allDuplicateFiles = new ArrayList<>();

        public void launchUI() {
            frame = new JFrame("Duplicate File Detector");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLayout(new BorderLayout());

            // Top panel
            JButton selectFolderButton = new JButton("Select Folder");
            selectFolderButton.addActionListener(e -> chooseFolder());

            JButton deleteButton = new JButton("Delete Selected");
            deleteButton.addActionListener(e -> deleteSelectedFiles());

            folderLabel = new JLabel("No folder selected");

            JPanel topPanel = new JPanel(new BorderLayout());
            JPanel buttonsPanel = new JPanel();
            buttonsPanel.add(selectFolderButton);
            buttonsPanel.add(deleteButton);
            topPanel.add(buttonsPanel, BorderLayout.WEST);
            topPanel.add(folderLabel, BorderLayout.CENTER);

            // Table model with checkbox
            model = new DefaultTableModel(new Object[]{"Select", "Duplicate File Path"}, 0) {
                @Override
                public Class<?> getColumnClass(int columnIndex) {
                    return columnIndex == 0 ? Boolean.class : String.class;
                }

                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 0;
                }
            };

            table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);

            frame.add(topPanel, BorderLayout.NORTH);
            frame.add(scrollPane, BorderLayout.CENTER);

            frame.setVisible(true);
        }

        private void chooseFolder() {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            int result = fileChooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedFolder = fileChooser.getSelectedFile();
                folderLabel.setText("Selected: " + selectedFolder.getAbsolutePath());
                scanAndDisplayDuplicates();
            }
        }

        private void scanAndDisplayDuplicates() {
            model.setRowCount(0);
            allDuplicateFiles.clear();

            DuplicateDetector detector = new DuplicateDetector();
            List<File> files = listFilesRecursively(selectedFolder);
            Map<String, List<File>> duplicates = detector.findDuplicates(files);

            if (duplicates.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No duplicate files found.");
            } else {
                for (List<File> group : duplicates.values()) {
                    for (File file : group) {
                        model.addRow(new Object[]{false, file.getAbsolutePath()});
                        allDuplicateFiles.add(file);
                    }
                }
            }
        }

        private void deleteSelectedFiles() {
            int rowCount = model.getRowCount();
            List<File> filesToDelete = new ArrayList<>();

            for (int i = 0; i < rowCount; i++) {
                boolean selected = (Boolean) model.getValueAt(i, 0);
                if (selected) {
                    File file = new File((String) model.getValueAt(i, 1));
                    filesToDelete.add(file);
                }
            }

            if (filesToDelete.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No files selected for deletion.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(frame,
                    "Are you sure you want to delete " + filesToDelete.size() + " files?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                int deleted = 0;
                for (File file : filesToDelete) {
                    if (file.exists() && file.delete()) {
                        deleted++;
                    }
                }
                JOptionPane.showMessageDialog(frame, deleted + " files deleted.");
                scanAndDisplayDuplicates(); // Refresh after deletion
            }
        }

        private List<File> listFilesRecursively(File directory) {
            List<File> files = new ArrayList<>();
            File[] entries = directory.listFiles();

            if (entries != null) {
                for (File entry : entries) {
                    if (entry.isDirectory()) {
                        files.addAll(listFilesRecursively(entry));
                    } else {
                        files.add(entry);
                    }
                }
            }
            return files;
        }
    }

    // --- Main ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DuplicateAppUI ui = new DuplicateAppUI();
            ui.launchUI();
            new GUI().launchUI();
        });
    }
}
