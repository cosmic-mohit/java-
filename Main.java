import java.util.*;

public class Main{
    public static void main(String arg[]){
        Scanner sc= new Scanner(System.in);
        int ch = sc.nextInt();
        if(ch == 1){
            Que1();
        }
        else if(ch==2){
            Que2();
        }
        else{
            return;
        }
    }
    static void Que1() throws EmptyListException{
        Scanner sc = new Scanner(System.in);
        ArrayList<String> arr = new ArrayList<>();
        while (true){
            System.out.println("\nChoose an option:");
            System.out.println("1. Add a name");
            System.out.println("2. Remove a name");
            System.out.println("3. Display names");
            System.out.println("4. Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    String addName = sc.nextLine();
                    arr.add(addName);
                    break;
                case 2:
                    String removeName = sc.nextLine();
                    arr.remove(removeName);
                    break;
                case 3:
                    try {
                        if(arr.size()<1) throw new EmptyListException("Empty");
                        else {
                            for(String a:arr){
                                System.out.println(a);
                            }
                        }
                    } catch (EmptyListException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
    static void Que2(){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        System.out.println("Enter numbers (type 'done' to finish):");
        while(true){
            String Value = sc.nextLine();
            if(Value =="done"){
                if(arr.size()<1) throw new ArithmeticException("empty array");
                else{
                    int sum=0;
                    for(int a: arr)sum+=a;
                    System.out.println(sum/arr.size());
                }
            }
            else{
                try {
                int num = Integer.parseInt(Value);
                arr.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
            }
        }
    }
}
class EmptyListException extends Exception{
    EmptyListException(String message){
        super(message);
    }
}
