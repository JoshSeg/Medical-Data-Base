import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PatientIdentityTest {

    @org.junit.jupiter.api.Test
    void Match1() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008, 06, 15);
        Name nm2 = new Name("segura", "joshua");
        Date dateOfBirth2 = new Date(2008, 06, 15);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match2() {
        Name nm1 = new Name("ventura", "Jessica");
        Date dateOfBirth1 = new Date(2008,05,17 );
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2008,05,17 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match3() {
        Name nm1 = new Name("lopez", "Brook");
        Date dateOfBirth1 = new Date(1997,02,25 );
        Name nm2 = new Name("LoPez", "brOOk");
        Date dateOfBirth2 = new Date(1997,02,25 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match4() {
        Name nm1 = new Name("SeGURA", "Victor");
        Date dateOfBirth1 = new Date(1981,05,25 );
        Name nm2 = new Name("SEguRa", "viCtoR");
        Date dateOfBirth2 = new Date(1981,05,25 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match5() {
        Name nm1 = new Name("Pedro", "Carlos");
        Date dateOfBirth1 = new Date(1982,07,27 );
        Name nm2 = new Name("pedro", "carlos");
        Date dateOfBirth2 = new Date(1982,7,27 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match6() {
        Name nm1 = new Name("Gambino", "Childish");
        Date dateOfBirth1 = new Date(1996,7,8 );
        Name nm2 = new Name("gambinO", "childish");
        Date dateOfBirth2 = new Date(1996,07,8 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match7() {
        Name nm1 = new Name("Segura", "Benito");
        Date dateOfBirth1 = new Date(2031,7,15 );
        Name nm2 = new Name("segura", "benito");
        Date dateOfBirth2 = new Date(2031,07,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match8() {
        Name nm1 = new Name("segura", "Ellie");
        Date dateOfBirth1 = new Date(2023,1,20 );
        Name nm2 = new Name("Segura", "ellie");
        Date dateOfBirth2 = new Date(2023,01,20 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match9() {
        Name nm1 = new Name("Lamar", "Kendrick");
        Date dateOfBirth1 = new Date(1984,1,26 );
        Name nm2 = new Name("Lamar", "Kendrick");
        Date dateOfBirth2 = new Date(1984,01,26 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match10() {
        Name nm1 = new Name("Mimic", "Edwin");
        Date dateOfBirth1 = new Date(2024,12,1 );
        Name nm2 = new Name("Mimic", "edwin");
        Date dateOfBirth2 = new Date(2024,12,1 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match11() {
        Name nm1 = new Name("Pasadena", "California");
        Date dateOfBirth1 = new Date(1837,7,21 );
        Name nm2 = new Name("pasadena", "california");
        Date dateOfBirth2 = new Date(1837,07,21 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match12() {
        Name nm1 = new Name("Segura", "Jessica");
        Date dateOfBirth1 = new Date(2008,10,24 );
        Name nm2 = new Name("segura", "jessIca");
        Date dateOfBirth2 = new Date(2008,10,24 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match13() {
        Name nm1 = new Name("Lopez-Gomez", "hector");
        Date dateOfBirth1 = new Date(2002,10,24 );
        Name nm2 = new Name("lopez-Gomez", "Hector");
        Date dateOfBirth2 = new Date(2002,10,24 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match14() {
        Name nm1 = new Name("Kent", "William");
        Date dateOfBirth1 = new Date(1992,6,28 );
        Name nm2 = new Name("kent", "william");
        Date dateOfBirth2 = new Date(1992,06,28 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void Match15() {
        Name nm1 = new Name("Johnson", "tony");
        Date dateOfBirth1 = new Date(1997,4,2 );
        Name nm2 = new Name("johnson", "Tony");
        Date dateOfBirth2 = new Date(1997,04,2 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch1() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008, 06, 15);
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2008, 10, 24);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch2() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008,06,15 );
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2008,10,24 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch3() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008,6,15 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2004,7,18 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch4() {
        Name nm1 = new Name("Ventura", "Jessica");
        Date dateOfBirth1 = new Date(2008,10,24 );
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2001,3, 13);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch5() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008,6,15 );
        Name nm2 = new Name("Lopez", "Sam");
        Date dateOfBirth2 = new Date(2008,6,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch6() {
        Name nm1 = new Name("Johnson", "Susan");
        Date dateOfBirth1 = new Date(1983,2,19 );
        Name nm2 = new Name("Jones", "Tre");
        Date dateOfBirth2 = new Date(1996,6,7 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch7() {
        Name nm1 = new Name("Ball", "Lamelo");
        Date dateOfBirth1 = new Date(2000,12,21 );
        Name nm2 = new Name("Ball", "Lonzo");
        Date dateOfBirth2 = new Date(1998,9,28 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch8() {
        Name nm1 = new Name("Uchis", "Kali");
        Date dateOfBirth1 = new Date(1996,10,24 );
        Name nm2 = new Name("Ventura", "jessica");
        Date dateOfBirth2 = new Date(2008,10,24 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch9() {
        Name nm1 = new Name("Scott", "TRavis");
        Date dateOfBirth1 = new Date(1996,8,30 );
        Name nm2 = new Name("Crusadors", "Boston");
        Date dateOfBirth2 = new Date(2017,2,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch10() {
        Name nm1 = new Name("Bryant", "Kobe");
        Date dateOfBirth1 = new Date(1982,6,16 );
        Name nm2 = new Name("James", "LeBron");
        Date dateOfBirth2 = new Date(1984,12,30 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }
    @org.junit.jupiter.api.Test
    void notMatch11() {
        Name nm1 = new Name("Westbrook", "Russell");
        Date dateOfBirth1 = new Date(1982,12,4 );
        Name nm2 = new Name("White", "Coby");
        Date dateOfBirth2 = new Date(2002,7,19 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch12() {
        Name nm1 = new Name("A5", "Audi");
        Date dateOfBirth1 = new Date(2001,2,26 );
        Name nm2 = new Name("M3", "BMW");
        Date dateOfBirth2 = new Date(2024,1,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch13() {
        Name nm1 = new Name("Mendoza", "Carlos");
        Date dateOfBirth1 = new Date(2004,8,12 );
        Name nm2 = new Name("Mendoza", "Carlos");
        Date dateOfBirth2 = new Date(2004,8,11 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }

    @org.junit.jupiter.api.Test
    void notMatch14() {
        Name nm1 = new Name("James", "Smith");
        Date dateOfBirth1 = new Date(2001,12,14 );
        Name nm2 = new Name("James", "Dennis");
        Date dateOfBirth2 = new Date(2001,12,14 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }
    @org.junit.jupiter.api.Test
    void notMatch15() {
        Name nm1 = new Name("Charley", "Pedro");
        Date dateOfBirth1 = new Date(1973,12,17 );
        Name nm2 = new Name("Henson", "Pedro");
        Date dateOfBirth2 = new Date(1987,2, 6);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt1.match(pt2));
    }


    @org.junit.jupiter.api.Test
    void isLessThan1() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008, 06, 15);
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2008, 10, 24);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan2() {
        Name nm1 = new Name("Segura", "Jessica");
        Date dateOfBirth1 = new Date(2008,10,24 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2008,6,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan3() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008,06,15 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2010,06, 15);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan4() {
        Name nm1 = new Name("Tony", "Logan");
        Date dateOfBirth1 = new Date(1994,12,1 );
        Name nm2 = new Name("Zimmerman", "Tony");
        Date dateOfBirth2 = new Date(2007,12,5 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }
    @org.junit.jupiter.api.Test
    void isLessThan5() {
        Name nm1 = new Name("Kent", "Clark");
        Date dateOfBirth1 = new Date(1984,12,5 );
        Name nm2 = new Name("Kent", "Susan");
        Date dateOfBirth2 = new Date(1987,4,5 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan6() {
        Name nm1 = new Name("Lopez-Garcia", "Carlos");
        Date dateOfBirth1 = new Date(2005,6,18 );
        Name nm2 = new Name("Romez", "Carlos");
        Date dateOfBirth2 = new Date(2005,6, 18);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan7() {
        Name nm1 = new Name("James", "Lebron");
        Date dateOfBirth1 = new Date(1984,12,30 );
        Name nm2 = new Name("Mendoza", "Andrew");
        Date dateOfBirth2 = new Date(1982,12,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }
    @org.junit.jupiter.api.Test
    void isLessThan8() {
        Name nm1 = new Name("Schroder", "Dennis");
        Date dateOfBirth1 = new Date(1995,7,12 );
        Name nm2 = new Name("Smith", "James");
        Date dateOfBirth2 = new Date(1995,7,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan9() {
        Name nm1 = new Name("Charles", "James");
        Date dateOfBirth1 = new Date(1997,5,15 );
        Name nm2 = new Name("Lopez", "Brooke");
        Date dateOfBirth2 = new Date(1996,4,18 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan10() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008,6,15 );
        Name nm2 = new Name("Segura", "Victor");
        Date dateOfBirth2 = new Date(1981,5,25 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan11() {
        Name nm1 = new Name("Segura", "Brianna");
        Date dateOfBirth1 = new Date(2010,6,8 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2008,6,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan12() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008,6,15 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2008,10,24 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan13() {
        Name nm1 = new Name("Ventura", "Jessica");
        Date dateOfBirth1 = new Date(2008,10,24 );
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2010,5,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan14() {
        Name nm1 = new Name("Afton", "William");
        Date dateOfBirth1 = new Date(1972,12,4 );
        Name nm2 = new Name("Zimmerman", "Logan");
        Date dateOfBirth2 = new Date(1953,07,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan15() {
        Name nm1 = new Name("Lopez", "Marco");
        Date dateOfBirth1 = new Date(2015,7,18 );
        Name nm2 = new Name("Pascal", "Pedro");
        Date dateOfBirth2 = new Date(1997,2,28 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertTrue(pt1.isLessThan(pt2));
    }


    @org.junit.jupiter.api.Test
    void isNotLessThan1() {
        Name nm1 = new Name("Segura", "Joshua");
        Date dateOfBirth1 = new Date(2008, 06, 15);
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2008, 10, 24);
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan2() {
        Name nm1 = new Name("Andrew", "Kevin");
        Date dateOfBirth1 = new Date(2005,9, 17);
        Name nm2 = new Name("Bass", "Isaiah");
        Date dateOfBirth2 = new Date(2007,10,5 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan3() {
        Name nm1 = new Name("Lopez", "Hector");
        Date dateOfBirth1 = new Date(2000,12,5 );
        Name nm2 = new Name("Lopez", "Hector");
        Date dateOfBirth2 = new Date(2004,12,8 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan4() {
        Name nm1 = new Name("Scott", "Travis");
        Date dateOfBirth1 = new Date(2005,2,17 );
        Name nm2 = new Name("Zimmerman", "Andrew");
        Date dateOfBirth2 = new Date(2005,6,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan5() {
        Name nm1 = new Name("Shortcake", "Strawberry");
        Date dateOfBirth1 = new Date(1962,12,6 );
        Name nm2 = new Name("Universe", "Steven");
        Date dateOfBirth2 = new Date(2003,6,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan6() {
        Name nm1 = new Name("Alveranga", "Edward");
        Date dateOfBirth1 = new Date(2009,6,12 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2008,6,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan7() {
        Name nm1 = new Name("Joshi", "Gargi");
        Date dateOfBirth1 = new Date(1979,2,10 );
        Name nm2 = new Name("Segura", "Victor");
        Date dateOfBirth2 = new Date(1981,5,25 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan8() {
        Name nm1 = new Name("Bryant", "Barnes");
        Date dateOfBirth1 = new Date(2001,6,8 );
        Name nm2 = new Name("James", "Dennis");
        Date dateOfBirth2 = new Date(2000,2,6 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan9() {
        Name nm1 = new Name("Romez", "Charles");
        Date dateOfBirth1 = new Date(1998,12,18 );
        Name nm2 = new Name("Tony", "Andrew");
        Date dateOfBirth2 = new Date(1994,5,25 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan10() {
        Name nm1 = new Name("Jackson", "Andrew");
        Date dateOfBirth1 = new Date(1789,2,26 );
        Name nm2 = new Name("Smith", "James");
        Date dateOfBirth2 = new Date(2008,7,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan11() {
        Name nm1 = new Name("Lopez", "Jackson");
        Date dateOfBirth1 = new Date(2009,9,12 );
        Name nm2 = new Name("Lopez", "Jackson");
        Date dateOfBirth2 = new Date(2010,9,12 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan12() {
        Name nm1 = new Name("Buble", "Michael");
        Date dateOfBirth1 = new Date(1993,11,26 );
        Name nm2 = new Name("Buble", "Zander");
        Date dateOfBirth2 = new Date(2001,12,16 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan13() {
        Name nm1 = new Name("Lewis", "Zander");
        Date dateOfBirth1 = new Date(2008,5,31 );
        Name nm2 = new Name("Segura", "Joshua");
        Date dateOfBirth2 = new Date(2008,6,15 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan14() {
        Name nm1 = new Name("Bass", "Isaiah");
        Date dateOfBirth1 = new Date(2007,10,5 );
        Name nm2 = new Name("Lewis", "Zander");
        Date dateOfBirth2 = new Date(2008,5,31 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan15() {
        Name nm1 = new Name("Segura", "Brianna");
        Date dateOfBirth1 = new Date(2010,6,8 );
        Name nm2 = new Name("Ventura", "Jessica");
        Date dateOfBirth2 = new Date(2008,10,24 );
        PatientIdentity pt1 = new PatientIdentity(nm1, dateOfBirth1);
        PatientIdentity pt2 = new PatientIdentity(nm2, dateOfBirth2);
        assertFalse(pt2.isLessThan(pt1));
    }
}