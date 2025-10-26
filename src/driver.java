public class driver {

        public static void main(String[] args) {
            calculater.Calculator calc1 = new calculater.Calculator();
            calc1.add(5, 3);
            calc1.display();

            calculater.Calculator calc2 = new calculater.Calculator();
            calc2.add(10, 7);
            calc2.display();

            // Test static method
            System.out.println("Static multiply: " + calculater.Calculator.multiply(4, 6));
        }
    }


