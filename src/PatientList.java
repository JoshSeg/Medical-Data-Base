import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.File;
import java.util.Scanner;
import java.io.IOException;

public class PatientList {

    //PatientList uses tree data structure
    private Tree patientTree;


    public PatientList() {patientTree = new Tree();}
    private int patientCount = 0;

    public int getPatientCount(){
        init();
        int count = 0;
        while(next() != null){
            count++;
        }
        return count;
    }

    public void add ( Patient pat){
        patientTree.add(pat);
    };

    //old code for when code was using array to store patients
   /* private Patient binary_Search( Patient [] array, PatientIdentity identity_to_find ) {
        int upper = patientCount-1;
        int lower = 0;
        int mid = 0;
        while (upper >= lower){
            mid = (upper + lower)/2;

            if (array[mid].getIdentity().match(identity_to_find)) {
                return array[mid];
            }
            if (array[mid].getIdentity().isLessThan(identity_to_find)){
                lower = mid+1;
            }
            else upper = mid-1;
        }
        return null;
    }

    //old code for when code was using array to store patients
*/
   /* private boolean add_ordered (Patient [] patientArray, Patient pat){
        if (patientCount < patientArray.length) {
            int current_index = patientCount;
            while (current_index > 0 && pat.getIdentity().isLessThan(patientArray[current_index-1].getIdentity())) {
                patientArray[current_index] = patientArray[current_index-1];

                current_index--;
            }
            patientArray[current_index] = pat;
            patientCount++;
            return true;
        }
        return false;
    }
*/

    // returns Patient matching the given identity, null if not found.
    public Patient find(PatientIdentity id) {
        return patientTree.find(id);
    }

    //Calls init method from within tree class
    public void init(){
        patientTree.init();
    }

    //Calls next method from within tree class
    public Patient next(){
        return patientTree.next();
    }

    //file writer methods
    public boolean saveToFile (String FileName){
        boolean result = true;
        File file = new File(FileName);
        FileWriter writer = null;
        try {
            writer = new FileWriter(file);
            init();
            Patient pat = null;
            while ((pat = next()) != null){
                writer.write(pat.toCSV() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            result = false;
        }
        return result;
    }

    public boolean importFromFile(String FileName){
        boolean result = true;
        File file = new File(FileName);
        Scanner scanner = null;
        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()){
                Patient tmpPat = Patient.makePatient(scanner.nextLine());
                if (tmpPat != null) {
                    add(tmpPat);
                }
            }
        } catch (FileNotFoundException e) {
            result = false;
        }
        return result;
    }
}
