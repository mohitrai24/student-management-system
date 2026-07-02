import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class StudentManagementSystem extends Frame
{
class Student
{
private String studentID;
private String name;
private String universityRollNumber;
private String fatherName;
private String studentClass;
private String section;
private String gender;
private String dateOfBirth;
private String email;
private String contactNumber;
private String address;
private String attendance;
private ArrayList<String> marks;

public Student(String studentID, String name, String universityRollNumber, String fatherName, String studentClass,
String section, String gender, String dateOfBirth, String email, String contactNumber,
String address, String attendance)
{
this.studentID = studentID;
this.name = name;
this.universityRollNumber = universityRollNumber;
this.fatherName = fatherName;
this.studentClass = studentClass;
this.section = section;
this.gender = gender;
this.dateOfBirth = dateOfBirth;
this.email = email;
this.contactNumber = contactNumber;
this.address = address;
this.attendance = attendance;
this.marks = new ArrayList<>();
}

public String getDetailsForFile()
{
return studentID + "," + name + "," + universityRollNumber + "," + fatherName + "," +
studentClass + "," + section + "," + gender + "," + dateOfBirth + "," +
email + "," + contactNumber + "," + address + "," + attendance + "\n";
}
public String toString()
{
return "ID: " + studentID + ", Name: " + name;
}
public void addMark(String subject, int mark)
{
marks.add(subject + ": " + mark);
}
public String getDetailedInfo()
{
StringBuilder info = new StringBuilder();
info.append("ID: ").append(studentID).append("\n");
info.append("Name: ").append(name).append("\n");
info.append("University Roll No: ").append(universityRollNumber).append("\n");
info.append("Father's Name: ").append(fatherName).append("\n");
info.append("Branch: ").append(studentClass).append("\n");
info.append("Section: ").append(section).append("\n");
info.append("Gender: ").append(gender).append("\n");
info.append("Date of Birth: ").append(dateOfBirth).append("\n");
info.append("Email: ").append(email).append("\n");
info.append("Contact No: ").append(contactNumber).append("\n");
info.append("Address: ").append(address).append("\n");
info.append("Attendance: ").append(attendance).append("\n");
if (!marks.isEmpty()) {
info.append("Marks:\n");
for (String mark : marks) {
info.append(mark).append("\n");
}
}
return info.toString();
}
}
class StudentManager
{
private ArrayList<Student> students;
public StudentManager()
{
students = new ArrayList<>();

students.add(new Student("1", "Test Student", "U123", "Father Name", "10", "A", "Male", "2000-01-01", "test@example.com", "1234567890", "Address", "Present"));
saveStudentsToFile();
loadStudentsFromFile();
}
public void addStudent(Student student)
{
students.add(student);
System.out.println("Adding student: " + student.getDetailsForFile());
saveStudentsToFile();
}
public ArrayList<Student> getStudents()
{
return students;
}
public Student getStudentByID(String studentID)
{
for (Student student : students)
{
if (student.studentID.equals(studentID))
{
return student;
}
}
return null;
}
public void deleteStudent(String studentID)
{
students.removeIf(student -> student.studentID.equals(studentID));
saveStudentsToFile();
}
public void loadStudentsFromFile()
{
try (BufferedReader br = new BufferedReader(new FileReader("students.txt")))
{
String line;
while ((line = br.readLine()) != null)
{
String[] data = line.split(",");
if (data.length == 12)
{
Student student = new Student(data[0], data[1], data[2], data[3],
data[4], data[5], data[6], data[7], data[8],
data[9], data[10], data[11]);
addStudent(student);
}
}
} catch (IOException e)
{
System.out.println("Error loading students: " + e.getMessage());
}
}
public void saveStudentsToFile()
{
try (BufferedWriter bw = new BufferedWriter(new FileWriter("sms.txt")))
{
System.out.println("Saving students to file...");
for (Student student : students)
{
bw.write(student.getDetailsForFile());
System.out.println("Saved: " + student.getDetailsForFile());
}
System.out.println("Student details saved successfully.");
}
catch (IOException e)
{
System.out.println("Error saving students: " + e.getMessage());
}
}
}
private StudentManager studentManager;
private TextField studentIDField, nameField, universityRollField, fatherNameField, classField, sectionField;
private Checkbox maleCheckbox, femaleCheckbox;
private TextField dateOfBirthField, emailField, contactField, addressField, attendanceField;
private TextField subjectField, markField;
private List studentList;

public StudentManagementSystem()
{
studentManager = new StudentManager();
createGUI();
}
private void createGUI()
{
setTitle("Student Management System");
setSize(450, 750);
setLayout(null);
setBackground(Color.CYAN);

Label titleLabel = new Label("Student Registration Portal");
titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
titleLabel.setForeground(Color.BLACK);
titleLabel.setBounds(50, 40, 350, 30);
add(titleLabel);

Label studentIDLabel = new Label("Student ID:");
studentIDLabel.setForeground(Color.DARK_GRAY);
studentIDField = new TextField(10);
studentIDField.setBackground(Color.LIGHT_GRAY);

Label nameLabel = new Label("Name:");
nameLabel.setForeground(Color.DARK_GRAY);
nameField = new TextField(20);
nameField.setBackground(Color.LIGHT_GRAY);

Label universityRollLabel = new Label("University Roll No:");
universityRollLabel.setForeground(Color.DARK_GRAY);
universityRollField = new TextField(15);
universityRollField.setBackground(Color.LIGHT_GRAY);

Label fatherNameLabel = new Label("Father's Name:");
fatherNameLabel.setForeground(Color.DARK_GRAY);
fatherNameField = new TextField(20);
fatherNameField.setBackground(Color.LIGHT_GRAY);

Label classLabel = new Label("Branch:");
classLabel.setForeground(Color.DARK_GRAY);
classField = new TextField(10);
classField.setBackground(Color.LIGHT_GRAY);

Label sectionLabel = new Label("Section:");
sectionLabel.setForeground(Color.DARK_GRAY);
sectionField = new TextField(5);
sectionField.setBackground(Color.LIGHT_GRAY);

Label genderLabel = new Label("Gender:");
genderLabel.setForeground(Color.DARK_GRAY);
maleCheckbox = new Checkbox("Male", false);
femaleCheckbox = new Checkbox("Female", false);

Label dobLabel = new Label("Date of Birth:");
dobLabel.setForeground(Color.DARK_GRAY);
dateOfBirthField = new TextField(10);
dateOfBirthField.setBackground(Color.LIGHT_GRAY);

Label emailLabel = new Label("Email:");
emailLabel.setForeground(Color.DARK_GRAY);
emailField = new TextField(20);
emailField.setBackground(Color.LIGHT_GRAY);

Label contactLabel = new Label("Contact No:");
contactLabel.setForeground(Color.DARK_GRAY);
contactField = new TextField(15);
contactField.setBackground(Color.LIGHT_GRAY);

Label addressLabel = new Label("Address:");
addressLabel.setForeground(Color.DARK_GRAY);
addressField = new TextField(30);
addressField.setBackground(Color.LIGHT_GRAY);

Label attendanceLabel = new Label("Attendance:");
attendanceLabel.setForeground(Color.DARK_GRAY);
attendanceField = new TextField(10);
attendanceField.setBackground(Color.LIGHT_GRAY);

Label subjectLabel = new Label("Subject:");
subjectLabel.setForeground(Color.DARK_GRAY);
subjectField = new TextField(15);
subjectField.setBackground(Color.LIGHT_GRAY);

Label markLabel = new Label("Mark:");
markLabel.setForeground(Color.DARK_GRAY);
markField = new TextField(5);
markField.setBackground(Color.LIGHT_GRAY);

Button addMarkButton = new Button("Add Mark");
addMarkButton.setBackground(Color.GREEN);
Button addButton = new Button("Add Student");
addButton.setBackground(Color.GREEN);
Button deleteButton = new Button("Delete Student");
deleteButton.setBackground(Color.RED);
Button showDetailsButton = new Button("Show Details");
showDetailsButton.setBackground(Color.YELLOW);
studentList = new List(10);

studentIDLabel.setBounds(20, 80, 100, 20);
studentIDField.setBounds(130, 80, 250, 20);
nameLabel.setBounds(20, 110, 100, 20);
nameField.setBounds(130, 110, 250, 20);
universityRollLabel.setBounds(20, 140, 100, 20);
universityRollField.setBounds(130, 140, 250, 20);
fatherNameLabel.setBounds(20, 170, 100, 20);
fatherNameField.setBounds(130, 170, 250, 20);
classLabel.setBounds(20, 200, 100, 20);
classField.setBounds(130, 200, 250, 20);
sectionLabel.setBounds(20, 230, 100, 20);
sectionField.setBounds(130, 230, 250, 20);
genderLabel.setBounds(20, 260, 100, 20);
maleCheckbox.setBounds(130, 260, 60, 20);
femaleCheckbox.setBounds(200, 260, 70, 20);
dobLabel.setBounds(20, 290, 100, 20);
dateOfBirthField.setBounds(130, 290, 250, 20);
emailLabel.setBounds(20, 320, 100, 20);
emailField.setBounds(130, 320, 250, 20);
contactLabel.setBounds(20, 350, 100, 20);
contactField.setBounds(130, 350, 250, 20);
addressLabel.setBounds(20, 380, 100, 20);
addressField.setBounds(130, 380, 250, 20);
attendanceLabel.setBounds(20, 410, 100, 20);
attendanceField.setBounds(130, 410, 250, 20);
subjectLabel.setBounds(20, 440, 100, 20);
subjectField.setBounds(130, 440, 250, 20);
markLabel.setBounds(20, 470, 100, 20);
markField.setBounds(130, 470, 50, 20);
addMarkButton.setBounds(190, 470, 100, 20);
addButton.setBounds(20, 510, 100, 30);
deleteButton.setBounds(140, 510, 100, 30);
showDetailsButton.setBounds(260, 510, 100, 30);
studentList.setBounds(20, 550, 400, 150);

add(studentIDLabel);
add(studentIDField);
add(nameLabel);
add(nameField);
add(universityRollLabel);
add(universityRollField);
add(fatherNameLabel);
add(fatherNameField);
add(classLabel);
add(classField);
add(sectionLabel);
add(sectionField);
add(genderLabel);
add(maleCheckbox);
add(femaleCheckbox);
add(dobLabel);
add(dateOfBirthField);
add(emailLabel);
add(emailField);
add(contactLabel);
add(contactField);
add(addressLabel);
add(addressField);
add(attendanceLabel);
add(attendanceField);
add(subjectLabel);
add(subjectField);
add(markLabel);
add(markField);
add(addMarkButton);
add(addButton);
add(deleteButton);
add(showDetailsButton);
add(studentList);
addButton.addActionListener(e ->
{
String studentID = studentIDField.getText();
String name = nameField.getText();
String universityRollNumber = universityRollField.getText();
String fatherName = fatherNameField.getText();
String studentClass = classField.getText();
String section = sectionField.getText();
String gender = maleCheckbox.getState() ? "Male" : "Female";
String dateOfBirth = dateOfBirthField.getText();
String email = emailField.getText();
String contactNumber = contactField.getText();
String address = addressField.getText();
String attendance = attendanceField.getText();
Student student = new Student(studentID, name, universityRollNumber, fatherName, studentClass, section,
gender, dateOfBirth, email, contactNumber, address, attendance);
studentManager.addStudent(student);
studentList.add(student.toString());
clearFields();
});
deleteButton.addActionListener(e ->
{
String studentID = studentIDField.getText();
studentManager.deleteStudent(studentID);
studentList.remove(studentID);
clearFields();
});
showDetailsButton.addActionListener(e ->
{
String studentID = studentIDField.getText();
Student student = studentManager.getStudentByID(studentID);
if (student != null) 
{
System.out.println(student.getDetailedInfo());
}
else 
{
System.out.println("Student not found.");
}
});

addMarkButton.addActionListener(e ->
{
String subject = subjectField.getText();
int mark = Integer.parseInt(markField.getText());
String studentID = studentIDField.getText();
Student student = studentManager.getStudentByID(studentID);
if (student != null) {
student.addMark(subject, mark);
System.out.println("Mark added for student: " + student.getDetailsForFile());
} 
else 
{
System.out.println("Student not found.");
}
});
addWindowListener(new WindowAdapter()
{
public void windowClosing(WindowEvent we) {
dispose();
}
});
setVisible(true);
}
private void clearFields()
{
studentIDField.setText("");
nameField.setText("");
universityRollField.setText("");
fatherNameField.setText("");
classField.setText("");
sectionField.setText("");
maleCheckbox.setState(false);
femaleCheckbox.setState(false);
dateOfBirthField.setText("");
emailField.setText("");
contactField.setText("");
addressField.setText("");
attendanceField.setText("");
subjectField.setText("");
markField.setText("");
}
public static void main(String[] args)
{
new StudentManagementSystem();
}
}
