import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FinanceGUI extends JFrame implements ActionListener {

    JTextField amountField, categoryField;
    JLabel balanceLabel;
    JButton incomeBtn, expenseBtn;
    DefaultTableModel tableModel;
    FinanceController controller;

    public FinanceGUI() {

        Account account = new Account("Main", 0);
        TransactionManager manager = new TransactionManager();
        BudgetManager budget = new BudgetManager(1000);
        controller = new FinanceController(account, manager, budget);

        setTitle("SmartFinance Pro");
        setSize(650, 500);
        setLayout(new BorderLayout(10,10));

        Color bgColor = new Color(30,30,30);      
        Color panelColor = new Color(45,45,45);   
        Color textColor = Color.WHITE;

        
        JPanel mainPanel = new JPanel(new BorderLayout(15,15));
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));

        JPanel inputCard = new JPanel(new BorderLayout(10,10));
        inputCard.setBackground(panelColor);

   
        inputCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));

     
        JPanel formPanel = new JPanel(new GridLayout(2,2,10,10));
        formPanel.setBackground(panelColor);

     
        JLabel amountLabel = new JLabel("Amount:");
        JLabel categoryLabel = new JLabel("Category:");
        amountLabel.setForeground(textColor);
        categoryLabel.setForeground(textColor);

        amountField = new JTextField();
        categoryField = new JTextField();

        amountField.setBackground(new Color(60,60,60));
        categoryField.setBackground(new Color(60,60,60));

        amountField.setForeground(textColor);
        categoryField.setForeground(textColor);

        formPanel.add(amountLabel);
        formPanel.add(amountField);
        formPanel.add(categoryLabel);
        formPanel.add(categoryField);

    
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        btnPanel.setBackground(panelColor);

        incomeBtn = new JButton("Add Income");
        expenseBtn = new JButton("Add Expense");

     
        incomeBtn.setBackground(new Color(0,153,76));
        expenseBtn.setBackground(new Color(204,0,0));

        incomeBtn.setForeground(Color.WHITE);
        expenseBtn.setForeground(Color.WHITE);

        btnPanel.add(incomeBtn);
        btnPanel.add(expenseBtn);

        inputCard.add(formPanel, BorderLayout.CENTER);
        inputCard.add(btnPanel, BorderLayout.SOUTH);

   
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Category");
        tableModel.addColumn("Amount");

        JTable table = new JTable(tableModel);
        table.setRowHeight(22);

        JScrollPane scroll = new JScrollPane(table);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(panelColor);

        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));

        tableCard.add(scroll, BorderLayout.CENTER);

     
        balanceLabel = new JLabel("Balance: 0");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        balanceLabel.setForeground(Color.CYAN);

        JPanel balanceCard = new JPanel(new BorderLayout());
        balanceCard.setBackground(panelColor);

        balanceCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));

        balanceCard.add(balanceLabel, BorderLayout.CENTER);

    
        mainPanel.add(inputCard, BorderLayout.NORTH);
        mainPanel.add(tableCard, BorderLayout.CENTER);
        mainPanel.add(balanceCard, BorderLayout.SOUTH);

        add(mainPanel);

        
        incomeBtn.addActionListener(this);
        expenseBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


    public void actionPerformed(ActionEvent e) {

        try {
            double amount = Double.parseDouble(amountField.getText());
            String category = categoryField.getText();

            Transaction t;

            if (e.getSource() == incomeBtn) {
                t = new Income(amount, category);
            } else {
                t = new Expense(amount, category);
            }

            
            double balance = controller.processTransaction(t);

         
            if (t instanceof Expense) {
                tableModel.addRow(new Object[]{category, -amount});
            } else {
                tableModel.addRow(new Object[]{category, amount});
            }

            
            balanceLabel.setText("Balance: " + balance);

           
            if (t instanceof Expense && controller.isBudgetExceeded()) {
                JOptionPane.showMessageDialog(this, "Budget exceeded!");
            }

           
            amountField.setText("");
            categoryField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }
}