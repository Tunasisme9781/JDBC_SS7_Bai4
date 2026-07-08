public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.studentId = "SV001";
        student1.studentName = "Nguyễn Văn A";
        student1.age = 20;

        student1.displayData();

        double avgScore = student1.calculateAvgScore(8.9, 7.0, 9.0);

        System.out.printf("Điểm trung bình học kỳ: %.2f\n", avgScore);
    }
}
