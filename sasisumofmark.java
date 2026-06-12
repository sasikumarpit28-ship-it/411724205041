public class sasisumofmark {
    public static void main(String[] args) {
        int [] marks = new int[]{98,98,76,90,80};
        System.out.println("The avg of marks is: " + sumOfMarks(marks));
    }

    public static int sumOfMarks(int[] marks) {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];

        }
        int avg = sum / marks.length;
        return avg;
    }
    
}
