package model;

public class Prescription {
    
    private String medicines;
    private String instructions;

    
    public Prescription(String medicines, String instructions) {
        if (medicines == null || medicines.trim().isEmpty()) {
            throw new IllegalArgumentException("Medicines field cannot be empty!");
        }
        if (instructions == null || instructions.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructions field cannot be empty!");
        }
        this.medicines = medicines;
        this.instructions = instructions;
    }

    public String getMedicines() {
        return medicines;
    }

    public void setMedicines(String medicines) {
        if (medicines == null || medicines.trim().isEmpty()) {
            throw new IllegalArgumentException("Medicine  field cannot be empty!");
        }
        this.medicines = medicines;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        if (instructions == null || instructions.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructions field cannot be empty!");
        }
        this.instructions = instructions;
    }

    public String createPrescription() {
        return "--- PRESCRIPTION ---\n" +
                "Medicines: " + medicines + "\n" +
                "Instructions: " + instructions;
    }
}
