import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Fibonacci extends JFrame {

    // Textboxes for user input and program output
    private JTextField inputN;
    private JTextField output;

    public Fibonacci() {
        super("Basic Application Example");

        // We are using absolute layout (manual placement of components)
        setLayout(null);

        // Main title
        JLabel title = new JLabel("Fibonacci Numbers");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(80, 10, 400, 40);
        add(title);

        // Description of Fibonacci sequence
        JLabel desc = new JLabel("The first nine fibonacci numbers are: 1, 1, 2, 3, 5, 8, 13, 21, 34");
        desc.setBounds(40, 60, 400, 25);
        add(desc);

        // Ask user for which Fibonacci number they want
        JLabel ask = new JLabel("Enter the fibonacci term you would like to see:");
        ask.setBounds(50, 100, 300, 25);
        add(ask);

        // Input box for the term (n)
        inputN = new JTextField();
        inputN.setBounds(330, 100, 50, 25);
        add(inputN);

        // Button to trigger calculation
        JButton calculate = new JButton("Find the Fibonacci Number");
        calculate.setBounds(150, 140, 200, 30);
        add(calculate);

        // Output box where answer will appear
        output = new JTextField();
        output.setBounds(70, 190, 350, 30);
        output.setEditable(false);  // User shouldn't edit output
        add(output);

        // When button is clicked, calculate Fibonacci number
        calculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int n = Integer.parseInt(inputN.getText());
                int fib = fibonacci(n);
                output.setText("Fibonacci number " + n + " is " + fib + ".");
            }
        });

        // Window settings
        setSize(500, 300);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }


    public int fibonacci(int n) {
        if (n == 1 || n == 2) // Base cases
            return 1;
        // Recursive call for all n > 2
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        new Fibonacci();
    }
}
