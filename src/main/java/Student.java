public class Student {

    private final String albumNumber;
    private String Name;
    private String LastName;
    private int Age;
    public String DataU;

    public String getAlbumNumber() {return albumNumber;}
    public String GetName() {return Name;}
    public String GetLastName() {return LastName;}
    public int GetAge() {return Age;}
    public String GetDataU() {return DataU;}

    public Student(String albumNumber, String name, String lastName, int age, String dataU) {
        if (albumNumber == null || !albumNumber.matches("[0-9]+")) {
            throw new IllegalArgumentException("Numer albumu musi składać się z cyfr.");
        }
        this.albumNumber = albumNumber;
        Name = name;
        LastName = lastName;
        Age = age;
        DataU = dataU;
    }

    public String ToString() {
        return albumNumber + " " + Name + " " + LastName + " " + Age + " " + DataU;
    }

    public static Student Parse(String str) {
        String[] data = str.trim().split("\\s+");
        if (data.length != 5) {
            throw new IllegalArgumentException("Niepoprawny format rekordu studenta.");
        }
        return new Student(data[0], data[1], data[2], Integer.parseInt(data[3]), data[4]);
    }
}
