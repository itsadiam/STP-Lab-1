public class GradeCalculator { 
static double average(int a, int b, int c) { 
return (double) (a + b + c) / 3; // inspect the result type 
} 
public static void main(String[] args) {
    System.out.println(average(70, 80, 91));
    System.out.println(average(0, 0, 0));
    System.out.println(average(100, 100, 100));
}
}
