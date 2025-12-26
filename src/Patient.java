public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber){

        this.id = id;
        this.name = name;
        this.birthYear = birthYear;

        if (height > 0) {
            this.height = height;
        } else {
            this.height = 0;
            System.out.println("Invalid height, set default to 0 cm");
        }

        if (weight > 0) {
            this.weight = weight;
        } else {
            this.weight = 0;
            System.out.println("Invalid weight, set default to 0 kg");
        }

        if (isValidBloodGroup(bloodGroup)) {
            this.bloodGroup = bloodGroup;
        } else {
            this.bloodGroup = "O";
            System.out.println("Invalid blood group, set default to O");
        }

        if (isValidPhoneNumber(phoneNumber)) {
            this.phoneNumber = phoneNumber;
        } else {
            this.phoneNumber = "0000000000";
            System.out.println("Invalid phone number, set default");
        }
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public int getBirthYear(){
        return this.birthYear;
    }
    public double getHeight(){
        return this.height;
    }
    public double getWeight(){
        return this.weight;
    }
    public String getBloodGroup(){
        return this.bloodGroup;
    }
    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("0\\d{9}");
    }

    private boolean isValidBloodGroup(String bloodGroup) {
        return bloodGroup != null &&
                (bloodGroup.equals("A") || bloodGroup.equals("B") || bloodGroup.equals("AB") || bloodGroup.equals("O"));
    }

    public int getAge(int currentYear){
        if(currentYear >= this.birthYear){
            return currentYear-this.birthYear;
        }else {
            return 0;
        }
    }

    public double getBMI() {
        if (height <= 0 || weight <= 0) {
            return 0.0;
        }

        double heightInMeter = height / 100.0;
        return weight / (heightInMeter * heightInMeter);
    }

    public void displayDetails(int currentYear) {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Height (cm): " + height);
        System.out.println("Weight (kg): " + weight);
        System.out.println("BMI: " + getBMI());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("-------------------------------------");
    }
}
