class Student {
    public static void main(String[] args) {
        class Main {

            String name;
            double score;

            String calculateGrade() {
                if (score >= 80)
                    return "A";
                else if (score >= 70)
                    return "B";
                else if (score >= 60)
                    return "C";
                else if (score >= 50)
                    return "D";
                else
                    return "F";

            }
        }

        Main student1 = new Main();
        student1.name = "Ohm";
        student1.score = 68;

        Main student2 = new Main();
        student2.name = "Flim";
        student2.score = 68;

        Main student3 = new Main();
        student3.name = "Nu";
        student3.score = 68;


        System.out.println("ชื่อนักศึกษา: " + student1.name + "คะเเนน: " + student1.score);
        System.out.println(student1.calculateGrade());

        System.out.println("ชื่อนักศึกษา: " + student2.name + "คะเเนน: " + student2.score);
        System.out.println(student2.calculateGrade());

        System.out.println("ชื่อนักศึกษา: " + student3.name + "คะเเนน: " + student3.score);
        System.out.println(student3.calculateGrade());
    }
}
