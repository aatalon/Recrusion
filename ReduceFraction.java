import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ReduceFraction extends JFrame {

    // Textboxes for numerator, denominator, and output
    private JTextField numerator;
    private JTextField denominator;
    private JTextField output;

    public ReduceFraction() {
        super("Basic Application Example");

        setLayout(null);

        // Title text
        JLabel title = new JLabel("FRACTION REDUCER");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(100, 10, 350, 40);
        add(title);

        // Input for numerator
        JLabel numLabel = new JLabel("Enter the Numerator:");
        numLabel.setBounds(40, 80, 200, 25);
        add(numLabel);

        numerator = new JTextField();
        numerator.setBounds(200, 80, 80, 25);
        add(numerator);

        // Input for denominator
        JLabel denLabel = new JLabel("Enter the Denominator:");
        denLabel.setBounds(40, 120, 200, 25);
        add(denLabel);

        denominator = new JTextField();
        denominator.setBounds(200, 120, 80, 25);
        add(denominator);

        // Button that triggers reduction
        JButton calc = new JButton("Reduce Fraction to Lowest Terms");
        calc.setBounds(100, 170, 280, 30);
        add(calc);

        // Output text box
        output = new JTextField();
        output.setBounds(60, 220, 350, 30);
        output.setEditable(false);
        add(output);

        // When button clicked: reduce the fraction
        calc.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int num = Integer.parseInt(numerator.getText());
                int den = Integer.parseInt(denominator.getText());

                // Use recursive GCD to reduce the fraction
                int g = gcd(num, den);

                output.setText(num + "/" + den + " in lowest terms is " + (num / g) + "/" + (den / g));
            }
        });

        // Window settings
        setSize(500, 330);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }


    public int gcd(int a, int b) {
        if (b == 0)
            return a;  // Base case: GCD found
        return gcd(b, a % b); // Recursive call
    }

    public static void main(String[] args) {
        new ReduceFraction();
    }
}
