import java.time.LocalDateTime;
public class DatePractice {
    public static void main(String[] args){
        LocalDateTime loc = LocalDateTime.now();
        System.out.println(loc.getDayOfYear());
        System.out.println(loc.getYear());
    }
}
