import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.text.DecimalFormat;

/**
 * Represents a policyholder with all necessary personal details and health metrics.
 * This class is used by the Policy class to encapsulate policyholder data.
 * Note: This class is package-private as it is contained within the same file as the main class.
 */
class Policyholder {
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus; // "smoker" or "non-smoker"
    private double height; // in inches
    private double weight; // in pounds

    /**
     * Default constructor for the Policyholder class.
     */
    public Policyholder() {
        this.firstName = "";
        this.lastName = "";
        this.age = 0;
        this.smokingStatus = "non-smoker";
        this.height = 0.0;
        this.weight = 0.0;
    }

    /**
     * Parameterized constructor for the Policyholder class.
     * @param firstName The policyholder's first name.
     * @param lastName The policyholder's last name.
     * @param age The policyholder's age.
     * @param smokingStatus The policyholder's smoking status ("smoker" or "non-smoker").
     * @param height The policyholder's height in inches.
     * @param weight The policyholder's weight in pounds.
     */
    public Policyholder(String firstName, String lastName, int age, String smokingStatus, double height, double weight) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    // --- Accessors (Getters) ---

    /**
     * Retrieves the policyholder's first name.
     * @return The first name as a String.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Retrieves the policyholder's last name.
     * @return The last name as a String.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Retrieves the policyholder's age.
     * @return The age as an int.
     */
    public int getAge() {
        return age;
    }

    /**
     * Retrieves the policyholder's smoking status.
     * @return The smoking status ("smoker" or "non-smoker") as a String.
     */
    public String getSmokingStatus() {
        return smokingStatus;
    }

    /**
     * Retrieves the policyholder's height in inches.
     * @return The height as a double.
     */
    public double getHeight() {
        return height;
    }

    /**
     * Retrieves the policyholder's weight in pounds.
     * @return The weight as a double.
     */
    public double getWeight() {
        return weight;
    }

    // --- Mutators (Setters) ---

    /**
     * Sets the policyholder's first name.
     * @param firstName The new first name.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Sets the policyholder's last name.
     * @param lastName The new last name.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the policyholder's age.
     * @param age The new age.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Sets the policyholder's smoking status.
     * @param smokingStatus The new smoking status ("smoker" or "non-smoker").
     */
    public void setSmokingStatus(String smokingStatus) {
        this.smokingStatus = smokingStatus;
    }

    /**
     * Sets the policyholder's height in inches.
     * @param height The new height.
     */
    public void setHeight(double height) {
        this.height = height;
    }

    /**
     * Sets the policyholder's weight in pounds.
     * @param weight The new weight.
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    // --- Calculation Method ---

    /**
     * Calculates the Body Mass Index (BMI) for the policyholder.
     * BMI is calculated using the standard formula: (Weight in pounds * 703) / (Height in inches * Height in inches).
     * @return The calculated BMI as a double.
     */
    public double calculateBMI() {
        // BMI formula: (weight * 703) / (height * height)
        return (weight * 703) / (height * height);
    }
}

/**
 * Represents an insurance policy, containing provider information and policyholder details.
 * This class includes methods to calculate the BMI and the final policy price.
 * Note: This class is package-private as it is contained within the same file as the main class.
 */
class Policy {
    // Class fields
    private int policyNumber;
    private String providerName;
    private Policyholder policyholder;

    // Base Policy Price
    private final double BASE_PRICE = 600.0;

    /**
     * Default constructor for the Policy class.
     */
    public Policy() {
        this.policyNumber = 0;
        this.providerName = "";
        this.policyholder = new Policyholder();
    }

