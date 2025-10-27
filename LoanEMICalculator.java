import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Loan {
    private double principal;
    private double annualRate;
    private int years;

    public Loan(double principal, double annualRate, int years) {
        this.principal = principal;
        this.annualRate = annualRate;
        this.years = years;
    }

    public double calculateEMI() {
        double monthlyRate = (annualRate / 12) / 100;
        int months = years * 12;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) /
                (Math.pow(1 + monthlyRate, months) - 1);
    }

    public double totalPayment() {
        return calculateEMI() * years * 12;
    }

    public double totalInterest() {
        return totalPayment() - principal;
    }
}

public class LoanEMICalculator extends JFrame {
    JTextField amountField, rateField, yearsField;
    JLabel emiLabel, totalLabel, interestLabel;

    public LoanEMICalculator() {
        // Frame setup
        setTitle("💰 Loan EMI Calculator");
        setSize(600, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background gradient panel
        JPanel bgPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, new Color(30, 136, 229),
                        0, getHeight(), new Color(144, 202, 249));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bgPanel.setLayout(null);
        bgPanel.setBounds(0, 0, 600, 500);
        add(bgPanel);

        // Title
        JLabel title = new JLabel("Loan EMI Calculator");
        title.setBounds(130, 20, 400, 50);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        bgPanel.add(title);

        // Icon or Image (optional)
        JLabel icon = new JLabel(new ImageIcon("https://cdn-icons-png.flaticon.com/512/3135/3135706.png"));
        icon.setBounds(20, 20, 64, 64);
        bgPanel.add(icon);

        // Input Card Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(null);
        inputPanel.setBounds(80, 100, 440, 180);
        inputPanel.setBackground(new Color(255, 255, 255, 220));
        inputPanel.setBorder(BorderFactory.createLineBorder(new Color(33, 150, 243), 2, true));
        bgPanel.add(inputPanel);

        JLabel l1 = new JLabel("Loan Amount:");
        JLabel l2 = new JLabel("Interest Rate (%):");
        JLabel l3 = new JLabel("Loan Tenure (Years):");

        l1.setBounds(30, 25, 150, 25);
        l2.setBounds(30, 70, 150, 25);
        l3.setBounds(30, 115, 150, 25);

        amountField = new JTextField();
        rateField = new JTextField();
        yearsField = new JTextField();

        amountField.setBounds(190, 25, 200, 25);
        rateField.setBounds(190, 70, 200, 25);
        yearsField.setBounds(190, 115, 200, 25);

        inputPanel.add(l1); inputPanel.add(l2); inputPanel.add(l3);
        inputPanel.add(amountField); inputPanel.add(rateField); inputPanel.add(yearsField);

        // Buttons
        JButton calcBtn = new JButton("Calculate");
        JButton resetBtn = new JButton("Reset");
        JButton exitBtn = new JButton("Exit");

        calcBtn.setBounds(100, 300, 120, 35);
        resetBtn.setBounds(240, 300, 100, 35);
        exitBtn.setBounds(360, 300, 80, 35);

        JButton[] buttons = {calcBtn, resetBtn, exitBtn};
        for (JButton b : buttons) {
            b.setBackground(new Color(33, 150, 243));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setFont(new Font("Segoe UI", Font.BOLD, 14));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.setBorder(BorderFactory.createEmptyBorder());
            b.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    b.setBackground(new Color(25, 118, 210));
                }
                public void mouseExited(MouseEvent e) {
                    b.setBackground(new Color(33, 150, 243));
                }
            });
            bgPanel.add(b);
        }

        bgPanel.add(calcBtn);
        bgPanel.add(resetBtn);
        bgPanel.add(exitBtn);

        // Result Panel
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(null);
        resultPanel.setBounds(80, 360, 440, 90);
        resultPanel.setBackground(new Color(255, 255, 255, 230));
        resultPanel.setBorder(BorderFactory.createLineBorder(new Color(3, 169, 244), 2, true));
        bgPanel.add(resultPanel);

        emiLabel = new JLabel("EMI: ");
        totalLabel = new JLabel("Total Payment: ");
        interestLabel = new JLabel("Total Interest: ");

        emiLabel.setBounds(30, 15, 400, 20);
        totalLabel.setBounds(30, 40, 400, 20);
        interestLabel.setBounds(30, 65, 400, 20);

        emiLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        interestLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        resultPanel.add(emiLabel);
        resultPanel.add(totalLabel);
        resultPanel.add(interestLabel);

        // Button actions
        calcBtn.addActionListener(e -> calculate());
        resetBtn.addActionListener(e -> reset());
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    void calculate() {
        try {
            double p = Double.parseDouble(amountField.getText());
            double r = Double.parseDouble(rateField.getText());
            int y = Integer.parseInt(yearsField.getText());

            Loan loan = new Loan(p, r, y);
            double emi = loan.calculateEMI();

            emiLabel.setText("EMI: ₹ " + String.format("%.2f", emi));
            totalLabel.setText("Total Payment: ₹ " + String.format("%.2f", loan.totalPayment()));
            interestLabel.setText("Total Interest: ₹ " + String.format("%.2f", loan.totalInterest()));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter valid numeric values!");
        }
    }

    void reset() {
        amountField.setText("");
        rateField.setText("");
        yearsField.setText("");
        emiLabel.setText("EMI: ");
        totalLabel.setText("Total Payment: ");
        interestLabel.setText("Total Interest: ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoanEMICalculator());
    }
}
