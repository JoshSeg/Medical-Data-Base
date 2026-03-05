import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PrescriptionListTest {

    @Test
    void add() {
        Date pScriptDate1 = new Date(2025, 5, 7);
        Prescription pScript1 = new Prescription("testPrescription1", pScriptDate1, 10, "testPrescriber1");
        Date pScriptDate2 = new Date(2024, 10, 28);
        Prescription pScript2 = new Prescription("testPRescription2", pScriptDate2, 20, "testPrescriber2");
        Date pScriptDate3 = new Date(2025, 5, 12);
        Prescription pScript3 = new Prescription("testPrescription3", pScriptDate3, 10, "testPrescriber3");
        Date pScriptDate4 = new Date(2025, 5, 10);
        Prescription pScript4 = new Prescription("testPrescription4", pScriptDate4, 15, "testPrescriber4");
        PrescriptionList pScriptList = new PrescriptionList();
        pScriptList.add(pScript1);
        pScriptList.add(pScript2);
        pScriptList.add(pScript3);
        pScriptList.add(pScript4);
        int prescriptionCount = pScriptList.getListCount();
        assertTrue(prescriptionCount == 4);
    }

    @Test
    void next() throws java.text.ParseException{
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date pScriptDate1 = sdf.parse("2025-05-07");
        Prescription pScript1 = new Prescription("testPrescription1", pScriptDate1, 10, "testPrescriber1");
        Date pScriptDate2 = sdf.parse("2024-10-28");
        Prescription pScript2 = new Prescription("testPrescription2", pScriptDate2, 20, "testPrescriber2");
        Date pScriptDate3 = sdf.parse("2025-05-12");
        Prescription pScript3 = new Prescription("testPrescription3", pScriptDate3, 10, "testPrescriber3");
        Date pScriptDate4 = sdf.parse("2025-05-10");
        Prescription pScript4 = new Prescription("testPrescription4", pScriptDate4, 15, "testPrescriber4");
        PrescriptionList pScriptList = new PrescriptionList();
        pScriptList.add(pScript1);
        pScriptList.add(pScript2);
        pScriptList.add(pScript3);
        pScriptList.add(pScript4);
        pScriptList.init();
        Prescription pIter1 = pScriptList.next();
        assertTrue(pIter1.match(pScript2));
        Prescription pIter2 = pScriptList.next();
        assertTrue(pIter2.match(pScript1));
        Prescription pIter3 = pScriptList.next();
        assertTrue(pIter3.match(pScript4));
        Prescription pIter4 = pScriptList.next();
        assertTrue(pIter4.match(pScript3));
        assertTrue(pScriptList.next() == null);
    }

    @Test
    void importPrescriptionsFromFile() throws java.text.ParseException{
        PatientList pList = new PatientList();
        pList.importFromFile("patients1000.csv");
        PrescriptionList.importPrescriptionsFromFile("prescriptions1000.csv", pList);
        Name nm1 = new Name("Smith", "Maria");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dOB1 = sdf.parse("1953-06-16");
        PatientIdentity id1 = new PatientIdentity(nm1, dOB1);
        Patient MariaSmith = pList.find(id1);
        assertTrue (MariaSmith.getPrescriptionList().getListCount() == 3);

    }
}