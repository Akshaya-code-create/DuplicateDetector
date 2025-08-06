
package com.appmanager.ui;

import com.appmanager.duplicate.DuplicateDetector;
import com.appmanager.LoggerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.*;
import java.util.List;

public class GUI {
    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;
    private JLabel folderLabel;
    private List<File> selectedFolders = new ArrayList<>();
    private Map<String, List<File>> duplicateFilesMap = new HashMap<>();
    private List<File> allFiles = new ArrayList<>();

    public void launchUI() {
        frame = new JFrame("Duplicate File Detector");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLayout(new BorderLayout());

        // Top Panel
        JButton selectFolderButton = new JButton("Select Folder(s)");
        selectFolderButton.addActionListener(e -> chooseFolders());

        JButton deleteButton = new JButton("Delete Selected Files");
        deleteButton.addActionListener(e -> deleteSelectedFiles());

        folderLabel = new JLabel("No folders selected");

        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(selectFolderButton);
        buttonPanel.add(deleteButton);

        topPanel.add(buttonPanel, BorderLayout.WEST);
        topPanel.add(folderLabel, BorderLayout.CENTER);

        // Table with Checkboxes
        model = new DefaultTableModel(new Object[]{"Select", "Duplicate File Path"}, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return (columnIndex == 0) ? Boolean.class : String.class;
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

    private void chooseFolders() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setMultiSelectionEnabled(true);

        int result = chooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFolders.clear();
            selectedFolders.addAll(Arrays.asList(chooser.getSelectedFiles()));

            StringBuilder pathList = new StringBuilder("<html>");
            for (File f : selectedFolders) {
                pathList.append(f.getAbsolutePath()).append("<br>");
            }
            pathList.append("</html>");
            folderLabel.setText("Selected: " + pathList);

            LoggerService.log("Folders selected for scanning:");
            for (File f : selectedFolders) {
                LoggerService.log("→ " + f.getAbsolutePath());
            }

            scanAndDisplayDuplicates();
        }
    }

    private void scanAndDisplayDuplicates() {
        model.setRowCount(0);
        allFiles.clear();

        for (File folder : selectedFolders) {
            allFiles.addAll(listFilesRecursively(folder));
        }

        DuplicateDetector detector = new DuplicateDetector();
        duplicateFilesMap = detector.findDuplicates(allFiles);

        if (duplicateFilesMap.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No duplicate files found.");
            LoggerService.log("No duplicate files found.");
        } else {
            for (List<File> group : duplicateFilesMap.values()) {
                model.addRow(new Object[]{false, "--- Duplicate Group ---"});
                for (File file : group) {
                    model.addRow(new Object[]{false, file.getAbsolutePath()});
                }
            }
            LoggerService.log("Displayed duplicate groups on UI.");
        }
    }

    private void deleteSelectedFiles() {
        int rowCount = model.getRowCount();
        boolean anyDeleted = false;

        for (int i = rowCount - 1; i >= 0; i--) {
            Boolean isSelected = (Boolean) model.getValueAt(i, 0);
            String filePath = (String) model.getValueAt(i, 1);

            if (isSelected != null && isSelected && !filePath.startsWith("---")) {
                File file = new File(filePath);
                if (file.exists() && file.delete()) {
                    model.removeRow(i);
                    LoggerService.log("Deleted: " + filePath);
                    anyDeleted = true;
                } else {
                    LoggerService.log("Failed to delete: " + filePath);
                }
            }
        }

        if (anyDeleted) {
            JOptionPane.showMessageDialog(frame, "Selected files deleted successfully.");
        } else {
            JOptionPane.showMessageDialog(frame, "No files were deleted.");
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


