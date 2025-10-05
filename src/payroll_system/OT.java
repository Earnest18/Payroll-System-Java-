/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payroll_system;

import java.awt.Color;
import java.awt.Component;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

class OT extends DefaultTableCellRenderer {
    public static ArrayList<Integer> cell = new ArrayList<>(); // Rows to color

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        label.setOpaque(true); // Required to show background color
        label.setIcon(null);
        label.setText(value == null ? "" : value.toString());

        if (value instanceof ImageIcon) {
            label.setIcon((ImageIcon) value);
            label.setText(""); // Show only icon
        }

        if (cell.contains(row) && !isSelected) {
            label.setBackground(new Color(0x90EE90)); // Light green
            label.setForeground(Color.BLACK);
        } else {
            label.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);
            label.setForeground(isSelected ? table.getSelectionForeground() : Color.BLACK);
        }

        return label;
    }
}
