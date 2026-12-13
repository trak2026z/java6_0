public class Student {

    private String Name;
    private String LastName;
    private int Age;
    public String DataU;


    public String GetName() {return Name;}
    public String GetLastName() {return LastName;}
    public int GetAge() {return Age;}
    public String GetDataU() {return DataU;}

    public Student(String name,String lastName, int age, String dataU) {
        Name = name;
        LastName = lastName;
        Age = age;
        DataU = dataU;
    }


    public String ToString() {
        return  Name + " " + LastName + " " + Integer.toString(Age) + " " + DataU;//Tu była jedna spacja za dużo
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        data = str.split(" ");
        if(data.length != 4)
            return new Student("Parse Error","Parse Error", -1, "Parse Error");
        return new Student(data[0],data[1], Integer.parseInt(data[2]),data[3]);
    }
}