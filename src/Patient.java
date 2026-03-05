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

    public String toCSV (){
       return(getLastName() + "," + getFirstName() + "," + dateMachine.format(getDateOfBirth()));

    }


    public static Patient makePatient(String patientCSV){
        Patient newPat = null;
        try {
            String[] patientParts = patientCSV.split(",");
                Name newName = new Name(patientParts[0], patientParts[1]);
                Date newDateOfBirth = dateMachine.parse(patientParts[2]);
                PatientIdentity newId = new PatientIdentity(newName, newDateOfBirth);
                newPat = new Patient(newId);
        }
        catch(java.text.ParseException ex){
            return null;
        }
        return newPat;
    }



}
