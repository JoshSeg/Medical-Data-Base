public class Name {
    private String firstName;
    private String lastName;

    public Name(String last, String first){
        firstName = first;
        lastName = last;
    }

    public String toString(){return lastName + "," + firstName;}

    public String fullName(){
        String lastNameParts [] = lastName.split(" ");
        String tmpLastName ="";
        for (int i = 0; i<lastNameParts.length; i++){
            tmpLastName +=lastNameParts[i];
        }
        String fullName = tmpLastName + "," + firstName;
        return fullName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getFirstName(){
        return firstName;
    }




    public boolean match(Name other) {
        return (fullName().toLowerCase().equals(other.fullName().toLowerCase()));
    }

    public boolean isLessThan(Name other){
        return (fullName().toLowerCase().compareTo(other.fullName().toLowerCase()) < 0);
    }


}
