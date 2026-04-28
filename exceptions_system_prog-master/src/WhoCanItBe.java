import java.util.Objects;

public class WhoCanItBe {
    String yourName;

    public WhoCanItBe(String yourName) {
        this.yourName = yourName;
    }

    public void canIGo() throws MyException{
        if(yourName.equals("Полина")){
            throw new MyException("О нет, только не Полина!");
        }else{
            System.out.println("Входи, "+ yourName);
        }
    }
}
