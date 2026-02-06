import java.util.Scanner;

public class PatientBilling {
    
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Variables Declaration
        String PatientName;
        String PatientID;
        String PatientAddress;
        String PatientNumber;
        double TreatmentCost;
        double AmountToBePaid;

        // Welcome Message
        System.out.println("##############################################");
        System.out.println("##############################################");
        System.out.println("###                                        ###");
        System.out.println("### WELCOME TO THE PATIENT BILLING SYSTEM! ###");
        System.out.println("###                                        ###");
        System.out.println("##############################################");
        System.out.println("##############################################");

        // Accepting data  from users 
        System.out.println("Enter Patient Name: ");
        PatientName = scanner.nextLine();

        System.out.println("Enter Patient ID: ");
        PatientID = scanner.nextLine();

        System.out.println("Enter Patient Address: ");
        PatientAddress = scanner.nextLine();

        System.out.println("Enter Patient Contact Number: ");
        PatientNumber = scanner.nextLine();

        System.out.println("Enter Treatment Cost: ");
        TreatmentCost = scanner.nextDouble();

        // Calculating Amount to be paid for discounts 
        // 30% discount on Treatment cost 

        if (TreatmentCost >= 1000){
            AmountToBePaid=TreatmentCost-(0.3*TreatmentCost);
        }
        // 20% discount on treatment cost
        else if  (TreatmentCost >= 500){
            AmountToBePaid=TreatmentCost-(0.20*TreatmentCost);
        }
        // 10% discount on treatment cost
        else if (TreatmentCost >= 200){
            AmountToBePaid=TreatmentCost-(0.10*TreatmentCost);
        }
        // No discount
        else {
            AmountToBePaid=TreatmentCost;
        }

        // Displaying the Patient Billing Information
        System.out.println("##############################################");
        System.out.println("############ PATIENT BILLING INFO ############");
        System.out.println("##############################################");
        System.out.println("Patient Name: " + PatientName);
        System.out.println("Patient ID: " + PatientID);
        System.out.println("Patient Address: " + PatientAddress);
        System.out.println("Patient Contact Number: " + PatientNumber);
        System.out.println("Treatment Cost: $" + TreatmentCost);
        System.out.println("Amount To Be Paid(Discount applied) $"+ AmountToBePaid);
        System.out.println("##############################################");


      
      scanner.close(); 

    }
}