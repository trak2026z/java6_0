import java.io.IOException;
import java.math.BigInteger;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean shouldContinue = true;

        while (shouldContinue) {
            System.out.println("Opcje:");
            System.out.println("Aby dodać studenta wpisz 1.");
            System.out.println("Aby wypisać wszystkich studentów wpisz 2.");
            System.out.println("3. Wyszukaj studenta po numerze albumu");
            System.out.println("4. Usuń studenta");
            System.out.println("5. Zaktualizuj dane studenta");
            System.out.println("6. Wyświetl posortowaną listę studentów");
            System.out.println("7. Filtruj studentów");
            System.out.println("8. Generuj raport");
            System.out.println("Aby wyjść wpisz 0.");

            if (!scanner.hasNextLine()) break;
            try {
                int userChoice = Integer.parseInt(scanner.nextLine().trim());
                switch (userChoice) {
                    case 1:
                        case1(scanner);
                        break;
                    case 2:
                        case2();
                        System.out.println("Wypisano wszystkich studentów, powrót do menu\n");
                        break;
                    case 3:
                        case3(scanner);
                        break;
                    case 4:
                        case4(scanner);
                        break;
                    case 5:
                        case5(scanner);
                        break;
                    case 6:
                        case6(scanner);
                        break;
                    case 7:
                        case7(scanner);
                        break;
                    case 8:
                        case8();
                        break;
                    case 0:
                        System.out.println("Żegnaj!");
                        shouldContinue = false;
                        break;
                    default:
                        System.out.println("Wybierz opcję od 0 do 8.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Wybierz opcję od 0 do 8.");
            } catch (IOException e) {
                System.out.println("Błąd bazy danych: " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("Zakończono wprowadzanie danych.");
                shouldContinue = false;
            }
        }
    }

    private static void case1(Scanner scanner) throws IOException {
        Service s = new Service();
        String albumNumber;
        while (true) {
            albumNumber = readAlbumNumber(scanner);
            if (s.findStudentByAlbumNumber(albumNumber) == null) {
                break;
            }
            System.out.println("Numer albumu już istnieje. Podaj inny numer.");
        }
        String firstName = readName(scanner, "Podaj imię studenta:", "Imię");
        String lastName = readName(scanner, "Podaj nazwisko studenta:", "Nazwisko");
        int age = readAge(scanner, "Podaj wiek studenta:");
        String birthDate = readBirthDate(scanner);

        while (!s.addStudent(new Student(albumNumber, firstName, lastName, age, birthDate))) {
            System.out.println("Numer albumu już istnieje. Podaj inny numer.");
            albumNumber = readAlbumNumber(scanner);
        }
        System.out.println("Dodano studenta, powrót do menu\n");
    }

    private static void case2() throws IOException {
        Service s = new Service();
        for (Student current : s.getStudents()) {
            System.out.println(current.ToString());
        }
    }

    private static void case3(Scanner scanner) throws IOException {
        String albumNumber = readAlbumNumber(scanner);
        Service s = new Service();
        Student student = s.findStudentByAlbumNumber(albumNumber);
        if (student != null) {
            System.out.println("Pełne dane: " + student.ToString());
        } else {
            System.out.println("Nie znaleziono studenta.");
        }
    }

    private static void case4(Scanner scanner) throws IOException {
        String albumNumber = readAlbumNumber(scanner);
        Service s = new Service();
        if (s.deleteStudent(albumNumber)) {
            System.out.println("Usunięto studenta, powrót do menu\n");
        } else {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
        }
    }

    private static void case5(Scanner scanner) throws IOException {
        String albumNumber = readAlbumNumber(scanner);
        Service s = new Service();
        if (s.findStudentByAlbumNumber(albumNumber) == null) {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
            return;
        }
        int newAge = readAge(scanner, "Podaj nowy wiek studenta:");
        if (s.updateStudentAge(albumNumber, newAge)) {
            System.out.println("Zaktualizowano dane studenta, powrót do menu\n");
        } else {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
        }
    }

    private static void case6(Scanner scanner) throws IOException {
        Comparator<Student> comparator;

        while (true) {
            System.out.println("Wybierz kryterium sortowania:");
            System.out.println("1. Alfabetycznie według imienia i nazwiska");
            System.out.println("2. Według wieku – rosnąco");
            System.out.println("3. Według wieku – malejąco");
            System.out.println("4. Według numeru albumu");
            System.out.println("0. Powrót do menu");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    Collator collator = Collator.getInstance(Locale.forLanguageTag("pl-PL"));
                    collator.setStrength(Collator.SECONDARY);
                    comparator = Comparator.comparing(Student::GetName, collator)
                            .thenComparing(Student::GetLastName, collator);
                    break;
                case "2":
                    comparator = Comparator.comparingInt(Student::GetAge);
                    break;
                case "3":
                    comparator = Comparator.comparingInt(Student::GetAge).reversed();
                    break;
                case "4":
                    comparator = Comparator.comparing(
                            (Student student) -> new BigInteger(student.getAlbumNumber()))
                            .thenComparing(Student::getAlbumNumber);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Wybierz opcję od 0 do 4.");
                    continue;
            }
            break;
        }

        Service s = new Service();
        var students = s.getSortedStudents(comparator);
        if (students.isEmpty()) {
            System.out.println("Brak studentów w bazie.");
        } else {
            for (Student student : students) {
                System.out.println(student.ToString());
            }
        }
    }

    private static void case7(Scanner scanner) throws IOException {
        int minAge;
        int maxAge;

        while (true) {
            minAge = readAge(scanner, "Podaj minimalny wiek studenta:");
            maxAge = readAge(scanner, "Podaj maksymalny wiek studenta:");

            if (minAge <= maxAge) {
                break;
            }
            System.out.println("Minimalny wiek nie może być większy od maksymalnego.");
        }

        Service s = new Service();
        var students = s.filterStudentsByAge(minAge, maxAge);

        if (students.isEmpty()) {
            System.out.println("Brak studentów w podanym przedziale wieku.");
        } else {
            for (Student student : students) {
                System.out.println(student.ToString());
            }
        }
    }

    private static void case8() throws IOException {
        Service s = new Service();
        String report = s.generateReport();
        System.out.print(report);

        try {
            s.saveReport(report);
            System.out.println("Raport zapisano do pliku report.txt.");
        } catch (IOException e) {
            System.out.println("Nie udało się zapisać report.txt: " + e.getMessage());
        }
    }

    private static String readAlbumNumber(Scanner scanner) {
        while (true) {
            System.out.println("Podaj numer albumu studenta:");
            String albumNumber = scanner.nextLine().trim();
            try {
                Student.validateAlbumNumber(albumNumber);
                return albumNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String readName(Scanner scanner, String prompt, String field) {
        while (true) {
            System.out.println(prompt);
            String name = scanner.nextLine().trim();
            try {
                Student.validateName(name, field);
                return name;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readAge(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                int age = Integer.parseInt(scanner.nextLine().trim());
                Student.validateAge(age);
                return age;
            } catch (NumberFormatException e) {
                System.out.println("Wiek musi być liczbą całkowitą.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String readBirthDate(Scanner scanner) {
        while (true) {
            System.out.println("Podaj datę urodzenia (YYYY-MM-DD):");
            String date = scanner.nextLine().trim();
            try {
                Student.validateBirthDate(date);
                return date;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
