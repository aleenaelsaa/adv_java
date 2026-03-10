import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.collections.*;
import java.sql.*;
import java.util.*;
import java.util.stream.*;
public class MainAll extends Application {
        static class Student {
        int id;
        String name;
        String dept;
        int sub1, sub2, sub3;
        double percentage;

        Student(int id, String name, String dept, int sub1, int sub2, int sub3) {
            this.id = id;
            this.name = name;
            this.dept = dept;
            this.sub1 = sub1;
            this.sub2 = sub2;
            this.sub3 = sub3;
            this.percentage = calcPercentage();
        }

        double calcPercentage() {
            return (sub1 + sub2 + sub3) / 3.0;
        }
    }
    // ================= DATABASE CONFIG =================
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASS = "alna";  // change this

    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
    // ================= JDBC =================
    static void insertStudent(Student s) throws Exception {
        Connection con = getConnection();
        String sql = "INSERT INTO students VALUES (?,?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, s.id);
        ps.setString(2, s.name);
        ps.setString(3, s.dept);
        ps.setInt(4, s.sub1);
        ps.setInt(5, s.sub2);
        ps.setInt(6, s.sub3);
        ps.setDouble(7, s.percentage);
        ps.executeUpdate();
        con.close();
    }
    static void fetchStudentsFromDB() throws Exception {
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        System.out.println("\n--- STUDENTS FROM DATABASE ---");
        while(rs.next()){
            System.out.println(
                rs.getInt(1)+" "+
                rs.getString(2)+" "+
                rs.getString(3)+" "+
                rs.getInt(4)+" "+
                rs.getInt(5)+" "+
                rs.getInt(6)+" "+
                rs.getDouble(7)
            );
        }
        con.close();
    }
    // ================= DATA =================
    static List<Student> students = new ArrayList<>();

    // ================= MAIN =================
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("\nEnter details for Student " + (i+1));

            System.out.print("ID: ");
            int id = sc.nextInt();

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            System.out.print("Subject 1 Marks: ");
            int s1 = sc.nextInt();

            System.out.print("Subject 2 Marks: ");
            int s2 = sc.nextInt();

            System.out.print("Subject 3 Marks: ");
            int s3 = sc.nextInt();

            students.add(new Student(id,name,dept,s1,s2,s3));
        }

        // ========== LAMBDA ==========
        students.sort((a,b)->Double.compare(b.percentage,a.percentage));
        System.out.println("\n=== Sorted by Percentage (DESC) ===");
        students.forEach(s->System.out.println(s.name+" "+s.percentage));
        System.out.println("\n=== Students > 70% ===");
        students.stream()
                .filter(s->s.percentage>70)
                .forEach(s->System.out.println(s.name));
        // ========== STREAMS ==========
        double avg = students.stream()
                .mapToDouble(s->s.percentage)
                .average().orElse(0);
        long passed = students.stream()
                .filter(s->s.percentage>=50)
                .count();
        System.out.println("\nAverage Percentage: "+avg);
        System.out.println("Passed Students: "+passed);
        // ========== JDBC ==========
        for(Student s:students){
            insertStudent(s);
        }
        fetchStudentsFromDB();
        // ========== GUI ==========
        launch(args);
    }

    // ================= JAVA FX =================
    @Override
    public void start(Stage stage) {
        TableView<Student> table = new TableView<>();
        ObservableList<Student> data = FXCollections.observableArrayList(students);
        TableColumn<Student,String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c->new javafx.beans.property.SimpleStringProperty(c.getValue().name));
        TableColumn<Student,String> deptCol = new TableColumn<>("Dept");
        deptCol.setCellValueFactory(c->new javafx.beans.property.SimpleStringProperty(c.getValue().dept));
        TableColumn<Student,Integer> s1Col = new TableColumn<>("Sub1");
        s1Col.setCellValueFactory(c->new javafx.beans.property.SimpleIntegerProperty(c.getValue().sub1).asObject());
        TableColumn<Student,Integer> s2Col = new TableColumn<>("Sub2");
        s2Col.setCellValueFactory(c->new javafx.beans.property.SimpleIntegerProperty(c.getValue().sub2).asObject());
        TableColumn<Student,Integer> s3Col = new TableColumn<>("Sub3");
        s3Col.setCellValueFactory(c->new javafx.beans.property.SimpleIntegerProperty(c.getValue().sub3).asObject());
        TableColumn<Student,Double> percCol = new TableColumn<>("Percentage");
        percCol.setCellValueFactory(c->new javafx.beans.property.SimpleDoubleProperty(c.getValue().percentage).asObject());
        table.getColumns().addAll(nameCol,deptCol,s1Col,s2Col,s3Col,percCol);
        table.setItems(data);
        Button highBtn = new Button("Show High Performers");
        highBtn.setOnAction(e->{
            List<Student> high = data.stream()
                    .filter(s->s.percentage>70)
                    .toList();
            table.setItems(FXCollections.observableArrayList(high));
        });
        VBox root = new VBox(10,table,highBtn);
        Scene scene = new Scene(root,700,400);
        stage.setTitle("Student Academic Performance System");
        stage.setScene(scene);
        stage.show();
    }
}
