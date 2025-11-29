package Repository;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import entity.Vehicle;
import utility.Vehicle_Utility;

public class MainVehicle {



    public static void getdata() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Vehicle Registration System ---");
            System.out.println("1. Add vehicle");
            System.out.println("2. Search by model");
            System.out.println("3. Search by registration year");
            System.out.println("4. Update vehicle number by ID");
            System.out.println("5. Delete vehicle by ID");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();   

            switch (ch) {

            case 1:   // Add
                System.out.print("Owner Name: ");
                String owner = sc.nextLine();
                System.out.print("Vehicle Number: ");
                String vnum = sc.nextLine();
                System.out.print("Model: ");
                String model = sc.nextLine();
                System.out.print("Registration Year: ");
                int year = sc.nextInt();

                Vehicle v = new Vehicle(owner, vnum, model, year);
                Session s1 = Vehicle_Utility.getSessionFactory().openSession();
                Transaction t1 = s1.beginTransaction();
                s1.persist(v);
                t1.commit();
                s1.close();
                System.out.println("✔ Vehicle added with ID: " + v.getId());
                break;

            case 2:   // Search by model
                System.out.print("Enter model: ");
                String m = sc.nextLine();
                Session s2 = Vehicle_Utility.getSessionFactory().openSession();
                Query<Vehicle> q1 = s2.createQuery("from Vehicle where model like :x", Vehicle.class);
                q1.setParameter("x", "%" + m + "%");
                List<Vehicle> list1 = q1.list();
                list1.forEach(System.out::println);
                s2.close();
                break;

            case 3:   // Search by year
                System.out.print("Enter year: ");
                int y = sc.nextInt();
                Session s3 = Vehicle_Utility.getSessionFactory().openSession();
                Query<Vehicle> q2 = s3.createQuery("from Vehicle where registrationYear = :y", Vehicle.class);
                q2.setParameter("y", y);
                List<Vehicle> list2 = q2.list();
                list2.forEach(System.out::println);
                s3.close();
                break;

            case 4:   // Update number
                System.out.print("Enter vehicle ID: ");
                int uid = sc.nextInt();
                sc.nextLine();
                System.out.print("New vehicle number: ");
                String newNum = sc.nextLine();

                Session s4 = Vehicle_Utility.getSessionFactory().openSession();
                Transaction t4 = s4.beginTransaction();
                Vehicle obj = s4.get(Vehicle.class, uid);
                if (obj != null) {
                    obj.setVehicleNumber(newNum);
                    t4.commit();
                    System.out.println("✔ Updated successfully");
                } else {
                    System.out.println("❌ ID not found");
                    t4.rollback();
                }
                s4.close();
                break;

            case 5:   // Delete
                System.out.print("Enter vehicle ID: ");
                int did = sc.nextInt();
                Session s5 = Vehicle_Utility.getSessionFactory().openSession();
                Transaction t5 = s5.beginTransaction();
                Vehicle del = s5.get(Vehicle.class, did);
                if (del != null) {
                    s5.remove(del);
                    t5.commit();
                    System.out.println("✔ Deleted successfully");
                } else {
                    System.out.println("❌ ID not found");
                    t5.rollback();
                }
                s5.close();
                break;

            case 6:
                System.out.println("Goodbye!");
                sc.close();
                Vehicle_Utility.shutdown();
                return;

            default:
                System.out.println("❌ Invalid choice");
            }
        }
    }


}
