import javax.swing.*;
import java.awt.*;


public class prueba {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Formulario");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel form = new JPanel(new java.awt.GridLayout(2, 2, 5, 5));
            form.add(new JLabel("Nombre:"));
            JTextField nombre = new JTextField();
            form.add(nombre);
            form.add(new JLabel("Email:"));
            JTextField email = new JTextField();
            form.add(email);

            JButton boton = new JButton("Enviar");
            boton.addActionListener(e -> {
                String msg = "Nombre: " + nombre.getText() + "\nEmail: " + email.getText();
                JOptionPane.showMessageDialog(frame, msg, "Datos", JOptionPane.INFORMATION_MESSAGE);
            });

            frame.getContentPane().setLayout(new BorderLayout(10,10));
            frame.getContentPane().add(form, BorderLayout.CENTER);
            JPanel bottom = new JPanel();
            bottom.add(boton);
            frame.getContentPane().add(bottom, BorderLayout.SOUTH);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}