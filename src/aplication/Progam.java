package aplication;

import entities.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Progam {
    static void main(String[] args) throws ParseException {
            Scanner sc = new Scanner(System.in);
            Locale.setDefault(Locale.US);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("Enter client data: ");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.next();
            System.out.print("Birth date (dd/MM/yyyy): ");
            Date birthDate = sdf.parse(sc.next());

            Client client = new Client(name, email, birthDate);

            System.out.println("Enter order data: ");
            System.out.print("Status: ");
            OrderStatus orderStatus = OrderStatus.valueOf(sc.next());

            Order order = new Order(new Date() , orderStatus , client);

            System.out.println("How many items in this order?: ");

            int N = sc.nextInt();

            for (int i=0; i<N; i++){
                System.out.println("Enter #" +  (i+1) + " item data : ");
               System.out.println("Product name: ");
               sc.nextLine();
               String productName = sc.nextLine();
               System.out.println("Product price: ");
               double productPrice = sc.nextDouble();
               System.out.println("Product quantity: ");
               int productQuantity = sc.nextInt();

               Product product = new Product(productName , productPrice);

               OrdemItem item = new OrdemItem(productQuantity , productPrice , product);

               order.addItem(item);

            }
            System.out.println();
            System.out.println(order);











        }
}