import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {
    private User user;
    private AccountDAO accountDAO = new AccountDAO();
    private ServicesDAO servicesDAO = new ServicesDAO();

    public DashboardFrame(User user) {
        this.user = user;
        setTitle("Internet Banking Dashboard - " + user.getName());
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create tabbed pane
        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Account Info", createAccountInfoPanel());
        tabs.add("Fund Transfer", createFundTransferPanel());
        tabs.add("Bill Payment", createBillPaymentPanel());
        tabs.add("Investments", createInvestmentPanel());
        tabs.add("Loan Services", createLoanPanel());
        tabs.add("Card Services", createCardPanel());
        tabs.add("Requests", createRequestPanel());

        // Add the tabbed pane to the frame
        add(tabs, BorderLayout.CENTER);
    }

    // ✅ Account Info
    private JPanel createAccountInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        Account acc = accountDAO.getAccount(user.getUserId());
        if (acc == null) {
            acc = accountDAO.createAccount(user.getUserId());
        }

        JTextArea info = new JTextArea(
            "Account Number: " + acc.getAccountNo() +
            "\nAccount Holder: " + user.getName() +
            "\nBalance: ₹" + acc.getBalance()
        );
        info.setEditable(false);
        info.setFont(new Font("Monospaced", Font.PLAIN, 14));
        panel.add(new JScrollPane(info), BorderLayout.CENTER);
        return panel;
    }

    // ✅ Fund Transfer
    private JPanel createFundTransferPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        JTextField toField = new JTextField();
        JTextField amtField = new JTextField();
        JButton sendBtn = new JButton("Transfer");

        panel.add(new JLabel("To User ID:"));
        panel.add(toField);
        panel.add(new JLabel("Amount (₹):"));
        panel.add(amtField);
        panel.add(new JLabel(""));
        panel.add(sendBtn);

        sendBtn.addActionListener(e -> {
            try {
                String to = toField.getText().trim();
                double amt = Double.parseDouble(amtField.getText());
                if (accountDAO.transfer(user.getUserId(), to, amt)) {
                    JOptionPane.showMessageDialog(this, "Transfer Successful!");
                } else {
                    JOptionPane.showMessageDialog(this, "Transfer Failed! Check details or balance.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });
        return panel;
    }

    // ✅ Bill Payment
    private JPanel createBillPaymentPanel() {
        JPanel panel = new JPanel();
        JButton payBtn = new JButton("Pay Electricity Bill ₹500");
        panel.add(payBtn);
        payBtn.addActionListener(e -> {
            if (accountDAO.deduct(user.getUserId(), 500)) {
                JOptionPane.showMessageDialog(this, "Bill Paid Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient Balance!");
            }
        });
        return panel;
    }

    // ✅ Investment
    private JPanel createInvestmentPanel() {
        JPanel panel = new JPanel();
        JButton investBtn = new JButton("Invest ₹1000 in Mutual Fund");
        panel.add(investBtn);
        investBtn.addActionListener(e -> {
            if (accountDAO.deduct(user.getUserId(), 1000)) {
                servicesDAO.addInvestment(user.getUserId(), "Mutual Fund", 1000);
                JOptionPane.showMessageDialog(this, "Investment Successful!");
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient Balance!");
            }
        });
        return panel;
    }

    // ✅ Loan Services
    private JPanel createLoanPanel() {
        JPanel panel = new JPanel();
        JButton reqBtn = new JButton("Apply for ₹5000 Loan");
        panel.add(reqBtn);
        reqBtn.addActionListener(e -> {
            servicesDAO.addLoanRequest(user.getUserId(), 5000);
            JOptionPane.showMessageDialog(this, "Loan Request Submitted!");
        });
        return panel;
    }

    // ✅ Card Services
    private JPanel createCardPanel() {
        JPanel panel = new JPanel();
        JButton cardBtn = new JButton("Request New Debit Card");
        panel.add(cardBtn);
        cardBtn.addActionListener(e -> {
            servicesDAO.addCardRequest(user.getUserId());
            JOptionPane.showMessageDialog(this, "Card Request Submitted!");
        });
        return panel;
    }

    // ✅ Requests
    private JPanel createRequestPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea area = new JTextArea();
        area.setEditable(false);

        List<String> reqs = servicesDAO.getRequests(user.getUserId());
        if (reqs.isEmpty()) {
            area.setText("No service requests found.");
        } else {
            for (String r : reqs) {
                area.append(r + "\n");
            }
        }
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        return panel;
    }
}
