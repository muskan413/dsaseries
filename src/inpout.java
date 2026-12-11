import java.util.Scanner;
public class inpout {
    void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first name");
       String first_name = sc.next();
        System.out.print("your first name is " + first_name);
        sc.close();
    }
}

