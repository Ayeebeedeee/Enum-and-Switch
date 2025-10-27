import java.util.*;
enum status{
    Running, Pending, Failed, Success;
}
public class demo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the status");
        String s=sc.nextLine();
        status sel=status.valueOf(s);
        switch (sel) {
            case Running:
                System.out.println("Your process is running, please wait");
                break;
                case Pending:
                System.out.println("Your process is pending, please check for the staus");
                break;
                case Failed:
                System.out.println("Your status failed, kindly check and update for the same");
                break;
                case Success:
                System.out.println("Your process is successfully completed, kindly wait for futher instructions");
                break;
            default:
                System.out.println("The entered status doesn't exist, kindly check the entered valued");
                break;
        }
    }
}
