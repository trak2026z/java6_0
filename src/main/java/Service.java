import java.util.Collection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Service {

  public boolean addStudent(Student student) throws IOException {
    var students = getStudents();
    for (Student current : students) {
      if (current.getAlbumNumber().equals(student.getAlbumNumber())) {
        return false;
      }
    }
    students.add(student);
    saveStudents(students);
    return true;
  }

  public Collection<Student> getStudents() throws IOException {
    var students = new ArrayList<Student>();
    var albumNumbers = new HashSet<String>();
    var path = Path.of("db.txt");
    if (Files.notExists(path)) {
      return students;
    }
    for (String line : Files.readAllLines(path, Charset.defaultCharset())) {
      if (line.isBlank()) {
        continue;
      }
      Student student;
      try {
        student = Student.Parse(line);
      } catch (IllegalArgumentException e) {
        throw new IOException("Niepoprawny rekord w db.txt: " + e.getMessage(), e);
      }
      if (!albumNumbers.add(student.getAlbumNumber())) {
        throw new IOException("Powtórzony numer albumu w db.txt: " + student.getAlbumNumber());
      }
      students.add(student);
    }
    return students;
  }

  public ArrayList<Student> getSortedStudents(Comparator<Student> comparator)
      throws IOException {
    var students = new ArrayList<>(getStudents());
    students.sort(comparator);
    return students;
  }

  public ArrayList<Student> filterStudentsByAge(int minAge, int maxAge)
      throws IOException {
    Student.validateAge(minAge);
    Student.validateAge(maxAge);
    if (minAge > maxAge) {
      throw new IllegalArgumentException("Minimalny wiek nie może być większy od maksymalnego.");
    }

    var result = new ArrayList<Student>();
    for (Student student : getStudents()) {
      if (student.GetAge() >= minAge && student.GetAge() <= maxAge) {
        result.add(student);
      }
    }
    return result;
  }

  public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
    for (Student student : getStudents()) {
      if (student.getAlbumNumber().equals(albumNumber)) {
        return student;
      }
    }
    return null;
  }

  public boolean deleteStudent(String albumNumber) throws IOException {
    var students = new ArrayList<>(getStudents());
    for (int i = 0; i < students.size(); i++) {
      if (students.get(i).getAlbumNumber().equals(albumNumber)) {
        students.remove(i);
        saveStudents(students);
        return true;
      }
    }
    return false;
  }

  public boolean updateStudentAge(String albumNumber, int newAge) throws IOException {
    Student.validateAge(newAge);
    var students = new ArrayList<>(getStudents());
    for (int i = 0; i < students.size(); i++) {
      Student current = students.get(i);
      if (current.getAlbumNumber().equals(albumNumber)) {
        Student updated = new Student(current.getAlbumNumber(), current.GetName(),
            current.GetLastName(), newAge, current.GetDataU());
        students.set(i, updated);
        saveStudents(students);
        return true;
      }
    }
    return false;
  }

  private void saveStudents(Collection<Student> students) throws IOException {
    var lines = new ArrayList<String>();
    for (Student student : students) {
      lines.add(student.ToString());
    }
    Files.write(Path.of("db.txt"), lines, Charset.defaultCharset());
  }
}
