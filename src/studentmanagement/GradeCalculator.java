package studentmanagement;

public class GradeCalculator {
	 public int calculateAverage(int a, int b, int c) {
	        return (a + b+ c) / 3;
	    }

	    public static void main(String[] args) {
	        GradeCalculator gc = new GradeCalculator();
	        double avg = gc.calculateAverage(80, 90, 70);
	        System.out.println("Average grade: " + avg);
	    }

}
