
package AtmInterface;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMmachine extends JFrame{

    private Useraccountdata account;
    private JTextField inputamount;
    private JTextArea display;

    public ATMmachine(Useraccountdata userAcc) {
        this.account = userAcc;
        setupInterface();
    }

    private void setupInterface() {
        setTitle("ATM Machine");
        setSize(420, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel heading = new JLabel("ATM Interface", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBounds(90, 10, 230, 40);
        add(heading);

        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        amountLabel.setBounds(40, 70, 120, 30);
        add(amountLabel);

        inputamount = new JTextField();
        inputamount.setBounds(160, 70, 200, 30);
        add(inputamount);

        JButton depositBtn = new JButton("Deposit");
        depositBtn.setBounds(40, 130, 140, 40);
        depositBtn.setBackground(new Color(178,223,219));
        add(depositBtn);

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(220, 130, 140, 40);
        withdrawBtn.setBackground(new Color(178,223,219));
        add(withdrawBtn);

        JButton balanceBtn = new JButton("Check Balance");
        balanceBtn.setBounds(120, 190, 160, 40);
        withdrawBtn.setBackground(new Color(178,223,219));
        add(balanceBtn);

        display = new JTextArea();
        display.setEditable(false);
        JScrollPane scroll = new JScrollPane(display);
        scroll.setBounds(40, 250, 320, 110);
        add(scroll);

        depositBtn.addActionListener(e -> performDeposit());
        withdrawBtn.addActionListener(e -> performWithdraw());
        balanceBtn.addActionListener(e -> showBalance());
    }

    private void performDeposit() {
        double amount = getEnteredAmount();
        if (amount <= 0) {
            display.append("please Enter a valid deposit amount.\n");
            return;
        }

        account.deposit(amount);
        display.append("Successfully deposited: ₹" + amount + "\n");
        showBalance();
    }

    private void performWithdraw() {
        double amount = getEnteredAmount();
        if (amount <= 0) {
            display.append("please Enter a valid withdrawal amount.\n");
            return;
        }

        if (account.withdraw(amount)) {
            display.append("your Withdrawal successful: ₹" + amount + "\n");
        } else {
            display.append(" Insufficient balance  Withdrawal failed.\n");
        }
        showBalance();
    }

    private void showBalance() {
        display.append("Current Balance: ₹" + account.getBalance() + "\n");
    }

    private double getEnteredAmount() {
        try {
            return Double.parseDouble(inputamount.getText());
        } catch (Exception e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        Useraccountdata acc = new Useraccountdata(2000);
        new ATMmachine(acc).setVisible(true);
    }
}


