import java.text.SimpleDateFormat;
import java.util.Date;

public class Patient {

    private static SimpleDateFormat dateMachine = new SimpleDateFormat("yyyy-MM-dd");
    private PatientIdentity identity = null;
    private PrescriptionList prescriptions = null;

    public Patient(PatientIdentity id){
        identity = id;
        prescriptions = new PrescriptionList();
    }

    public String toString(){return "Identity: " + identity;}

    public PatientIdentity getIdentity(){return identity;}

    public PrescriptionList getPrescriptionList(){
        return prescriptions;
    }

    public String getLastName(){
        return identity.getName().getLastName();
    }

    public String getFirstName(){return identity.getName().getFirstName();}

    public Date getDateOfBirth(){
        return identity.getDateOfBirth();
    }

    //Creates a string to write to a file. DOES NOT WRITE DIRECTLY TO FILE VIA THIS METHOD
    public String toCSV (){
       return(getLastName() + "," + getFirstName() + "," + dateMachine.format(getDateOfBirth()));
    }


    //Creates a new patient after downloading a csv file with a list of patients to add
    public static Patient makePatient(String patientCSV){
        Patient newPat = null;
        try {
            String[] patientParts = patientCSV.split(",");
            //returns null because line does not have enough information to create a new patient
            if (patientParts.length < 3){
                return null;
            }
            else {
                Name newName = new Name(patientParts[0], patientParts[1]);
                Date newDateOfBirth = dateMachine.parse(patientParts[2]);
                PatientIdentity newId = new PatientIdentity(newName, newDateOfBirth);
                newPat = new Patient(newId);
            }
        }
        catch(java.text.ParseException ex){
            return null;
        }
        return newPat;
    }



}
