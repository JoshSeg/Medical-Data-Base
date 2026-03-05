import static org.junit.jupiter.api.Assertions.*;

class NameTest {

    @org.junit.jupiter.api.Test
    void match1() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name("segura", "joshua");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match2() {
        Name nm1 = new Name("ventura", "jessica");
        Name nm2 = new Name("Ventura", "Jessica");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match3() {
        Name nm1 = new Name("Gerald", "Thomas");
        Name nm2 = new Name("gerald", "thomas");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match4() {
        Name nm1 = new Name("Johnson", "michael");
        Name nm2 = new Name("johnson", "Michael");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match5() {
        Name nm1 = new Name("bryant", "kobe");
        Name nm2 = new Name("BRYANT", "KOBE");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match6() {
        Name nm1 = new Name("SegURA", "JOshuA");
        Name nm2 = new Name("sEGUra", "joShUa");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match7() {
        Name nm1 = new Name("SEGURA", "JOsHuA");
        Name nm2 = new Name("sEgUrA", "JoshUa");
        assertTrue(nm1.match(nm2));
    }
    @org.junit.jupiter.api.Test
    void match8() {
        Name nm1 = new Name("SEGURA", "JOsHuA");
        Name nm2 = new Name("sEgUrA", "JoshUa");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match9() {
        Name nm1 = new Name("Curry", "Stephen");
        Name nm2 = new Name("curry", "stephen");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match10() {
        Name nm1 = new Name("O'Neal", "Shaquille");
        Name nm2 = new Name("o'Neal", "shaquille");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match11() {
        Name nm1 = new Name("Jordan", "Michael");
        Name nm2 = new Name("joRdaN", "michAEL");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match12() {
        Name nm1 = new Name("Cat", "Pusheen");
        Name nm2 = new Name("cat", "pusheen");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match13() {
        Name nm1 = new Name("Shuman", "Trevor");
        Name nm2 = new Name("shuman", "trEvoR");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match14() {
        Name nm1 = new Name("Segura", "Benito");
        Name nm2 = new Name("Segura", "benito");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void match15() {
        Name nm1 = new Name("Segura", "ashley");
        Name nm2 = new Name("segura", "Ashley");
        assertTrue(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch1() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name("Susan", "Jackie");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch2() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name("Ventura", "Jessica");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch3() {
        Name nm1 = new Name("Ventura", "Jessica");
        Name nm2 = new Name("Segura", "Joshua");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch4() {
        Name nm1 = new Name("Johnson", "Connor");
        Name nm2 = new Name("Susan", "James");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch5() {
        Name nm1 = new Name("Cola", "Pepsi");
        Name nm2 = new Name("Cola", "Coke");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch6() {
        Name nm1 = new Name("Kevin", "juniper");
        Name nm2 = new Name("holmgren", "Chet");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch7() {
        Name nm1 = new Name("Love", "Bob");
        Name nm2 = new Name("Love", "Kevin");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch8() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name("Segura", "Jessica");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch9() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name("Susan", "Joshua");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch10() {
        Name nm1 = new Name("Reeves", "Michael");
        Name nm2 = new Name("James", "Lebron");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch11() {
        Name nm1 = new Name("Gasol", "Pau");
        Name nm2 = new Name("Gasol", "Marc");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch12() {
        Name nm1 = new Name("Sanchez", "Juan");
        Name nm2 = new Name("Lopez", "Juan");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch13() {
        Name nm1 = new Name("Sanchez-Gomez", "Pedro");
        Name nm2 = new Name("Sanchez-Garcia", "Pedro");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch14() {
        Name nm1 = new Name("Wade", "Dwayne");
        Name nm2 = new Name("Wade", "Dwyane");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void notmatch15() {
        Name nm1 = new Name("Storm", "Jackson");
        Name nm2 = new Name("McQueen", "Lightning");
        assertFalse(nm1.match(nm2));
    }

    @org.junit.jupiter.api.Test
    void isLessThan1() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name ("Johnson", "Sally");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan2() {
        Name nm1 = new Name("Seguro", "Paul");
        Name nm2 = new Name ("Segura", "Joshua");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan3() {
        Name nm1 = new Name("Newman", "Nico");
        Name nm2 = new Name ("Alverez", "Edward");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan4() {
        Name nm1 = new Name("Ventura", "Jessica");
        Name nm2 = new Name ("Segura", "Joshua");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan5() {
        Name nm1 = new Name("Herro", "Tyler");
        Name nm2 = new Name ("Bryant", "Kobe");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan6() {
        Name nm1 = new Name("Gomez", "Charles");
        Name nm2 = new Name ("Francesco", "Berdi");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan7() {
        Name nm1 = new Name("Segura", "Benito");
        Name nm2 = new Name ("Segura", "Ashley");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan8() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name ("Mendoza", "Joshua");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan9() {
        Name nm1 = new Name("Zimmerman", "Christian");
        Name nm2 = new Name ("Zimmerman", "Alex");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan10() {
        Name nm1 = new Name("White", "Coby");
        Name nm2 = new Name ("Dosumo", "Ayo");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan11() {
        Name nm1 = new Name("Smith", "Peter");
        Name nm2 = new Name ("sanchez", "carlos");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan12() {
        Name nm1 = new Name("Amada", "Liam");
        Name nm2 = new Name ("Aaron", "Kent");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan13() {
        Name nm1 = new Name("Rogers", "steve");
        Name nm2 = new Name ("kent", "Jennifer");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan14() {
        Name nm1 = new Name("Chevelle", "Chevy");
        Name nm2 = new Name ("Carrera", "Porsche");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isLessThan15() {
        Name nm1 = new Name("Zimmerman", "Antonio");
        Name nm2 = new Name ("Edwards", "Anthony");
        assertTrue(nm2.isLessThan(nm1));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan1() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name ("Johnson", "Sally");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan2() {
        Name nm1 = new Name("Edwards", "Anthony");
        Name nm2 = new Name ("Black", "Anthony");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan3() {
        Name nm1 = new Name("Susan", "Jackie");
        Name nm2 = new Name ("Smith", "Carl");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan4() {
        Name nm1 = new Name("Wrldd", "Juice");
        Name nm2 = new Name ("Redd", "Trippie");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan5() {
        Name nm1 = new Name("Segura", "Joshua");
        Name nm2 = new Name ("Segura", "Brianna");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan6() {
        Name nm1 = new Name("Messi", "Leo");
        Name nm2 = new Name ("Lopez", "Victor");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan7() {
        Name nm1 = new Name("garcia", "Steven");
        Name nm2 = new Name ("garcia", "adam");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan8() {
        Name nm1 = new Name("Carti", "Playboi");
        Name nm2 = new Name ("Bunny", "Bad");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan9() {
        Name nm1 = new Name("Impala", "Tame");
        Name nm2 = new Name ("Barnes", "Bryant");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan10() {
        Name nm1 = new Name("Urech", "Steven");
        Name nm2 = new Name ("Eilish", "Billie");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan11() {
        Name nm1 = new Name("Jordan", "Michael");
        Name nm2 = new Name ("jackson", "michael");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan12() {
        Name nm1 = new Name("Scott", "Travis");
        Name nm2 = new Name ("Hutt", "Ryan");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan13() {
        Name nm1 = new Name("Ventura", "Jessica");
        Name nm2 = new Name ("Segura", "Joshua");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan14() {
        Name nm1 = new Name("Garcia-Sanchez", "Hector");
        Name nm2 = new Name ("Garcia-Gomez", "Hector");
        assertFalse(nm1.isLessThan(nm2));
    }

    @org.junit.jupiter.api.Test
    void isNotLessThan15() {
        Name nm1 = new Name("Segura", "joshua");
        Name nm2 = new Name ("segura", "Jessica");
        assertFalse(nm1.isLessThan(nm2));
    }
}