public class StudentGrade {
    private int score1;
    private int score2;
    private int score3;

    public StudentGrade(int score1, int score2, int score3) {
        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
    }

    public String getGrade() {
        int average = (score1 + score2 + score3) / 3;

        if (average >= 90) return "A";
        else if (average >= 80) return "B";
        else if (average >= 70) return "C";
        else if (average >= 60) return "D";
        else return "F";
    }
}


