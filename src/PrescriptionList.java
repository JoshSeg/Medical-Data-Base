import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PrescriptionList {
    private static boolean comesBefore(Prescription pr1, Prescription pr2){
        if (pr1 != null && pr2 != null) {
            return pr1.getDateOfIssue().before(pr2.getDateOfIssue());
        }
        else return false;
    }

    public PrescriptionList(){head = null;}

    public void add(Prescription pr){
        ListRecord newRecord = new ListRecord(pr);
        if (head == null){
            head = newRecord;
        }
        //Makes the prescription that you're adding the new head node. LIST IS FROM EARLIEST PRESCRIBED TO LATEST PRESCRIBED
        else if (PrescriptionList.comesBefore(newRecord.data, head.data)){
            newRecord.next = head;
            head = newRecord;
        }
        else {
            ListRecord pBefore = head;
            while (pBefore.next!= null && PrescriptionList.comesBefore(pBefore.next.data, newRecord.data)){
                pBefore = pBefore.next;
            }

            newRecord.next = pBefore.next;
            pBefore.next = newRecord;
        }
    }

    private ListRecord nextIterationRecord;
    public void init(){
        nextIterationRecord = head;
    }

    public Prescription next(){
        if (nextIterationRecord != null){
            ListRecord rec = nextIterationRecord;
            nextIterationRecord = nextIterationRecord.next;
            return rec.data;
        }
        else{
            return null;
        }
    }

    private class ListRecord {
        public Prescription data;
        public ListRecord next;
        public ListRecord(Prescription pr){data = pr; next = null;}
    }
    private ListRecord head;

    //Imports prescriptions from a csv file
    public static Boolean importPrescriptionsFromFile(String FileName, PatientList pList){
        boolean result = true;
        File file = new File(FileName);
        Scanner scanner = null;
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()){
                String csv = scanner.nextLine();
                Patient tmpPat = Patient.makePatient(csv);
                Prescription tmpPScript = Prescription.makePrescription(csv);
                if (tmpPScript != null) {
                    Patient actualPatient = pList.find(tmpPat.getIdentity());
                    actualPatient.getPrescriptionList().add(tmpPScript);
                }
            }
        } catch (FileNotFoundException e) {
            result = false;
        }
        return result;
    }

    public int getListCount(){
        ListRecord rec = head;
        int count = 0;
        while (rec != null){
            count++;
            rec = rec.next;
        }
        return count;
    }
}
