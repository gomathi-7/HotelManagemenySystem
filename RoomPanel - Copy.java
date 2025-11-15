package hotel.ui;

import hotel.dao.RoomDAO;
import hotel.models.Room;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RoomPanel extends JPanel {
    private RoomDAO dao = new RoomDAO();
    private DefaultTableModel model;
    private JTable table;
    private JTextField txtNo, txtType, txtPrice;

    public RoomPanel() {
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"Room No","Type","Price","Status"}, 0) {
            public boolean isCellEditable(int row,int col){return false;}
        };
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(); form.setLayout(null); form.setPreferredSize(new Dimension(0,120));
        txtNo = new JTextField(); txtNo.setBounds(10,10,100,25); form.add(txtNo);
        txtType = new JTextField(); txtType.setBounds(120,10,150,25); form.add(txtType);
        txtPrice = new JTextField(); txtPrice.setBounds(280,10,100,25); form.add(txtPrice);

        JButton btnAdd = new JButton("Add"); btnAdd.setBounds(400,10,90,25); form.add(btnAdd);
        JButton btnUpdate = new JButton("Update"); btnUpdate.setBounds(500,10,90,25); form.add(btnUpdate);
        JButton btnDelete = new JButton("Delete"); btnDelete.setBounds(600,10,90,25); form.add(btnDelete);
        JButton btnBook = new JButton("Book"); btnBook.setBounds(400,50,90,25); form.add(btnBook);
        JButton btnRelease = new JButton("Release"); btnRelease.setBounds(500,50,90,25); form.add(btnRelease);

        add(form, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addRoom());
        btnUpdate.addActionListener(e -> updateRoom());
        btnDelete.addActionListener(e -> deleteRoom());
        btnBook.addActionListener(e -> changeStatus("booked"));
        btnRelease.addActionListener(e -> changeStatus("available"));

        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Room> list = dao.listAll();
        for (Room r : list) model.addRow(new Object[]{r.getRoomNo(), r.getType(), r.getPrice(), r.getStatus()});
    }

    private void addRoom() {
        try {
            int no = Integer.parseInt(txtNo.getText().trim());
            String type = txtType.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            if (type.isEmpty()) { JOptionPane.showMessageDialog(this, "Type required"); return; }
            boolean ok = dao.addRoom(no,type,price);
            if (ok) { JOptionPane.showMessageDialog(this, "Room added"); refreshTable(); }
            else JOptionPane.showMessageDialog(this, "Failed to add (maybe exists)", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid number/price"); }
    }

    private void updateRoom() {
        try {
            int no = Integer.parseInt(txtNo.getText().trim());
            String type = txtType.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            boolean ok = dao.updateRoom(no,type,price);
            if (ok) { JOptionPane.showMessageDialog(this, "Updated"); refreshTable(); }
            else JOptionPane.showMessageDialog(this, "Failed to update", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid number/price"); }
    }

    private void deleteRoom() {
        try {
            int no = Integer.parseInt(txtNo.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this, "Delete room " + no + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm==JOptionPane.YES_OPTION) {
                boolean ok = dao.deleteRoom(no);
                if (ok) { JOptionPane.showMessageDialog(this, "Deleted"); refreshTable(); }
                else JOptionPane.showMessageDialog(this, "Failed to delete", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid room number"); }
    }

    private void changeStatus(String status) {
        try {
            int no = Integer.parseInt(txtNo.getText().trim());
            boolean ok = dao.setStatus(no, status);
            if (ok) { JOptionPane.showMessageDialog(this, "Status changed"); refreshTable(); }
            else JOptionPane.showMessageDialog(this, "Failed to change status", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Invalid room number"); }
    }
}
