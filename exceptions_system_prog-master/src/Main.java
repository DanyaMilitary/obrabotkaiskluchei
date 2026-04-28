import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Как тебя зовут?");
        WhoCanItBe y = new WhoCanItBe(sc.nextLine());
        try{
            y.canIGo();
        }catch(MyException e){
            System.out.println(e.getMessage());
        }

    }
}