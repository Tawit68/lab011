
public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Ohm";
        student1.score = 68;

        Student student2 = new Student();
        student2.name = "Flim";
        student2.score = 68;

        Student student3 = new Student();
        student3.name = "Nu";
        student3.score = 68;

        System.out.println("ชื่อนักศึกษา: " + student1.name + " คะแนน: " + student1.score);
        System.out.println(student1.calculateGrade());

        System.out.println("ชื่อนักศึกษา: " + student2.name + " คะแนน: " + student2.score);
        System.out.println(student2.calculateGrade());

        System.out.println("ชื่อนักศึกษา: " + student3.name + " คะแนน: " + student3.score);
        System.out.println(student3.calculateGrade());
    }
}