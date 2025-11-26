import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NChooseR extends JFrame {

    // Text inputs for r and n
    private JTextField inputR;
    private JTextField inputN;

    // Output textbox for displaying the result
    private JTextField output;

    public NChooseR() {
        super("Basic Application Example");

        setLayout(null);

        // Main title
        JLabel title = new JLabel("n Choose r");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(150, 10, 300, 40);
        add(title);

        // Short explanation of what the program does
        JLabel desc = new JLabel("This program calculates the number of ways r objects can be chosen from n objects");
        desc.setBounds(20, 50, 450, 25);
        add(desc);

        // Input label for r
        JLabel rLabel = new JLabel("Enter the number of objects to choose:");
        rLabel.setBounds(30, 90, 250, 25);
        add(rLabel);

        inputR = new JTextField();
        inputR.setBounds(300, 90, 50, 25);
        add(inputR);

        // Input label for n
        JLabel nLabel = new JLabel("Enter the number of objects to choose from:");
        nLabel.setBounds(30, 130, 300, 25);
        add(nLabel);

        inputN = new JTextField();
        inputN.setBounds(300, 130, 50, 25);
        add(inputN);

        // Button that calculates nCr
        JButton calculate = new JButton("Calculate the Number of Ways");
        calculate.setBounds(110, 170, 260, 30);
        add(calculate);

        // Output text field
        output = new JTextField();
        output.setBounds(100, 220, 280, 30);
        output.setEditable(false);
        add(output);

        // When the button is pressed, calculate nCr
        calculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int r = Integer.parseInt(inputR.getText());
                int n = Integer.parseInt(inputN.getText());

                // Use recursive factorial to compute nCr
                int ways = nCr(n, r);
                output.setText("There are " + ways + " ways.");
            }
        });

        // Window settings
        setSize(500, 320);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }


    public int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;  // Base case
        return n * factorial(n - 1); // Recursive call
    }

    // Formula: nCr = n! / (r! (n-r)!)
    public int nCr(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }

    public static void main(String[] args) {
        new NChooseR();
    }
}

