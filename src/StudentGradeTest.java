import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentGradeTest {

    @Test
    public void testGradeA() {
        StudentGrade sg = new StudentGrade(90, 90, 95);
        assertEquals("A", sg.getGrade());
    }

    @Test
    public void testGradeB() {
        StudentGrade sg = new StudentGrade(80, 85, 82);
        assertEquals("B", sg.getGrade());
    }

    @Test
    public void testGradeC() {
        StudentGrade sg = new StudentGrade(70, 75, 72);
        assertEquals("C", sg.getGrade());
    }

    @Test
    public void testGradeD() {
        StudentGrade sg = new StudentGrade(60, 65, 62);
        assertEquals("D", sg.getGrade());
    }

    @Test
    public void testGradeF() {
        StudentGrade sg = new StudentGrade(50, 55, 52);
        assertEquals("F", sg.getGrade());
    }
}
