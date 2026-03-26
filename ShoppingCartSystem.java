import java.sql.*;
import java.util.Scanner;

public class ShoppingCartSystem {

    static Scanner sc = new Scanner(System.in);

    // DISPLAY PRODUCTS
    public static void displayProducts() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM product");

            System.out.println("\nAvailable Products:");
            while (rs.next()) {
                System.out.println(rs.getInt("product_id") + " | " +
                        rs.getString("name") + " | Rs." +
                        rs.getDouble("price") + " | Stock: " +
                        rs.getInt("stock"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD TO CART
    public static void addToCart() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int pid = sc.nextInt();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT stock FROM product WHERE product_id=?");
            ps.setInt(1, pid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("stock");

                if (stock >= qty) {

                    PreparedStatement ps2 = con.prepareStatement(
                            "INSERT INTO cart(product_id, quantity) VALUES (?,?)");
                    ps2.setInt(1, pid);
                    ps2.setInt(2, qty);
                    ps2.executeUpdate();

                    PreparedStatement ps3 = con.prepareStatement(
                            "UPDATE product SET stock=stock-? WHERE product_id=?");
                    ps3.setInt(1, qty);
                    ps3.setInt(2, pid);
                    ps3.executeUpdate();

                    System.out.println("Added to cart successfully!");
                } else {
                    System.out.println("Not enough stock!");
                }
            } else {
                System.out.println("Invalid Product ID!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW CART
    public static double viewCart() {

        double total = 0;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT c.cart_id, p.name, p.price, c.quantity " +
                    "FROM cart c JOIN product p ON c.product_id=p.product_id");

            System.out.println("\nYour Cart:");

            while (rs.next()) {

                int cartId = rs.getInt("cart_id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int qty = rs.getInt("quantity");

                double subtotal = price * qty;
                total += subtotal;

                System.out.println(cartId + " | " + name +
                        " | Qty: " + qty +
                        " | Rs." + subtotal);
            }

            System.out.println("Total = Rs." + total);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    // REMOVE ITEM
    public static void removeItem() {
        try {
            Connection con = DBConnection.getConnection();

            viewCart();
            System.out.print("Enter Cart ID to remove: ");
            int cid = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM cart WHERE cart_id=?");
            ps.setInt(1, cid);
            ps.executeUpdate();

            System.out.println("Item removed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GENERATE BILL
    public static void generateBill() {

        double total = viewCart();

        System.out.print("Enter Discount %: ");
        double discountPercent = sc.nextDouble();

        double discount = total * discountPercent / 100;
        double finalAmount = total - discount;

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO orders(total_amount, discount, final_amount) VALUES (?,?,?)");
            ps.setDouble(1, total);
            ps.setDouble(2, discount);
            ps.setDouble(3, finalAmount);
            ps.executeUpdate();

            con.createStatement().executeUpdate("DELETE FROM cart");

            System.out.println("\n===== BILL =====");
            System.out.println("Total: Rs." + total);
            System.out.println("Discount: Rs." + discount);
            System.out.println("Final Amount: Rs." + finalAmount);
            System.out.println("Order Stored Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
