import java.util.Collection;
import java.util.ArrayList;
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
}