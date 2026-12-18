package model;


    public class Doctor extends Person {

        private String doctorId;
        private String specialization;


        public Doctor(String name, int age, String gender, String phone, String doctorId, String specialization) {
            if (doctorId == null || doctorId.trim().isEmpty()) {
                throw new IllegalArgumentException("Doctor ID cannot be empty!");
            }
            if (specialization == null || specialization.trim().isEmpty()) {
                throw new IllegalArgumentException("\"Specialization cannot be empty!\"!");
            }


            setName(name);
            setAge(age);
            setGender(gender);
            setPhone(phone);

            this.doctorId = doctorId;
            this.specialization = specialization;
        }


        public String getDoctorId() {
            return doctorId;
        }

        public void setDoctorId(String doctorId) {
            if (doctorId == null || doctorId.trim().isEmpty()) {
                throw new IllegalArgumentException("Doctor ID cannot be empty!");
            }
            this.doctorId = doctorId;
        }

        public String getSpecialization() {
            return specialization;
        }

        public void setSpecialization(String specialization) {
            if (specialization == null || specialization.trim().isEmpty()) {
                throw new IllegalArgumentException("Specialization cannot be empty!");
            }
            this.specialization = specialization;
        }


        public void checkup(Patient p) {
            if (p == null) {
                throw new IllegalArgumentException("Patient does not exist!");
            }
            System.out.println("Dr. " + getName() + " (" + specialization + ") checking patient: " + p.getName());
            p.checkup();
        }


        public Prescription createPrescription(String medicines, String instructions) {
            Prescription prescription = new Prescription(medicines, instructions);
            System.out.println("Prescription created by Dr. " + getName());
            System.out.println(prescription.createPrescription());
            return prescription;
        }
    }

