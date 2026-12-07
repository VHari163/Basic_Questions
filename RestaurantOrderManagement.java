
import java.util.ArrayList;
import java.util.Scanner;

class MenuItem {

    private int itemId;
    private String itemName;
    private double price;

    MenuItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public void displayItem() {
        System.out.println(itemId + "  " + itemName + "  Rs." + price);
    }
}

class Customer {

    private int customerId;
    private String customerName;
    private String phone;

    Customer(int customerId, String customerName, String phone) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phone = phone;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void displayCustomer() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Phone         : " + phone);
    }
}

class Order {

    private int orderId;
    private Customer customer;

    private ArrayList<MenuItem> orderItems;

    Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        orderItems = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        orderItems.add(item);
        System.out.println(item.getItemName() + " added to order.");
    }

    public double calculateTotal() {

        double total = 0;

        for (MenuItem item : orderItems) {
            total += item.getPrice();
        }

        return total;
    }

    public double calculateDiscount() {

        double total = calculateTotal();

        if (total >= 1000) {
            return total * 0.10;
        }

        return 0;
    }

    public double calculateFinalBill() {
        return calculateTotal() - calculateDiscount();
    }

    public void displayOrder() {

        System.out.println("\n========== ORDER DETAILS ==========");

        System.out.println("Order ID : " + orderId);

        customer.displayCustomer();

        System.out.println("\nOrdered Items:");

        for (MenuItem item : orderItems) {
            System.out.println(
                item.getItemName() + " - Rs." + item.getPrice()
            );
        }

        System.out.println("-----------------------------------");

        System.out.println("Total Amount : Rs." + calculateTotal());

        System.out.println("Discount     : Rs." + calculateDiscount());

        System.out.println("Final Bill   : Rs." + calculateFinalBill());

        System.out.println("===================================");
    }
}

class Restaurant {

    private String restaurantName;

    private ArrayList<MenuItem> menuItems;

    Restaurant(String restaurantName) {
        this.restaurantName = restaurantName;
        menuItems = new ArrayList<>();
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public void displayMenu() {

        System.out.println("\n========== " + restaurantName + " ==========");

        System.out.println("ID   Item Name       Price");

        for (MenuItem item : menuItems) {
            item.displayItem();
        }
    }

    public MenuItem findMenuItem(int itemId) {

        for (MenuItem item : menuItems) {

            if (item.getItemId() == itemId) {
                return item;
            }
        }

        return null;
    }
}

public class RestaurantOrderManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating restaurant
        Restaurant restaurant = new Restaurant("Hari's Restaurant");

        // Adding menu items
        restaurant.addMenuItem(new MenuItem(1, "Pizza", 250));
        restaurant.addMenuItem(new MenuItem(2, "Burger", 150));
        restaurant.addMenuItem(new MenuItem(3, "Biryani", 300));
        restaurant.addMenuItem(new MenuItem(4, "Fried Rice", 200));
        restaurant.addMenuItem(new MenuItem(5, "Ice Cream", 100));
        restaurant.addMenuItem(new MenuItem(6, "Family Combo", 500));

        // Creating customer
        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(
            customerId, customerName, phone
        );

        // Creating order
        Order order = new Order(101, customer);

        int choice;

        do {

            restaurant.displayMenu();

            System.out.println("\n1. Add Item");
            System.out.println("2. View Order");
            System.out.println("3. Generate Final Bill");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Item ID: ");
                    int itemId = sc.nextInt();

                    MenuItem item = restaurant.findMenuItem(itemId);

                    if (item != null) {
                        order.addItem(item);
                    } else {
                        System.out.println("Invalid Item ID!");
                    }

                    break;

                case 2:

                    order.displayOrder();

                    break;

                case 3:

                    order.displayOrder();

                    System.out.println("\nOrder placed successfully!");

                    choice = 4;

                    break;

                case 4:

                    System.out.println("Thank you for visiting!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 4);

        sc.close();
    }
}
