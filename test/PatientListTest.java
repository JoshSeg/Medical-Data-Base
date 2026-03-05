import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PatientListTest {

    @Test
    void add1() {
        Name nm1 = new Name("Segura","Joshua");
        Date dob1 = new Date(2008, 06, 15);
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Ventura", "Jessica");
        Date dob2 = new Date(2008, 10, 24);
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        assertTrue(list1.getPatientCount() == 2);
    }

    @Test
    void add2() {
        Name nm1 = new Name("Ventura","Jessica");
        Date dob1 = new Date(2008,10,24 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Joshua");
        Date dob2 = new Date(2008,6,15 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        assertTrue(list1.getPatientCount() == 2);
    }

    @Test
    void add3() {
        Name nm1 = new Name("Segura","Victor");
        Date dob1 = new Date(1981,5,25 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Joshi", "Gargi");
        Date dob2 = new Date(1979,2,10 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        assertTrue(list1.getPatientCount() == 2);
    }

    @Test
    void add4() {
        Name nm1 = new Name("Segura","Joshua");
        Date dob1 = new Date(2008,6,15 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Ventura", "Jessica");
        Date dob2 = new Date(2008,10,24 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        Name nm3 = new Name("Segura Jr","Joshua");
        Date dob3 = new Date(2028,8,20 );
        PatientIdentity id3 = new PatientIdentity(nm3, dob3);
        Patient p3 = new Patient(id3);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.add(p3);
        assertTrue(list1.getPatientCount() == 3);
    }

    @Test
    void add5() {
        Name nm1 = new Name("Segura","Jessica");
        Date dob1 = new Date(2008,10,24 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Joshua");
        Date dob2 = new Date(2008,6,15 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        Name nm3 = new Name("Segura Jr","Joshua");
        Date dob3 = new Date(2028,8,20 );
        PatientIdentity id3 = new PatientIdentity(nm3, dob3);
        Patient p3 = new Patient(id3);
        Name nm4 = new Name("Segura","Ashley");
        Date dob4 = new Date(2029,4,15 );
        PatientIdentity id4 = new PatientIdentity(nm4, dob4);
        Patient p4 = new Patient(id4);
        Name nm5 = new Name("Segura","Benito");
        Date dob5 = new Date(2030,3,29 );
        PatientIdentity id5 = new PatientIdentity(nm5, dob5);
        Patient p5 = new Patient(id5);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.add(p3);
        list1.add(p4);
        list1.add(p5);
        assertTrue(list1.getPatientCount() == 5);
    }


    @Test
    void find1() {
        Name nm1 = new Name("Ventura","Jessica");
        Date dob1 = new Date(2008, 10, 24);
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Joshua");
        Date dob2 = new Date(2008, 6, 15);
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        Patient patFound = list1.find(id1);
        assertTrue( patFound.getIdentity().match(id1) );
        Patient patFound2 = list1.find(id2);
        assertTrue(patFound2.getIdentity().match(id2));

    }

    @Test
    void find2() {
        Name nm1 = new Name("Segura","Benito");
        Date dob1 = new Date(2030,3,29 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura Jr", "Joshua");
        Date dob2 = new Date(2028,8,20 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        Patient patFound = list1.find(id1);
        assertTrue( patFound.getIdentity().match(id1) );
        Patient patFound2 = list1.find(id2);
        assertTrue(patFound2.getIdentity().match(id2));
    }

    @Test
    void find3() {
        Name nm1 = new Name("Bass","Isaiah");
        Date dob1 = new Date(2007,10,5 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Lewis", "Zander");
        Date dob2 = new Date(2008,5,31 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        Patient patFound = list1.find(id1);
        assertTrue( patFound.getIdentity().match(id1) );
        Patient patFound2 = list1.find(id2);
        assertTrue(patFound2.getIdentity().match(id2));
    }

    @Test
    void find4() {
        Name nm1 = new Name("Yancer","Owen");
        Date dob1 = new Date(2008,2,8 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Bass", "Isaiah");
        Date dob2 = new Date(2007,10,5 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        Patient patFound = list1.find(id1);
        assertTrue( patFound.getIdentity().match(id1) );
        Patient patFound2 = list1.find(id2);
        assertTrue(patFound2.getIdentity().match(id2));
    }

    @Test
    void find5() {
        Name nm1 = new Name("Segura","Brianna");
        Date dob1 = new Date(2010,6,8 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Ellie");
        Date dob2 = new Date(2023,1,20 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        Patient patFound = list1.find(id1);
        assertTrue( patFound.getIdentity().match(id1) );
        Patient patFound2 = list1.find(id2);
        assertTrue(patFound2.getIdentity().match(id2));
    }

    @Test
    void next1() {
        Name nm1 = new Name("Segura","Joshua");
        Date dob1 = new Date(2008, 06, 15);
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Ventura", "Jessica");
        Date dob2 = new Date(2008, 10, 24);
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.init();
        Patient pIter1 = list1.next();
        assertTrue(pIter1.getIdentity().match(p1.getIdentity()));
        Patient pIter2 =list1.next();
        assertTrue(pIter2.getIdentity().match(p2.getIdentity()));
        assertTrue(list1.next() == null);
    }

    @Test
    void next2() {
        Name nm1 = new Name("Ventura","Jessica");
        Date dob1 = new Date(2008,10,24 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Joshua");
        Date dob2 = new Date(2008,6,15 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.init();
        Patient pIter1 = list1.next();
        assertTrue(pIter1.getIdentity().match(p2.getIdentity()));
        Patient pIter2 =list1.next();
        assertTrue(pIter2.getIdentity().match(p1.getIdentity()));
        assertTrue(list1.next() == null);
    }

    @Test
    void next3() {
        Name nm1 = new Name("Bass","Isaiah");
        Date dob1 = new Date(2007,10,5 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Joshua");
        Date dob2 = new Date(2008,6 ,15 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.init();
        Patient pIter1 = list1.next();
        assertTrue(pIter1.getIdentity().match(p1.getIdentity()));
        Patient pIter2 =list1.next();
        assertTrue(pIter2.getIdentity().match(p2.getIdentity()));
        assertTrue(list1.next() == null);
    }

    @Test
    void next4() {
        Name nm1 = new Name("Segura","Joshua");
        Date dob1 = new Date(2008,6,15 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Bass", "Isaiah");
        Date dob2 = new Date(2007,10 ,5 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.init();
        Patient pIter1 = list1.next();
        assertTrue(pIter1.getIdentity().match(p2.getIdentity()));
        Patient pIter2 =list1.next();
        assertTrue(pIter2.getIdentity().match(p1.getIdentity()));
        assertTrue(list1.next() == null);
    }

    @Test
    void next5() {
        Name nm1 = new Name("Segura","Jessica");
        Date dob1 = new Date(2008,10,24 );
        PatientIdentity id1 = new PatientIdentity(nm1, dob1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Joshua");
        Date dob2 = new Date(2008,6,15 );
        PatientIdentity id2 = new PatientIdentity(nm2, dob2);
        Patient p2 = new Patient(id2);
        Name nm3 = new Name("Segura Jr","Joshua");
        Date dob3 = new Date(2028,8,20 );
        PatientIdentity id3 = new PatientIdentity(nm3, dob3);
        Patient p3 = new Patient(id3);
        Name nm4 = new Name("Segura","Ashley");
        Date dob4 = new Date(2029,4,15 );
        PatientIdentity id4 = new PatientIdentity(nm4, dob4);
        Patient p4 = new Patient(id4);
        Name nm5 = new Name("Segura","Benito");
        Date dob5 = new Date(2030,3,29 );
        PatientIdentity id5 = new PatientIdentity(nm5, dob5);
        Patient p5 = new Patient(id5);
        PatientList list1 = new PatientList();
        list1.add(p1);
        list1.add(p2);
        list1.add(p3);
        list1.add(p4);
        list1.add(p5);
        list1.init();
        Patient pIter1 = list1.next();
        assertTrue(pIter1.getIdentity().match(p4.getIdentity()));
        Patient pIter2 =list1.next();
        assertTrue(pIter2.getIdentity().match(p5.getIdentity()));
        Patient pIter3 = list1.next();
        assertTrue(pIter3.getIdentity().match(p1.getIdentity()));
        Patient pIter4 = list1.next();
        assertTrue(pIter4.getIdentity().match(p2.getIdentity()));
        Patient pIter5 = list1.next();
        assertTrue(pIter5.getIdentity().match(p3.getIdentity()));
        assertTrue(list1.next() == null);
    }

    @Test
    void importFromFile() {
        PatientList plist = new PatientList();
        plist.importFromFile("patients1000.csv");
        int count = plist.getPatientCount();
        assertTrue(count == 1000);
    }

    @Test
    void saveToFile() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dOB1 = new Date(2008, 06, 15);
        PatientIdentity id1 = new PatientIdentity(nm1, dOB1);
        Patient p1 = new Patient(id1);
        Name nm2 = new Name("Segura", "Jessica");
        Date dOB2 = new Date(2008, 10, 24);
        PatientIdentity id2 = new PatientIdentity(nm2, dOB2);
        Patient p2 = new Patient(id2);
        Name nm3 = new Name("Segura Jr", "Joshua");
        Date dOB3 = new Date(2028, 8, 20);
        PatientIdentity id3 = new PatientIdentity(nm3, dOB3);
        Patient p3 = new Patient(id3);
        Name nm4 = new Name("Segura","Ashley");
        Date dob4 = new Date(2029,4,15 );
        PatientIdentity id4 = new PatientIdentity(nm4, dob4);
        Patient p4 = new Patient(id4);
        Name nm5 = new Name("Segura","Benito");
        Date dob5 = new Date(2030,3,29 );
        PatientIdentity id5 = new PatientIdentity(nm5, dob5);
        Patient p5 = new Patient(id5);
        PatientList plist = new PatientList();
        plist.add(p1);
        plist.add(p2);
        plist.add(p3);
        plist.add(p4);
        plist.add(p5);
        plist.saveToFile("saveToFile.csv");
        PatientList plist2 = new PatientList();
        plist2.importFromFile("saveToFile.csv");
        int count1 = plist.getPatientCount();
        int count2 = plist2.getPatientCount();
        assertTrue(count1 == count2);
    }
}