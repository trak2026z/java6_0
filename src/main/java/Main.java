import java.io.IOException;
import java.util.Scanner;

class Main {

    public static String dataU;

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        boolean shouldContinue = true;

        while (shouldContinue) {
            System.out.println("Opcje:");
            System.out.println("Aby dodać studenta wpisz 1.");
            System.out.println("Aby wypisać wszystkich studentów wpisz 2.");
            System.out.println("3. Wyszukaj studenta po numerze albumu");
            System.out.println("4. Usuń studenta");
            System.out.println("5. Zaktualizuj dane studenta");
            System.out.println("Aby wyjść wpisz 0.");

            int userChoice = scanner.nextInt();
            scanner.nextLine();

            try {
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
                    case 0:
                        System.out.println("Żegnaj!");
                        shouldContinue = false;
                        break;
                }
            } catch (IOException e) {
                System.out.println("Błąd bazy danych: " + e.getMessage());
            }
        }
    }

    private static void case1(Scanner scanner) throws IOException {
        String albumNumber = readAlbumNumber(scanner);
        if (albumNumber == null) return;

        System.out.println("Podaj imię studenta:");
        String firstName = scanner.nextLine().trim();
        System.out.println("Podaj nazwisko studenta:");
        String lastName = scanner.nextLine().trim();
        if (!firstName.matches("\\S+") || !lastName.matches("\\S+")) {
            System.out.println("Imię i nazwisko nie mogą być puste ani zawierać spacji.");
            return;
        }
        System.out.println("Podaj wiek studenta:");
        int age = scanner.nextInt();
        System.out.println("Podaj dzień urodzenia studenta:");
        int birthDay = scanner.nextInt();
        System.out.println("Podaj miesiąc urodzenia studenta:");
        int birthMonth = scanner.nextInt();
        System.out.println("Podaj rok urodzenia studenta:");
        int birthYear = scanner.nextInt();
        scanner.nextLine();

        fullData(birthDay, birthMonth, birthYear);
        Service s = new Service();
        if (s.addStudent(new Student(albumNumber, firstName, lastName, age, dataU))) {
            System.out.println("Dodano studenta, powrót do menu\n");
        } else {
            System.out.println("Numer albumu już istnieje, powrót do menu\n");
        }
    }

    static String fullData(int birthDay, int birthMonth, int birthYear) {
        return dataU = birthDay + "." + birthMonth + "." + birthYear;
    }

    private static void case2() throws IOException {
        Service s = new Service();
        for (Student current : s.getStudents()) {
            System.out.println(current.ToString());
        }
    }

    private static void case3(Scanner scanner) throws IOException {
        String albumNumber = readAlbumNumber(scanner);
        if (albumNumber == null) return;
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
        if (albumNumber == null) return;
        Service s = new Service();
        if (s.deleteStudent(albumNumber)) {
            System.out.println("Usunięto studenta, powrót do menu\n");
        } else {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
        }
    }

    private static void case5(Scanner scanner) throws IOException {
        String albumNumber = readAlbumNumber(scanner);
        if (albumNumber == null) return;
        Service s = new Service();
        if (s.findStudentByAlbumNumber(albumNumber) == null) {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
            return;
        }
        System.out.println("Podaj nowy wiek studenta:");
        int newAge;
        try {
            newAge = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Wiek musi być liczbą całkowitą.");
            return;
        }
        if (newAge <= 0) {
            System.out.println("Wiek musi być większy od zera.");
            return;
        }
        if (s.updateStudentAge(albumNumber, newAge)) {
            System.out.println("Zaktualizowano dane studenta, powrót do menu\n");
        } else {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
        }
    }

    private static String readAlbumNumber(Scanner scanner) {
        System.out.println("Podaj numer albumu studenta:");
        String albumNumber = scanner.nextLine().trim();
        if (!albumNumber.matches("[0-9]+")) {
            System.out.println("Numer albumu musi składać się z cyfr.");
            return null;
        }
        return albumNumber;
    }
}
