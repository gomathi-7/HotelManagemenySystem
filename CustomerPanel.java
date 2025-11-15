package hotel.ui;

import hotel.dao.CustomerDAO;
import hotel.dao.RoomDAO;
import hotel.models.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class CustomerPanel extends JPanel {
    private CustomerDAO dao = new CustomerDAO();
    private RoomDAO roomDAO = new RoomDAO();
    private DefaultTableModel model;
    private JTable table;

    private JTextField txtName, txtContact, txtAddress, txtRoomNo, txtCheckin, txtCheckout;

    public CustomerPanel() {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new Object[]{"ID","Name","Contact","Address","Room No","Checkin","Checkout"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(); form.setLayout(null); form.setPreferredSize(new Dimension(0,140));
        txtName = new JTextField(); txtName.setBounds(10,10,150,25); form.add(txtName);
        txtContact = new JTextField(); txtContact.setBounds(170,10,120,25); form.add(txtContact);
        txtAddress = new JTextField(); txtAddress.setBounds(300,10,270,25); form.add(txtAddress);
        txtRoomNo = new JTextField(); txtRoomNo.setBounds(10,50,100,25); form.add(txtRoomNo);
        txtCheckin = new JTextField(); txtCheckin.setBounds(120,50,120,25); form.add(txtCheckin);
        txtCheckout = new JTextField(); txtCheckout.setBounds(250,50,120,25); form.add(txtCheckout);

        JButton btnAdd = new JButton("Add Customer"); btnAdd.setBounds(400,50,140,25); form.add(btnAdd);
        JButton btnDelete = new JButton("Delete Selected"); btnDelete.setBounds(560,50,150,25); form.add(btnDelete);

        add(form, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addCustomer());
        btnDelete.addActionListener(e -> deleteSelected());

        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Customer> list = dao.listAll();
        for (Customer c : list) model.addRow(new Object[]{c.getId(), c.getName(), c.getContact(), c.getAddress(), c.getRoomNo(), c.getCheckin(), c.getCheckout()});
    }

    private void addCustomer() {
        try {
            String name = txtName.getText().trim();
            String contact = txtContact.getText().trim();
            String address = txtAddress.getText().trim();
            int roomNo = Integer.parseInt(txtRoomNo.getText().trim());
            Date checkin = Date.valueOf(txtCheckin.getText().trim());
            Date checkout = Date.valueOf(txtCheckout.getText().trim());

            if (!roomDAO.isRoomAvailable(roomNo)) {
                JOptionPane.showMessageDialog(this, "Room not available or doesn't exist.");
                return;
            }
            boolean ok = dao.addCustomer(name, contact, address, roomNo, checkin, checkout);
            if (ok) { JOptionPane.showMessageDialog(this, "Customer added and room booked."); refreshTable(); }
            else JOptionPane.showMessageDialog(this, "Failed to add customer.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid room number"); }
    catch (IllegalArgumentException ex) { JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD"); }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row<0) { JOptionPane.showMessageDialog(this, "Select a customer row first"); return; }
        int id = (int) model.getValueAt(row,0);
        int roomNo = (int) model.getValueAt(row,4);
        int conf = JOptionPane.showConfirmDialog(this, "Delete customer id="+id+"? This will free the room.", "Confirm", JOptionPane.YES_NO_OPTION);
        if (conf==JOptionPane.YES_OPTION) {
            boolean ok = dao.deleteCustomer(id, roomNo);
            if (ok) { JOptionPane.showMessageDialog(this, "Deleted and room freed"); refreshTable(); }
            else JOptionPane.showMessageDialog(this, "Failed to delete", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
