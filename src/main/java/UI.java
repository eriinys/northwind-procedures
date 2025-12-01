import java.time.LocalDate;
import java.util.*;

public class UI {
    private final Scanner scanner = new Scanner(System.in);
    private DataManager dm;

    public UI(DataManager dm){
        this.dm = dm;
    }

    public void HomeScreen(){
        boolean in = true;
        while(in){
            System.out.println("""
                    Choose from following options:
                    1) Search for customer order history
                    2) Search for sales by year
                    3) Search for sales by category
                    0) Exit
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1-> {
                    System.out.println("Enter the customer ID you want to check the order history of:\n");
                    String id = scanner.nextLine();
                    dm.custOrderHistory(id);
                }
                case 2-> {
                    System.out.println("Enter the start date in ISO format:");
                    LocalDate startDate = LocalDate.parse(scanner.nextLine());
                    System.out.println("Enter the end date in ISO format:");
                    LocalDate endDate = LocalDate.parse(scanner.nextLine());
                    dm.salesByYear(startDate, endDate);
                }
                case 3-> {
                    System.out.println("Enter the category:\n");
                    String category = scanner.nextLine();
                    System.out.println("Enter the order year:\n");
                    int year = Integer.parseInt(scanner.nextLine());
                    dm.salesByCategory(category, year);
                }
                case 0-> {
                    System.out.println("Exiting program...Good bye!");
                    in = false;
                }
            }
        }
    }
}
