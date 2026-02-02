public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }
    public int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        int term1 = calc.multiply(3, 4);     
        int term2 = calc.multiply(5, 7);      
        int sum1 = calc.add(term1, term2);    
        int result1 = calc.square(sum1);      

        System.out.println("Question 1 : (3 * 4 + 5 * 7)^2 = " + result1);

        int group1 = calc.square(calc.add(4, 7));
        int group2 = calc.square(calc.add(8, 3)); 
        int result2 = calc.add(group1, group2);   

        System.out.println("Question 2 : (4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}