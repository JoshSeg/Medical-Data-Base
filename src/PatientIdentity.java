import java.util.Date;
public class PatientIdentity {
    private Name name = null;
    private Date dateOfBirth = null;

    public Name getName() {return name;}
    public Date getDateOfBirth() {return dateOfBirth;}

    public PatientIdentity(Name nm, Date dob){
        name = nm;
        dateOfBirth = dob;
    }

    public String toString(){return "name: " + name.toString() + " dob: " +dateOfBirth.toString();}

    public boolean match(PatientIdentity other){
        //Matches date of birth first. Then names if date of birth matches.
        if (dateOfBirth.equals(other.getDateOfBirth())){
            return(name.match(other.getName()));
        }
        else
            return false;
    }

    public boolean isLessThan(PatientIdentity other) {
        if (name.isLessThan(other.getName())){
            return true;
        }
        else if
            (other.getName().isLessThan(name)){
            return false;
        }
        else
            //if names match then check for date of birth
            return (dateOfBirth.before(other.getDateOfBirth()));
    }
}