    /**
     * Parameterized constructor for the Policy class.
     * @param policyNumber The unique identifier for the policy.
     * @param providerName The name of the insurance provider.
     * @param firstName The policyholder's first name.
     * @param lastName The policyholder's last name.
     * @param age The policyholder's age.
     * @param smokingStatus The policyholder's smoking status ("smoker" or "non-smoker").
     * @param height The policyholder's height in inches.
     * @param weight The policyholder's weight in pounds.
     */
    public Policy(int policyNumber, String providerName, String firstName, String lastName,
                  int age, String smokingStatus, double height, double weight) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        // Create a new Policyholder object using the passed-in details
        this.policyholder = new Policyholder(firstName, lastName, age, smokingStatus, height, weight);
    }

    // --- Accessors (Getters) with Javadoc (Step 1) ---

    /**
     * Retrieves the policy number.
     * @return The policy number as an int.
     */
    public int getPolicyNumber() {
        return policyNumber;
    }

    /**
     * Retrieves the provider's name.
     * @return The provider's name as a String.
     */
    public String getProviderName() {
        return providerName;
    }

    /**
     * Retrieves the policyholder's first name (delegated to Policyholder object).
     * @return The policyholder's first name as a String.
     */
    public String getPolicyholderFirstName() {
        return policyholder.getFirstName();
    }

    /**
     * Retrieves the policyholder's last name (delegated to Policyholder object).
     * @return The policyholder's last name as a String.
     */
    public String getPolicyholderLastName() {
        return policyholder.getLastName();
    }

    /**
     * Retrieves the policyholder's age (delegated to Policyholder object).
     * @return The policyholder's age as an int.
     */
    public int getPolicyholderAge() {
        return policyholder.getAge();
    }

    /**
     * Retrieves the policyholder's smoking status (delegated to Policyholder object).
     * @return The policyholder's smoking status as a String.
     */
    public String getPolicyholderSmokingStatus() {
        return policyholder.getSmokingStatus();
    }

    /**
     * Retrieves the policyholder's height in inches (delegated to Policyholder object).
     * @return The policyholder's height as a double.
     */
    public double getPolicyholderHeight() {
        return policyholder.getHeight();
    }

    /**
     * Retrieves the policyholder's weight in pounds (delegated to Policyholder object).
     * @return The policyholder's weight as a double.
     */
    public double getPolicyholderWeight() {
        return policyholder.getWeight();
    }
    
    // --- Mutators (Setters) with Javadoc (Step 1) ---

    /**
     * Sets the policy number.
     * @param policyNumber The new policy number.
     */
    public void setPolicyNumber(int policyNumber) {
        this.policyNumber = policyNumber;
    }

    /**
     * Sets the provider's name.
     * @param providerName The new provider name.
     */
    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }
    
    // --- Calculation Methods with Javadoc (Step 1) ---

    /**
     * Calculates the Body Mass Index (BMI) for the policyholder.
     * This calculation is delegated to the Policyholder object.
     * @return The calculated BMI as a double.
     */
    public double calculateBMI() {
        return policyholder.calculateBMI();
    }

    /**
     * Calculates the final policy price based on age, smoking status, and BMI.
     * The calculation starts with a base price of $600 and adds surcharges based on criteria:
     * 1. If age is over 50, $75 is added.
     * 2. If smoking status is "smoker", $100 is added.
     * 3. If BMI is over 35, a surcharge of (BMI - 35) * 20 is added.
     * @return The final calculated policy price as a double.
     */
    public double calculatePolicyPrice() {
        double price = BASE_PRICE;
        
        // Age Surcharge
        if (policyholder.getAge() > 50) {
            price += 75;
        }

        // Smoking Surcharge
        if (policyholder.getSmokingStatus().equalsIgnoreCase("smoker")) {
            price += 100;
        }

        // BMI Surcharge
        double bmi = calculateBMI();
        if (bmi > 35) {
            price += (bmi - 35) * 20;
        }

        return price;
    }

    /**
     * Returns a neatly formatted String representation of all policy and policyholder details.
     * @return A String containing all policy details, BMI, and final price.
     */
    public String toString() {
        // Formatter for BMI and Price
        DecimalFormat bmiFormat = new DecimalFormat("0.00");
        DecimalFormat priceFormat = new DecimalFormat("0.00");

        String output = "\nPolicy Number: " + getPolicyNumber() + 
                        "\nProvider Name: " + getProviderName() +
                        "\nPolicyholder's First Name: " + getPolicyholderFirstName() +
                        "\nPolicyholder's Last Name: " + getPolicyholderLastName() +
                        "\nPolicyholder's Age: " + getPolicyholderAge() +
                        "\nPolicyholder's Smoking Status (smoker/non-smoker): " + getPolicyholderSmokingStatus() +
                        "\nPolicyholder's Height: " + bmiFormat.format(getPolicyholderHeight()) + " inches" +
                        "\nPolicyholder's Weight: " + bmiFormat.format(getPolicyholderWeight()) + " pounds" +
                        "\nPolicyholder's BMI: " + bmiFormat.format(calculateBMI()) +
                        "\nPolicy Price: $" + priceFormat.format(calculatePolicyPrice());
        
        return output;
    }
}

