public class Main {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        calc.setNumbers(20, 5);

        calc.display();

        calc.add();
        calc.subtract();
        calc.multiply();
        calc.divide();
    }
}