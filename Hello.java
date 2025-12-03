class Hello {


    public static void main(String[] args){
        String name = args.length > 0 ? args[0] : "";
        String lastName = args.length > 1 ? " " + args[1] : "";
        String separator = args.length > 0 ? ", " : "";
    

        System.out.print("Hello");
         System.out.print(separator);
        System.out.print(name);
        System.out.println(lastName + "!");
       
        System.out.print("How are you?");

    }
}