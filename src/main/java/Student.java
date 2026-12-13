import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Student {

    private final String albumNumber;
    private final String Name;
    private final String LastName;
    private final int Age;
    private final String DataU;

    public String getAlbumNumber() {return albumNumber;}
    public String GetName() {return Name;}
    public String GetLastName() {return LastName;}
    public int GetAge() {return Age;}
    public String GetDataU() {return DataU;}

    public Student(String albumNumber, String name, String lastName, int age, String dataU) {
        validateAlbumNumber(albumNumber);
        validateName(name, "Imię");
        validateName(lastName, "Nazwisko");
        validateAge(age);
        validateBirthDate(dataU);
        this.albumNumber = albumNumber;
        Name = name;
        LastName = lastName;
        Age = age;
        DataU = dataU;
    }

    public static void validateAlbumNumber(String albumNumber) {
        if (albumNumber == null || !albumNumber.matches("[0-9]+")) {
            throw new IllegalArgumentException("Numer albumu musi składać się z cyfr.");
        }
    }

    public static void validateName(String name, String field) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(field + " nie może być puste.");
        }
        if (!name.matches("\\S+")) {
            throw new IllegalArgumentException(field + " nie może zawierać spacji.");
        }
    }

    public static void validateAge(int age) {
        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Wiek musi należeć do przedziału 16–100.");
        }
    }

    public static void validateBirthDate(String date) {
        if (date == null || !date.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
            throw new IllegalArgumentException("Data urodzenia musi mieć format YYYY-MM-DD.");
        }
        try {
            if (LocalDate.parse(date).getYear() == 0) {
                throw new IllegalArgumentException("Rok urodzenia musi być większy od zera.");
            }
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data urodzenia nie istnieje w kalendarzu.", e);
        }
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
