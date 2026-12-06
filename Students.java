

public class Students{
    String firstName;
    String lastName;
    String middleName;
    int Age;

    public void Introduce(){
        System.out.println(firstName+" "+middleName+" "+lastName);
    }


    public static void main(String[] args){
            Students student = new Students();
            student.firstName = "jhomar john";
            student.middleName ="roda";
            student.lastName =" picar";

            student.Introduce();

    }
}