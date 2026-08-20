import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;

public class NOCApp {

    // collections fields for all cylinder types
    public static ArrayList<LPGCylinder> list = new ArrayList<>();

    public static void main(String[] args) {
        // Main Window Frame
        JFrame frame = new JFrame("Nepal Oil Corporation (N.O.C.) - LPG Gas Management System");
        frame.setSize(1200, 790);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        // input fields and labels

        // Month Selection
        JLabel monthLabel = new JLabel("Nepali Month:");
        monthLabel.setBounds(50, 30, 150, 30);
        frame.add(monthLabel);

        JComboBox<String> monthComboBox = new JComboBox<>(new String[] {
                "Baishakh", "Jestha", "Ashadh", "Shrawan", "Bhadra", "Ashwin",
                "Kartik", "Mangsir", "Poush", "Magh", "Falgun", "Chaitra"
        });
        monthComboBox.setBounds(220, 30, 300, 30);
        frame.add(monthComboBox);

        // Cylinder Type
        JLabel typeLabel = new JLabel("Cylinder Type:");
        typeLabel.setBounds(50, 75, 150, 30);
        frame.add(typeLabel);

        JComboBox<String> typeComboBox = new JComboBox<>(new String[] { "Domestic", "Commercial" });
        typeComboBox.setBounds(220, 75, 300, 30);
        frame.add(typeComboBox);

        // Weight
        JLabel weightLabel = new JLabel("Cylinder Weight:");
        weightLabel.setBounds(50, 120, 150, 30);
        frame.add(weightLabel);

        JComboBox<String> weightComboBox = new JComboBox<>(new String[] { "14.2 kg", "19.0 kg", "5.0 kg" });
        weightComboBox.setBounds(220, 120, 300, 30);
        frame.add(weightComboBox);

        // Cylinder ID
        JLabel idLabel = new JLabel("Cylinder ID (e.g., NOC-001):");
        idLabel.setBounds(50, 165, 170, 30);
        frame.add(idLabel);

        JTextField idTextField = new JTextField();
        idTextField.setBounds(220, 165, 300, 30);
        frame.add(idTextField);

        // Booking ID
        JLabel bookingLabel = new JLabel("Booking ID:");
        bookingLabel.setBounds(50, 210, 150, 30);
        frame.add(bookingLabel);

        JTextField bookingTextField = new JTextField();
        bookingTextField.setBounds(220, 210, 300, 30);
        frame.add(bookingTextField);

        // Quantity (Commercial)
        JLabel quantityLabel = new JLabel("Quantity");
        quantityLabel.setBounds(50, 435, 170, 30);
        frame.add(quantityLabel);

        JTextField quantityTextField = new JTextField(" ");
        quantityTextField.setBounds(220, 435, 300, 30);
        frame.add(quantityTextField);

        // Base Price
        JLabel priceLabel = new JLabel("Base Price");
        priceLabel.setBounds(50, 255, 150, 30);
        frame.add(priceLabel);

        JTextField priceTextField = new JTextField();
        priceTextField.setBounds(220, 255, 300, 30);
        frame.add(priceTextField);

        // Citizenship Number (Domestic)
        JLabel citizenshipLabel = new JLabel("Citizenship No.");
        citizenshipLabel.setBounds(50, 300, 170, 30);
        frame.add(citizenshipLabel);

        JTextField citizenshipTextField = new JTextField();
        citizenshipTextField.setBounds(220, 300, 300, 30);
        frame.add(citizenshipTextField);

        // Subsidy Amount (Domestic)
        JLabel subsidyLabel = new JLabel("Subsidy Amount ");
        subsidyLabel.setBounds(50, 345, 170, 30);
        frame.add(subsidyLabel);

        JTextField subsidyTextField = new JTextField();
        subsidyTextField.setBounds(220, 345, 300, 30);
        frame.add(subsidyTextField);

        // Business License Number (Commercial)
        JLabel licenseLabel = new JLabel("License No.");
        licenseLabel.setBounds(50, 390, 170, 30);
        frame.add(licenseLabel);

        JTextField licenseTextField = new JTextField();
        licenseTextField.setBounds(220, 390, 300, 30);
        frame.add(licenseTextField);

        // display area and table for showing the records

        JLabel displayAreaLabel = new JLabel("Display Area");
        displayAreaLabel.setBounds(560, 10, 200, 20);
        frame.add(displayAreaLabel);

        JTextArea displayTextArea = new JTextArea();
        displayTextArea.setEditable(false);
        JScrollPane textScrollPane = new JScrollPane(displayTextArea);
        textScrollPane.setBounds(560, 30, 580, 200);
        frame.add(textScrollPane);

        JLabel tableLabel = new JLabel("Registered Cylinder Records information");
        tableLabel.setBounds(560, 240, 200, 20);
        frame.add(tableLabel);

        String[] columnNames = { "Cylinder ID", "Booking ID", "Type", "Month", "Weight", "Final Price" };
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBounds(560, 265, 580, 200);
        frame.add(tableScrollPane);

        // all buttons

        // row 1
        JButton addDomesticBtn = new JButton("Add Domestic Cylinder");
        addDomesticBtn.setBounds(20, 590, 360, 40);
        frame.add(addDomesticBtn);

        JButton addCommercialBtn = new JButton("Add Commercial Cylinder");
        addCommercialBtn.setBounds(390, 590, 360, 40);
        frame.add(addCommercialBtn);

        JButton calcBillBtn = new JButton("Calculate Bill");
        calcBillBtn.setBounds(760, 590, 360, 40);
        frame.add(calcBillBtn);

        //row 2
        JButton bulkButton = new JButton("Calculate Bulk");
        bulkButton.setBounds(20, 640, 360, 40);
        frame.add(bulkButton);

        JButton displayBtn = new JButton("Display All Cylinder");
        displayBtn.setBounds(390, 640, 360, 40);
        frame.add(displayBtn);

        JButton identifyBtn = new JButton("Identify Cylinder Type");
        identifyBtn.setBounds(760, 640, 360, 40);
        frame.add(identifyBtn);

        //row 3
        JButton clearBtn = new JButton("Clear Fields");
        clearBtn.setBounds(20, 690, 360, 40);
        frame.add(clearBtn);

        JButton saveBtn = new JButton("Save to File");
        saveBtn.setBounds(390, 690, 360, 40);
        frame.add(saveBtn);

        JButton loadBtn = new JButton("Load from File");
        loadBtn.setBounds(760, 690, 360, 40);
        frame.add(loadBtn);

        //  validation for cylinder ID, citizenship number, booking ID uniqueness, and monthly quota limit

        java.util.function.Predicate<String> isValidCylinderId = (id) -> id.matches("^NOC-\\d+$");

        java.util.function.Predicate<String> isValidCitizenship = (citizenship) -> citizenship.matches("^\\d{12}$");

        java.util.function.Predicate<String> isDuplicateBooking = (bookingId) -> {
            for (LPGCylinder c : list) {
                if (c.getBookingId().equalsIgnoreCase(bookingId.trim()))
                    return true;
            }
            return false;
        };

        java.util.function.BiPredicate<String, String> isQuotaExceeded = (citizenship, month) -> {
            int count = 0;
            for (LPGCylinder c : list) {
                if (c instanceof DomesticCylinder) {
                    DomesticCylinder dc = (DomesticCylinder) c;
                    if (dc.getCitizenshipNumber().equals(citizenship) && dc.getBookingMonth().equalsIgnoreCase(month)) {
                        count++;
                    }
                }
            }
            return count >= 2;
        };

        // action listeners for buttons

        // 1. Add Domestic Customer
        addDomesticBtn.addActionListener(e -> {
            try {
                String id = idTextField.getText().trim();
                String bookingId = bookingTextField.getText().trim();
                String month = (String) monthComboBox.getSelectedItem();
                String weightStr = ((String) weightComboBox.getSelectedItem()).replace(" kg", "");
                String citizenship = citizenshipTextField.getText().trim();

                // 1. Empty Fields Check
                if (id.isEmpty() || bookingId.isEmpty() || priceTextField.getText().trim().isEmpty() ||
                        subsidyTextField.getText().trim().isEmpty() || citizenship.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in all mandatory domestic fields.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 2. Cylinder ID Validation
                if (!isValidCylinderId.test(id)) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid Cylinder ID format! Must follow format NOC-XXX (e.g. NOC-001).",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 3. Citizenship Number Validation (12 Digits)
                if (!isValidCitizenship.test(citizenship)) {
                    JOptionPane.showMessageDialog(frame, "Citizenship number must be exactly 12 numeric digits.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double weight = Double.parseDouble(weightStr);
                double price = Double.parseDouble(priceTextField.getText().trim());
                double subsidy = Double.parseDouble(subsidyTextField.getText().trim());

                // 4. Positive Price & Weight Validation
                if (price <= 0 || weight <= 0 || subsidy < 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Price and weight must be positive numbers (greater than zero).", "Validation Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 5. Price vs Subsidy Validation
                if (subsidy > price) {
                    JOptionPane.showMessageDialog(frame, "Subsidy amount cannot exceed base price.", "Validation Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 6. Booking ID Uniqueness Validation
                if (isDuplicateBooking.test(bookingId)) {
                    JOptionPane.showMessageDialog(frame, "Booking ID already exists in system!", "Duplicate Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 7. Monthly Quota Validation (Max 2 Cylinders)
                if (isQuotaExceeded.test(citizenship, month)) {
                    JOptionPane.showMessageDialog(frame,
                            "Monthly quota limit reached! Maximum 2 domestic cylinders per customer per month.",
                            "Quota Limit Exceeded", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                DomesticCylinder dc = new DomesticCylinder(id, bookingId, price, weight, month, subsidy, citizenship);
                list.add(dc);

                model.addRow(new Object[] {
                        dc.getCylinderId(),
                        dc.getBookingId(),
                        dc.getCylinderType(),
                        dc.getBookingMonth(),
                        dc.getWeight(),
                        dc.calculateFinalPrice()
                });

                displayTextArea.append("REGISTERED: " + dc.display() + "\n");
                JOptionPane.showMessageDialog(frame, "Domestic Cylinder Record Created Successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid numeric input entered for Price or Subsidy.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 2. Add Commercial Customer
        addCommercialBtn.addActionListener(e -> {
            try {
                String id = idTextField.getText().trim();
                String bookingId = bookingTextField.getText().trim();
                String month = (String) monthComboBox.getSelectedItem();
                String weightStr = ((String) weightComboBox.getSelectedItem()).replace(" kg", "");

                // 1. Empty Fields Check
                if (id.isEmpty() || bookingId.isEmpty() || priceTextField.getText().trim().isEmpty() ||
                        licenseTextField.getText().trim().isEmpty() || quantityTextField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill in all mandatory commercial fields.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 2. Cylinder ID Validation
                if (!isValidCylinderId.test(id)) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid Cylinder ID format! Must follow format NOC-XXX (e.g. NOC-001).",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double weight = Double.parseDouble(weightStr);
                double price = Double.parseDouble(priceTextField.getText().trim());
                int quantity = Integer.parseInt(quantityTextField.getText().trim());
                String license = licenseTextField.getText().trim();

                // 3. Positive Price & Quantity Validation
                if (price <= 0 || weight <= 0 || quantity <= 0) {
                    JOptionPane.showMessageDialog(frame, "Price, weight, and quantity must be positive numbers.",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 4. Booking ID Uniqueness Validation
                if (isDuplicateBooking.test(bookingId)) {
                    JOptionPane.showMessageDialog(frame, "Booking ID already exists in system!", "Duplicate Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                CommercialCylinder cc = new CommercialCylinder(id, bookingId, price, weight, month, license, quantity);
                list.add(cc);

                model.addRow(new Object[] {
                        cc.getCylinderId(),
                        cc.getBookingId(),
                        cc.getCylinderType(),
                        cc.getBookingMonth(),
                        cc.getWeight(),
                        cc.calculateFinalPrice()
                });

                displayTextArea.append("REGISTERED: " + cc.display() + "\n");
                JOptionPane.showMessageDialog(frame, "Commercial Cylinder Record Created Successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid numeric input for Price or Quantity.", "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // 3. Calculate Bill
        calcBillBtn.addActionListener(e -> {
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No records found to calculate bill.", "Info",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            displayTextArea.setText("=== BILL CALCULATIONS SUMMARY ===\n");
            for (LPGCylinder c : list) {
                displayTextArea.append(c.getCylinderId() + " [Booking ID: " + c.getBookingId() + "] -> Total Bill: NPR "
                        + c.calculateFinalPrice() + "\n");
            }
        });

        // 4. Display All Customers
        displayBtn.addActionListener(e -> {
            if (list.isEmpty()) {
                displayTextArea.setText("No customer records found.");
                return;
            }
            displayTextArea.setText("=== ALL REGISTERED LPG RECORDS ===\n");
            for (LPGCylinder c : list) {
                displayTextArea.append(c.display() + "\n");
            }
        });

        // 5. Identify Customer Type
        identifyBtn.addActionListener(e -> {
            String targetId = idTextField.getText().trim();
            if (targetId.isEmpty()) {
                targetId = JOptionPane.showInputDialog(frame, "Enter Cylinder ID to Identify:");
                if (targetId == null || targetId.trim().isEmpty())
                    return;
            }

            boolean found = false;
            for (LPGCylinder c : list) {
                if (c.getCylinderId().equalsIgnoreCase(targetId.trim())) {
                    found = true;
                    if (c instanceof DomesticCylinder) {
                        JOptionPane.showMessageDialog(frame,
                                c.getCylinderId() + " is a Domestic (Residential) Customer.", "Type Result",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else if (c instanceof CommercialCylinder) {
                        JOptionPane.showMessageDialog(frame, c.getCylinderId() + " is a Commercial Customer.",
                                "Type Result", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
                }
            }
            if (!found) {
                JOptionPane.showMessageDialog(frame, "No cylinder found matching ID: " + targetId, "Not Found",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
        // 6. Clear Fields
        clearBtn.addActionListener(e -> {
            monthComboBox.setSelectedIndex(0);
            typeComboBox.setSelectedIndex(0);
            weightComboBox.setSelectedIndex(0);
            idTextField.setText("");
            bookingTextField.setText("");
            priceTextField.setText("");
            citizenshipTextField.setText("");
            subsidyTextField.setText("");
            licenseTextField.setText("");
            quantityTextField.setText("1");
            displayTextArea.setText("");
        });

        // 7. Save Data to File
        saveBtn.addActionListener(e -> {
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No data available to save.", "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("customers.txt"))) {
                for (LPGCylinder c : list) {
                    bw.write(c.display());
                    bw.newLine();
                }
                JOptionPane.showMessageDialog(frame, "All customer records successfully saved to 'customers.txt'!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error saving file: " + ex.getMessage(), "File Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // 8. Load Data from File
        loadBtn.addActionListener(e -> {
            try (BufferedReader br = new BufferedReader(new FileReader("customers.txt"))) {
                displayTextArea.setText("=== LOADED FROM FILE (customers.txt) ===\n\n");
                String line;
                while ((line = br.readLine()) != null) {
                    displayTextArea.append(line + "\n");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error loading file: " + ex.getMessage(), "File Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // to make the frame visible
        frame.setVisible(true);
    }
}
