import java.util.Collection;
import java.util.ArrayList;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Service {

  public String findCode;
  
  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

  public Collection<Student> findStudentByName(String findLine) throws IOException {
        var reto = new ArrayList<Student>();

        findCode = findLine;

        BufferedReader reader = new BufferedReader(new FileReader("db.txt"));
        boolean keepLooking = true;
        String code;
        do {
            code = reader.readLine();

            if (code != null) {
                if (code.split(" ")[0].equals(findCode)) {
                    reto.add(Student.Parse(code));
                    while (true) {
                        code = reader.readLine();
                        if (code == null)
                            break;
                    }
                    keepLooking = false;
                }
            }
        }
        while (code != null && keepLooking);
        reader.close();
        return reto;
    }

  public boolean deleteStudent(String firstName, String lastName) throws IOException {
    var path = Path.of("db.txt");
    var lines = new ArrayList<>(Files.readAllLines(path, Charset.defaultCharset()));

    for (int i = 0; i < lines.size(); i++) {
      String[] data = lines.get(i).split(" ");
      if (data.length == 4 && data[0].equals(firstName)
          && data[1].equals(lastName)) {
        lines.remove(i);
        Files.write(path, lines, Charset.defaultCharset());
        return true;
      }
    }
    return false;
  }

  public boolean updateStudentAge(String firstName, String lastName, int newAge)
      throws IOException {
    if (newAge <= 0) {
      throw new IllegalArgumentException("Wiek musi być większy od zera.");
    }

    var path = Path.of("db.txt");
    var lines = new ArrayList<>(Files.readAllLines(path, Charset.defaultCharset()));

    for (int i = 0; i < lines.size(); i++) {
      String[] data = lines.get(i).split(" ");
      if (data.length == 4 && data[0].equals(firstName)
          && data[1].equals(lastName)) {
        Student updated = new Student(data[0], data[1], newAge, data[3]);
        lines.set(i, updated.ToString());
        Files.write(path, lines, Charset.defaultCharset());
        return true;
      }
    }
    return false;
  }
}
