public class Variables {
    
    public static void main(String[] args){
        if(args.length < 3){
            System.out.println("Usage: java Variables <num1> <operator> <num2>");
            return;
        }
        double num1 = Double.parseDouble(args[0]);
        String op = args[1];
        double num2 = Double.parseDouble(args[2]);
        double result;

        switch (op) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            /*case "*": doesnt work due to Java's Windows launcher (java.exe)
                result = num1 * num2;
                break;*/
            case "/":
                if(num2 == 0){
                    System.out.println("Error: Division by zero!");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Invalid operator. Use: +, -, *, /");
                return;                
        }
        System.out.println("Result: " + result);
    }
}
