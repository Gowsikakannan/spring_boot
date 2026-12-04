import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter cache capacity: ");
        int capacity = scanner.nextInt();

        LRUCache cache;
        try {
            cache = new LRUCache(capacity);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            scanner.close();
            return;
        }

        while (true) {
            System.out.println("\n--- LRU Cache Menu ---");
            System.out.println("1. Put (key, value)");
            System.out.println("2. Get (key)");
            System.out.println("3. Display cache");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter key: ");
                    int key = scanner.nextInt();
                    System.out.print("Enter value: ");
                    int value = scanner.nextInt();
                    cache.put(key, value);
                    System.out.println("Item added/updated.");
                    break;
                case 2:
                    System.out.print("Enter key: ");
                    int searchKey = scanner.nextInt();
                    int result = cache.get(searchKey);
                    System.out.println(result == -1 ? "Key not found." : "Value: " + result);
                    break;
                case 3:
                    cache.display();
                    break;
                case 4:
                    System.out.println("Exiting LRU Cache.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
