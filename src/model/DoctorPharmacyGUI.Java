import model.Doctor;
import model.Medicine;
import model.Patient;
import model.Prescription;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DoctorPharmacyGUI extends JFrame {

    private Doctor doc;
    private ArrayList<Patient> patientList;
    private ArrayList<Medicine> medicineList;

    private DefaultTableModel patientModel;
    private JTable patientTable;
    private JTextArea checkupArea;

    private JComboBox<String> patientBox;
    private JTextField medField;
    private JTextArea instArea;
    private JTextArea prescOutput;

    private DefaultTableModel medModel;
    private JTable medTable;
    private JTextField searchField;
    private JLabel statusLabel;
    private JTextField addNameField;
    private JTextField addQtyField;

    public DoctorPharmacyGUI() {
        doc = new Doctor("Dr. Ehtisham Hafeez", 32, "Male", "0300-1234567", "DOC-101", "General Physician");
        patientList = new ArrayList<>();
        medicineList = new ArrayList<>();

        addSampleData();

        setTitle("Doctor & Pharmacy Management - " + doc.getName());
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Doctor Dashboard", dashboardPanel());
        tabs.addTab("Prescription", prescriptionPanel());
        tabs.addTab("Pharmacy", pharmacyPanel());

        add(tabs);
    }

    private JPanel dashboardPanel() {
        JPanel p = new JPanel(new BorderLayout(10, 10));

        String[] cols = {"ID", "Name", "Age", "Gender", "CNIC", "Disease", "Type"};
        patientModel = new DefaultTableModel(cols, 0);

        for (Patient pt : patientList) {
            patientModel.addRow(new Object[]{
                    pt.getPatientId(), pt.getName(), pt.getAge(), pt.getGender(),
                    pt.getCnic(), pt.getDisease(), pt.getClass().getSimpleName()
            });
        }

        patientTable = new JTable(patientModel);
        p.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        JButton checkupBtn = new JButton("Checkup Patient");
        checkupArea = new JTextArea(6, 30);
        checkupArea.setEditable(false);

        checkupBtn.addActionListener(e -> doCheckup());

        bottom.add(checkupBtn, BorderLayout.NORTH);
        bottom.add(new JScrollPane(checkupArea), BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    private void doCheckup() {
        int row = patientTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a patient first!");
            return;
        }

        try {
            Patient selected = patientList.get(row);
            doc.checkup(selected);

            String type = selected.getClass().getSimpleName();
            String msg = type.contains("Emergency")
                    ? "Emergency Checkup: Immediate care & tests required."
                    : "Normal Checkup: Routine checkup completed.";

            checkupArea.append("Doctor: " + doc.getName() + " (" + doc.getSpecialization() + ")\n");
            checkupArea.append("Patient: " + selected.getName() + " | Disease: " + selected.getDisease() + "\n");
            checkupArea.append(msg + "\n-----------------------------------\n");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private JPanel prescriptionPanel() {
        JPanel p = new JPanel(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.add(new JLabel("Select Patient:"));
        patientBox = new JComboBox<>();
        for (Patient pt : patientList) {
            patientBox.addItem(pt.getPatientId() + " - " + pt.getName());
        }
        form.add(patientBox);

        form.add(new JLabel("Medicines:"));
        medField = new JTextField();
        form.add(medField);

        form.add(new JLabel("Instructions:"));
        instArea = new JTextArea(2, 20);
        form.add(new JScrollPane(instArea));

        form.add(new JLabel(""));
        JButton saveBtn = new JButton("Create Prescription");
        form.add(saveBtn);

        prescOutput = new JTextArea();
        prescOutput.setEditable(false);

        saveBtn.addActionListener(e -> savePrescription());

        p.add(form, BorderLayout.NORTH);
        p.add(new JScrollPane(prescOutput), BorderLayout.CENTER);

        return p;
    }

    private void savePrescription() {
        try {
            String patientName = (String) patientBox.getSelectedItem();
            String meds = medField.getText();
            String inst = instArea.getText();

            Prescription pr = doc.createPrescription(meds, inst);

            prescOutput.append("Patient: " + patientName + "\n");
            prescOutput.append(pr.createPrescription() + "\n\n");

            medField.setText("");
            instArea.setText("");
            JOptionPane.showMessageDialog(this, "Prescription saved!");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private JPanel pharmacyPanel() {
        JPanel p = new JPanel(new BorderLayout(10, 10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Medicine Name:"));
        searchField = new JTextField(15);
        top.add(searchField);

        JButton checkBtn = new JButton("Check Stock");
        top.add(checkBtn);

        statusLabel = new JLabel("Status: ---");
        top.add(statusLabel);

        checkBtn.addActionListener(e -> checkMedicine());

        String[] cols = {"Medicine Name", "Quantity", "Status"};
        medModel = new DefaultTableModel(cols, 0);
        updateTable();

        medTable = new JTable(medModel);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.add(new JLabel("Name:"));
        addNameField = new JTextField(12);
        bottom.add(addNameField);

        bottom.add(new JLabel("Qty:"));
        addQtyField = new JTextField(5);
        bottom.add(addQtyField);

        JButton updateBtn = new JButton("Add / Update Stock");
        bottom.add(updateBtn);

        updateBtn.addActionListener(e -> addOrUpdateMedicine());

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(medTable), BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);

        return p;
    }

    private void checkMedicine() {
        String name = searchField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a medicine name!");
            return;
        }

        for (Medicine m : medicineList) {
            if (m.getMedicineName().equalsIgnoreCase(name)) {
                m.checkStock();
                if (m.isAvailable()) {
                    statusLabel.setText("Status: Available (" + m.getQuantity() + ")");
                } else {
                    statusLabel.setText("Status: Unavailable");
                }
                return;
            }
        }
        statusLabel.setText("Status: Unavailable (Not in list)");
    }

    private void addOrUpdateMedicine() {
        try {
            String name = addNameField.getText().trim();
            int qty = Integer.parseInt(addQtyField.getText().trim());

            for (Medicine m : medicineList) {
                if (m.getMedicineName().equalsIgnoreCase(name)) {
                    m.updateStock(qty);
                    updateTable();
                    addNameField.setText("");
                    addQtyField.setText("");
                    JOptionPane.showMessageDialog(this, "Stock updated!");
                    return;
                }
            }

            medicineList.add(new Medicine(name, qty));
            updateTable();
            addNameField.setText("");
            addQtyField.setText("");
            JOptionPane.showMessageDialog(this, "Medicine added!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter quantity in numbers!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateTable() {
        medModel.setRowCount(0);
        for (Medicine m : medicineList) {
            String st = m.isAvailable() ? "Available" : "Unavailable";
            medModel.addRow(new Object[]{m.getMedicineName(), m.getQuantity(), st});
        }
    }

    private void addSampleData() {
        medicineList.add(new Medicine("Panadol", 50));
        medicineList.add(new Medicine("Brufen", 0));
        medicineList.add(new Medicine("Augmentin", 20));

        patientList.add(new NormalPatientTest("Ali Raza", 25, "Male", "0300-1111111", 101, "35201-1111111-1", "Fever"));
        patientList.add(new EmergencyPatientTest("Fatima Khan", 40, "Female", "0300-2222222", 102, "35202-2222222-2", "Chest Pain"));
    }

    private static class NormalPatientTest extends Patient {
        public NormalPatientTest(String name, int age, String gender, String phone, int id, String cnic, String disease) {
            setName(name); setAge(age); setGender(gender); setPhone(phone);
            setPatientId(id); setCnic(cnic); setDisease(disease);
        }

        @Override
        public void checkup() {
            System.out.println("Normal patient checkup: " + getName());
        }
    }

    private static class EmergencyPatientTest extends Patient {
        public EmergencyPatientTest(String name, int age, String gender, String phone, int id, String cnic, String disease) {
            setName(name); setAge(age); setGender(gender); setPhone(phone);
            setPatientId(id); setCnic(cnic); setDisease(disease);
        }

        @Override
        public void checkup() {
            System.out.println("Emergency patient checkup: " + getName());
        }
    }

    public static void main(String[] args) {
        new DoctorPharmacyGUI().setVisible(true);
    }
}
