import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class InventoryUI extends JFrame {
    // UI Components
    private JTextField txtName, txtPrice;
    private JButton btnAdd, btnClear;
    private JTextArea displayArea;

    public InventoryUI() {
        setTitle("Computer Shop Inventory System");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // UI Form සාදාගැනීම
        add(new JLabel("Product Name:"));
        txtName = new JTextField(20);
        add(txtName);

        add(new JLabel("Price:"));
        txtPrice = new JTextField(20);
        add(txtPrice);

        btnAdd = new JButton("Add Product");
        add(btnAdd);

        btnClear = new JButton("Clear");
        add(btnClear);

        displayArea = new JTextArea(15, 30);
        add(new JScrollPane(displayArea));

        // Button Action (Event Handling - Requirement 2)
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveToDatabase();
            }
        });

        setVisible(true);
    }

   
    private void saveToDatabase() {
        String name = txtName.getText();
        String priceStr = txtPrice.getText();

    
        try {
            double price = Double.parseDouble(priceStr);
           
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/computer_shop_db", "root", "");
            String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, name);
            pst.setDouble(2, price);

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Product Saved Successfully!");
            displayArea.append("Added: " + name + " - $" + price + "\n");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid price!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new InventoryUI();
    }
}