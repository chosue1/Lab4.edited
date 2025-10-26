public class calculater {
    public static class Calculator {
        private int lastResult;
        private String operation;

        // Constructor
        public Calculator() {
            this.lastResult = 0;
            this.operation = "None";
        }

        // Non-static method
        public void add(int a, int b) {
            lastResult = a + b;
            operation = "Addition";
        }

        public void display() {
            System.out.println("Last result: " + lastResult);
            System.out.println("Operation: " + operation);
        }

        // Static method
        public static int multiply(int a, int b) {
            return a * b;
        }
    }

}
