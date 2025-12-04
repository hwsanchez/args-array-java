public class Loops {
    
    public static void main(String[] args){
    /*Loops: while, do-while, for, for-each
    statements: break, continue */
    int num = 0;
    int tillNumber = args.length > 0 ? Integer.parseInt(args[0]) : 20;
    while (num < tillNumber){
        System.out.println(num);
        num += 1;
    }
    System.out.println(num); //
    //do while:
    do {
        System.out.println("2 is equal to 4!");
    } while (2 ==4); //Will execute the code inside do at least once!
    
       //for loop:
    System.out.println("for loop:");
    for(int i = 0; i <= tillNumber; i++){
        System.out.println(i);
    }

    //for-each (enhanced) loop:
    System.out.println("enhanced for loop:");
    int[] myArray = {1, 2, 3, 4, 5};
    for(int n : myArray){
        System.out.println(n);
    }

    //break keyword: breaks the loop early
    String[] pieces = {"good", "good", "broken", "good", "good"};
    for(String piece : pieces){
        if(piece == "broken"){
            System.out.println("Oh-ho, piece broken!!");
            break;
        }
        System.out.println(piece);
    }
    //continue keyword: skips an iteration.
    int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};
    System.out.println("List of odd numbers:");
    for (int numerito : numbers){
        if(numerito %2 == 0){
            continue;
        }
        System.out.println(numerito);
    }

    }

 
    
    
}
