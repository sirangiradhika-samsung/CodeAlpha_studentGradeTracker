public class GradeCalculator {
    public static String calculateGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 78) return "B";
        else if (marks >= 56) return "C";
        else return "F";
    }
}