/
 */
public class Project2Solution {
    public static void main(String[] args) {
        // A dynamic structure (ArrayList) to store the Policy objects (Step 2 Hint: Chapter 7)
        ArrayList<Policy> policies = new ArrayList<>();
        
        // Counters for the summary report (Step 4)
        int smokerCount = 0;
        int nonSmokerCount = 0;
        
        // The PolicyInformation.txt file must be in the same directory as this compiled code
        String filename = "PolicyInformation.txt";

        try {
            // Initialize File and Scanner to read PolicyInformation.txt (Step 2)
            File file = new File(filename);
            Scanner fileScanner = new Scanner(file);
            
            System.out.println("Reading policy information from " + filename + "...\n");

            // Loop while there is more data (more policies) in the file
            while (fileScanner.hasNext()) {
                
                // Read all policy details in the specified order (Step 2)
                int policyNumber = fileScanner.nextInt();       // Policy Number
                fileScanner.nextLine();                         // Consume the rest of the line (newline character)
                String providerName = fileScanner.nextLine();   // Provider Name
                String firstName = fileScanner.nextLine();      // First Name
                String lastName = fileScanner.nextLine();       // Last Name
                int age = fileScanner.nextInt();                // Age
                fileScanner.nextLine();                         // Consume the rest of the line
                String smokingStatus = fileScanner.nextLine();  // Smoking Status
                double height = fileScanner.nextDouble();       // Height
                double weight = fileScanner.nextDouble();       // Weight
                
                // Check if there is another line, and if so, consume the blank line 
                // separating records to ensure the next iteration starts at the policy number.
                if (fileScanner.hasNextLine()) {
                    fileScanner.nextLine(); 
                }

                // Create a new Policy object and add it to the ArrayList
                Policy policy = new Policy(policyNumber, providerName, firstName, lastName, 
                                           age, smokingStatus, height, weight);
                policies.add(policy);
            }

            fileScanner.close(); // Close the file scanner

            // --- Step 3: Display all policy information and update counters ---
            for (Policy policy : policies) {
                // Display policy details using the Policy's toString method
                System.out.println(policy.toString());
                
                // Update smoker/non-smoker counters while iterating (Step 4)
                if (policy.getPolicyholderSmokingStatus().equalsIgnoreCase("smoker")) {
                    smokerCount++;
                } else if (policy.getPolicyholderSmokingStatus().equalsIgnoreCase("non-smoker")) {
                    nonSmokerCount++;
                }
            }

            // --- Step 4: Display Smoker/Non-smoker counts summary ---
            System.out.println("\n----------------------------------------");
            System.out.println("The number of policies with a smoker is: " + smokerCount);
            System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
            System.out.println("----------------------------------------");


        } catch (FileNotFoundException e) {
            // Handle the case where the PolicyInformation.txt file is not found
            System.err.println("Error: The file " + filename + " was not found. Please ensure it is in the correct directory.");
        } catch (Exception e) {
            // Catch any other potential exceptions (like incorrect data format)
            System.err.println("An unexpected error occurred during file processing or data conversion: " + e.getMessage());
        }
    }
}
