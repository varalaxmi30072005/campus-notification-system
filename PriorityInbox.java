import java.time.LocalDateTime;
import java.util.*;

class Notification {
    String id;
    String type;
    String message;
    LocalDateTime time;

    Notification(String id, String type, String message, LocalDateTime time) {
        this.id = id;
        this.type = type;
        this.message = message;
        this.time = time;
    }
}

public class PriorityInbox {

    static int priority(String type) {
        switch (type) {
            case "Placement":
                return 3;
            case "Result":
                return 2;
            default:
                return 1;
        }
    }

    public static void main(String[] args) {

        List<Notification> list = new ArrayList<>();

        list.add(new Notification("1","Placement","TCS Hiring",LocalDateTime.now().minusMinutes(10)));
        list.add(new Notification("2","Result","Mid Sem Result",LocalDateTime.now().minusMinutes(5)));
        list.add(new Notification("3","Event","Hackathon",LocalDateTime.now().minusMinutes(2)));
        list.add(new Notification("4","Placement","Amazon Hiring",LocalDateTime.now().minusMinutes(20)));
        list.add(new Notification("5","Result","Project Review",LocalDateTime.now()));

        list.sort((a,b)->{
            int p = Integer.compare(priority(b.type), priority(a.type));
            if(p==0){
                return b.time.compareTo(a.time);
            }
            return p;
        });

        System.out.println("Top Priority Notifications");

        int limit = Math.min(10,list.size());

        for(int i=0;i<limit;i++){
            Notification n=list.get(i);
            System.out.println(
                    n.type+" | "+n.message+" | "+n.time
            );
        }
    }
}