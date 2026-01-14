import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class cMainUI extends JFrame {
    private JTextField txtId, txtName, txtPrice, txtQty, txtCategory;
    private JButton btnAdd, btnUpdate, btnDelete, btnView;

    public cMainUI() {
        setTitle("Computer Shop Inventory Management");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));

        // UI Components
        add(new JLabel("Product ID:"));
        txtId = new JTextField(); add(txtId);

        add(new JLabel("Product Name:"));
        txtName = new JTextField(); add(txtName);

        add(new JLabel("Price:"));
        txtPrice = new JTextField(); add(txtPrice);

        add(new JLabel("Quantity:"));
        txtQty = new JTextField(); add(txtQty);

        add(new JLabel("Category:"));
        txtCategory = new JTextField(); add(txtCategory);

        // Buttons
        btnAdd = new JButton("Add Product");
        btnUpdate = new JButton("Update Product");
        btnDelete = new JButton("Delete Product");
        btnView = new JButton("View Products");

        add(btnAdd); add(btnUpdate);
        add(btnDelete); add(btnView);
   
        btnAdd.addActionListener(e -> addProduct());
        

        setLocationRelativeTo(null);
    }

   private void addProduct() {
    Connection con = DBConnection.connect();
    
    if (con == null) {
        JOptionPane.showMessageDialog(this, "Database is not connected.");
        return; 
    }

    try {
        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);
    
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
    }
}

    public static void main(String[] args) {
        new MainUI().setVisible(true);
    }
}