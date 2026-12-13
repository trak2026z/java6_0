/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

//Commit4_4. Zaimplementuj metodę findStudentByName klasy Service. 
//Powinna ona przeszukać bazę danych. Gdy algorytm znajdzie studenta o danym imieniu, przerywa przeszukiwanie i zwraca obiekt klasy Student z wszystkimi jego cechami (imieniem, nazwiskiem, wiekiem, datą urodzenia). 
//Dostosuj menu konsolowe, aby można było wyszukiwać studenta. 
//Obsłuż sytuację gdy nie udało się znaleźć szukanego studenta.

import java.io.IOException;

import java.util.*;

class Main {

    public static String dataU;

    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        boolean shouldContinue = true;

            while(shouldContinue){
                System.out.println("Opcje:");
                System.out.println("Aby dodać studenta wpisz 1.");
                System.out.println("Aby wypisać wszystkich studentów wpisz 2.");
                System.out.println("Aby wyszukać po imieniu studenta wpisz 3.");
                System.out.println("4. Usuń studenta");
                System.out.println("5. Zaktualizuj dane studenta");
                System.out.println("Aby wyjsc 0.");

                int userChoice = scanner.nextInt();
                scanner.nextLine();

                switch(userChoice){
                    case 1:
                        case1(scanner);
                        System.out.println("Dodano studenta, powrót do menu\n");
                        break;
                    case 2:
                        case2();

                        System.out.println("Wypisano wszystkich studentów, powrót do menu\n");
                        break;
                    case 3:
                        case3(scanner);
                        System.out.println("Wyszukano studenta, powrót do menu\n");
                        break;
                    case 4:
                        case4(scanner);
                        break;
                    case 5:
                        case5(scanner);
                        break;
                    case 0:
                        System.out.println("Zegnaj!");
                        shouldContinue = false;
                        break;
                }
            }
    }


    private static void case1(Scanner scanner) throws IOException {
            System.out.println("Podaj imie studenta:");
            String firstName = scanner.nextLine();
            System.out.println("Podaj nazwisko studenta:");
            String lastName = scanner.nextLine();
            System.out.println("Podaj wiek studenta:");
            int age = scanner.nextInt();
            System.out.println("Podaj dzień urodzenia studenta:");
            int birthDay = scanner.nextInt();
            System.out.println("Podaj miesiąc urodzenia studenta:");
            int birthMonth = scanner.nextInt();
            System.out.println("Podaj rok urodzenia studenta:");
            int birthYear = scanner.nextInt();

            fullData(birthDay,birthMonth,birthYear);

            Service s = new Service();

            s.addStudent(new Student(firstName, lastName, age, dataU));
    }

    static String fullData(int birthDay,int birthMonth, int birthYear) {
        return dataU = Integer.toString(birthDay) + "." + Integer.toString(birthMonth) + "." + Integer.toString(birthYear);
    }

    private static void case2() throws IOException {
        Service s = new Service();
        var students = s.getStudents();
        for (Student current : students) {
            System.out.println(current.ToString());
        }
    }

    private static void case3(Scanner scanner) throws IOException {
            System.out.println("Podaj imie studenta, aby go wyszukać: ");
            String findLine = scanner.nextLine();

            Service d = new Service();

          var students = d.findStudentByName(new String(findLine));
          for(Student current : students) {
            System.out.println("Pełne dane: " + current.ToString());
          }
    }

    private static void case4(Scanner scanner) throws IOException {
        System.out.println("Podaj imię studenta:");
        String firstName = scanner.nextLine().trim();
        System.out.println("Podaj nazwisko studenta:");
        String lastName = scanner.nextLine().trim();

        Service s = new Service();
        if (s.deleteStudent(firstName, lastName)) {
            System.out.println("Usunięto studenta, powrót do menu\n");
        } else {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
        }
    }

    private static void case5(Scanner scanner) throws IOException {
        System.out.println("Podaj imię studenta:");
        String firstName = scanner.nextLine().trim();
        System.out.println("Podaj nazwisko studenta:");
        String lastName = scanner.nextLine().trim();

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

        Service s = new Service();
        if (s.updateStudentAge(firstName, lastName, newAge)) {
            System.out.println("Zaktualizowano dane studenta, powrót do menu\n");
        } else {
            System.out.println("Nie znaleziono studenta, powrót do menu\n");
        }
    }
}
