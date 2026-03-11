import java.text.SimpleDateFormat;
import java.util.Date;

public class Prescription {
    private String prescriptionName;
    private Date dateOfIssue;
    private int Dosage;
    private String Prescriber;
    private static SimpleDateFormat dateMachine = new SimpleDateFormat("yyyy-MM-dd");

    public Prescription(String prescriptName, Date date, int dosage, String prescriber){
        prescriptionName = prescriptName;
        dateOfIssue = date;
        Dosage = dosage;
        Prescriber = prescriber;
    }

    public String getPrescriptionName(){return prescriptionName;}

    public Date getDateOfIssue(){return dateOfIssue;}

    public String getPrescriber(){return Prescriber;}

    //Makes prescription from a csv file
    public static Prescription makePrescription(String patientCSV){
        Prescription newPrescription = null;
        try {
            String[] prescriptionParts = patientCSV.split(",");
            String newPrescriptName = prescriptionParts[3];
            Date newDateOfIssue = dateMachine.parse(prescriptionParts[4]);
            int newDosage = Integer.parseInt(prescriptionParts[5]);
            String newPrescriber = prescriptionParts[6];
            newPrescription = new Prescription(newPrescriptName, newDateOfIssue, newDosage, newPrescriber);
        }
        catch(java.text.ParseException ex){
            return null;
        }
        return newPrescription;
    }

    public boolean match(Prescription other){
        if (getPrescriptionName().toLowerCase().equals(other.getPrescriptionName().toLowerCase())){
            return true;
        }
        return false;
    }

}
