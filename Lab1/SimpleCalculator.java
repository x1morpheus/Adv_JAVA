import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField num1, num2, result;
    JButton add, sub, mul, div;

    public SimpleCalculator() {
        setTitle("Java Calculator");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        num1 = new JTextField();
        num2 = new JTextField();
        result = new JTextField();
        result.setEditable(false);

        add = new JButton("Add");
        sub = new JButton("Subtract");
        mul = new JButton("Multiply");
        div = new JButton("Divide");

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        add(new JLabel("Number 1:"));
        add(num1);
        add(new JLabel("Number 2:"));
        add(num2);

        add(add);
        add(sub);
        add(mul);
        add(div);

        add(new JLabel("Result:"));
        add(result);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(num1.getText());
            double b = Double.parseDouble(num2.getText());
            double res = 0;

            if (e.getSource() == add)
                res = a + b;
            else if (e.getSource() == sub)
                res = a - b;
            else if (e.getSource() == mul)
                res = a * b;
            else if (e.getSource() == div) {
                if (b == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero");
                    return;
                }
                res = a / b;
            }

            result.setText(String.valueOf(res));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers");
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}
