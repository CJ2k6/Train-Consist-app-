import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Train Conist Management App");
        List<String> trainConsist= new LinkedList<>();
        trainConsist.add("Engine");trainConsist.add("Sleeper");trainConsist.add("AC");trainConsist.add("Cargo");trainConsist.add("Guard");
        System.out.println("Initial Train Cosist: \n"+ trainConsist);
        trainConsist.add(2,"PantryCar");
        System.out.println("After inserting Pantry car \n"+ trainConsist);
        trainConsist.removeLast();
        trainConsist.removeFirst();
        System.out.println("After Removing First and Last bogie \n"+ trainConsist);





    }

}