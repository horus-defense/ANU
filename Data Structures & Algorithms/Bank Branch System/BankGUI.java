import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BankGUI {

    private final BankSystem bank;
    private final JFrame frame;

    private static final Color NAVY = Color.decode("#14263E");
    private static final Color SLATE = Color.decode("#38516D");
    private static final Color BACKGROUND = Color.decode("#F5F7FB");
    private static final Color SURFACE = Color.WHITE;
    private static final Color MUTED = Color.decode("#64748B");
    private static final Color BORDER = Color.decode("#DCE3ED");
    private static final Color SUCCESS = Color.decode("#15803D");
    private static final Color ERROR = Color.decode("#B91C1C");

    public BankGUI() {

        bank = new BankSystem();

        frame = new JFrame("Bank Branch System");
        frame.setSize(1100, 760);
        frame.setMinimumSize(new Dimension(950, 650));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        showMainMenu();

        frame.setVisible(true);
    }

    // ==========================================
    // REUSABLE UI COMPONENTS
    // ==========================================

    private JLabel createLabel(String text, int size,
                               int style, Color color) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", style, size));
        label.setForeground(color);

        return label;
    }

    private JButton createButton(String text, boolean primary) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(primary ? NAVY : SURFACE);
        button.setForeground(primary ? Color.WHITE : NAVY);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 44));

        button.putClientProperty(
                "JButton.buttonType", "roundRect"
        );

        return button;
    }

    private JPanel createVerticalPanel(Color color) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(color);

        return panel;
    }

    private void setPage(JPanel panel) {

        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(SURFACE);

        header.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 0, 1, 0, BORDER
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 32, 20, 32
                        )
                )
        );

        header.add(
                createLabel("BANK / BRANCH",
                        20, Font.BOLD, NAVY),
                BorderLayout.WEST
        );

        header.add(
                createLabel("BRANCH MANAGEMENT SYSTEM",
                        11, Font.PLAIN, MUTED),
                BorderLayout.EAST
        );

        return header;
    }

    private JPanel createWorkspaceCard(
            String title,
            String description,
            String symbol,
            boolean primary,
            Runnable action) {

        JPanel card = createVerticalPanel(
                primary ? NAVY : SURFACE
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(
                                28, 28, 28, 28
                        )
                )
        );

        Color titleColor = primary ? Color.WHITE : NAVY;

        Color descriptionColor = primary
                ? Color.decode("#B9C8DB") : MUTED;

        JLabel icon = createLabel(
                symbol, 34, Font.PLAIN, titleColor
        );

        JLabel cardTitle = createLabel(
                title, 24, Font.BOLD, titleColor
        );

        JLabel cardDescription = createLabel(
                "<html><body style='width:230px'>"
                        + description + "</body></html>",
                14, Font.PLAIN, descriptionColor
        );

        JButton openButton = createButton(
                "Open workspace", !primary
        );

        openButton.addActionListener(e -> action.run());

        icon.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardDescription.setAlignmentX(Component.LEFT_ALIGNMENT);
        openButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(22));
        card.add(cardTitle);
        card.add(Box.createVerticalStrut(10));
        card.add(cardDescription);
        card.add(Box.createVerticalStrut(28));
        card.add(openButton);

        return card;
    }

    private void addNavigationButton(
            JPanel sidebar,
            String text,
            String activePage,
            Runnable action) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        button.setBackground(
                text.equals(activePage) ? SLATE : NAVY
        );

        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 46)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.addActionListener(e -> action.run());

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(6));
    }

    private JPanel createPage(
            String section,
            String title,
            String description) {

        JPanel page = new JPanel(new BorderLayout(0, 24));
        page.setBackground(BACKGROUND);

        page.setBorder(
                BorderFactory.createEmptyBorder(
                        32, 32, 32, 32
                )
        );

        JPanel heading = createVerticalPanel(BACKGROUND);

        heading.add(createLabel(
                section, 11, Font.BOLD, MUTED
        ));

        heading.add(Box.createVerticalStrut(10));

        heading.add(createLabel(
                title, 32, Font.BOLD, NAVY
        ));

        heading.add(Box.createVerticalStrut(8));

        heading.add(createLabel(
                description, 14, Font.PLAIN, MUTED
        ));

        page.add(heading, BorderLayout.NORTH);

        return page;
    }

    private JPanel createFormCard() {

        JPanel card = createVerticalPanel(SURFACE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(
                                28, 28, 28, 28
                        )
                )
        );

        return card;
    }

    private JTextField addInput(
            JPanel form, String labelText) {

        JLabel label = createLabel(
                labelText, 14, Font.BOLD, NAVY
        );

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField field = new JTextField();

        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(450, 44));
        field.setPreferredSize(new Dimension(450, 44));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(label);
        form.add(Box.createVerticalStrut(8));
        form.add(field);
        form.add(Box.createVerticalStrut(20));

        return field;
    }

    private void addFormButton(
            JPanel form, JButton button) {

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 44));

        form.add(button);
        form.add(Box.createVerticalStrut(20));
    }

    private void placeForm(JPanel page, JPanel form) {

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);

        wrapper.add(form, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(BACKGROUND);

        page.add(scroll, BorderLayout.CENTER);
    }

    private JTextArea createOutputArea() {

        JTextArea area = new JTextArea();

        area.setEditable(false);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        area.setForeground(NAVY);
        area.setBackground(SURFACE);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setBorder(
                BorderFactory.createEmptyBorder(
                        16, 16, 16, 16
                )
        );

        return area;
    }

    private void addOutput(
            JPanel form, JTextArea area, int height) {

        JScrollPane scroll = new JScrollPane(area);

        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setPreferredSize(new Dimension(500, height));

        scroll.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, height)
        );

        scroll.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        form.add(scroll);
    }

    private Integer readPositiveInteger(
            JTextField field, String fieldName) {

        try {

            int value = Integer.parseInt(
                    field.getText().trim()
            );

            if (value <= 0) {
                showError(fieldName + " must be greater than zero.");
                return null;
            }

            return value;

        } catch (NumberFormatException e) {

            showError("Enter a valid " + fieldName + ".");
            return null;
        }
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                frame,
                message,
                "Invalid input",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void showResult(
            JTextArea output,
            String message,
            boolean success) {

        output.setForeground(success ? SUCCESS : ERROR);
        output.setText(message);
        output.setCaretPosition(0);
    }

    // Capture output from existing console methods.
    private String captureOutput(Runnable action) {

        PrintStream original = System.out;

        ByteArrayOutputStream buffer =
                new ByteArrayOutputStream();

        PrintStream temporary = new PrintStream(buffer);

        try {

            System.setOut(temporary);
            action.run();

        } finally {

            temporary.flush();
            System.setOut(original);
            temporary.close();
        }

        return buffer.toString();
    }

    // ==========================================
    // MAIN MENU
    // ==========================================

    public void showMainMenu() {

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);

        root.add(createHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(BACKGROUND);

        JPanel content = createVerticalPanel(BACKGROUND);

        JLabel section = createLabel(
                "WORKSPACE ACCESS", 12, Font.BOLD, MUTED
        );

        JLabel title = createLabel(
                "Welcome to your branch.",
                36, Font.BOLD, NAVY
        );

        JLabel subtitle = createLabel(
                "Select a workspace to get started.",
                16, Font.PLAIN, MUTED
        );

        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(section);
        content.add(Box.createVerticalStrut(12));
        content.add(title);
        content.add(Box.createVerticalStrut(8));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(32));

        JPanel cards = new JPanel(
                new GridLayout(1, 2, 20, 0)
        );

        cards.setOpaque(false);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);

        cards.add(createWorkspaceCard(
                "Admin",
                "Manage accounts, transactions and branch operations.",
                "\u25A6",
                true,
                this::showAdminMenu
        ));

        cards.add(createWorkspaceCard(
                "Customer",
                "Join the teller line, check balances and find transactions.",
                "\u25CE",
                false,
                this::showCustomerMenu
        ));

        content.add(cards);
        content.add(Box.createVerticalStrut(24));

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        footer.add(
                createLabel("Bank Branch System / v1.0",
                        12, Font.PLAIN, MUTED),
                BorderLayout.WEST
        );

        JButton exitButton = createButton(
                "Exit application", false
        );

        exitButton.addActionListener(e -> frame.dispose());

        footer.add(exitButton, BorderLayout.EAST);

        content.add(footer);

        center.add(content);

        root.add(center, BorderLayout.CENTER);

        setPage(root);
    }

    // ==========================================
    // WORKSPACE NAVIGATION
    // ==========================================

    private void showWorkspace(
            boolean admin,
            String activePage,
            JPanel content) {

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);

        JPanel sidebar = createVerticalPanel(NAVY);

        sidebar.setPreferredSize(new Dimension(240, 0));

        sidebar.setBorder(
                BorderFactory.createEmptyBorder(
                        28, 16, 20, 16
                )
        );

        JLabel logo = createLabel(
                "BANK / BRANCH",
                20, Font.BOLD, Color.WHITE
        );

        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(40));

        JLabel workspace = createLabel(
                admin ? "ADMIN WORKSPACE"
                        : "CUSTOMER WORKSPACE",
                11, Font.BOLD,
                Color.decode("#B9C8DB")
        );

        workspace.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(workspace);
        sidebar.add(Box.createVerticalStrut(16));

        if (admin) {

            addNavigationButton(
                    sidebar, "Dashboard", activePage,
                    this::showAdminMenu
            );

            addNavigationButton(
                    sidebar, "Open account", activePage,
                    this::openAccountGUI
            );

            addNavigationButton(
                    sidebar, "Close account", activePage,
                    this::closeAccountGUI
            );

            addNavigationButton(
                    sidebar, "View accounts", activePage,
                    this::viewAccountsGUI
            );

            addNavigationButton(
                    sidebar, "Serve customer", activePage,
                    this::serveCustomerGUI
            );

            addNavigationButton(
                    sidebar, "Undo transaction", activePage,
                    this::undoTransactionGUI
            );

        } else {

            addNavigationButton(
                    sidebar, "Overview", activePage,
                    this::showCustomerMenu
            );

            addNavigationButton(
                    sidebar, "Join teller line", activePage,
                    this::joinTellerLineGUI
            );

            addNavigationButton(
                    sidebar, "Check balance", activePage,
                    this::checkBalanceGUI
            );

            addNavigationButton(
                    sidebar, "Find transaction", activePage,
                    this::findTransactionGUI
            );
        }

        sidebar.add(Box.createVerticalGlue());

        addNavigationButton(
                sidebar, "Back to main menu", activePage,
                this::showMainMenu
        );

        root.add(sidebar, BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);

        setPage(root);
    }

    // ==========================================
    // ADMIN DASHBOARD
    // ==========================================

    private JPanel createStatCard(
            String title,
            String value,
            String description) {

        JPanel card = createVerticalPanel(SURFACE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(
                                20, 24, 20, 24
                        )
                )
        );

        card.add(createLabel(
                title, 14, Font.PLAIN, MUTED
        ));

        card.add(Box.createVerticalStrut(12));

        card.add(createLabel(
                value, 32, Font.BOLD, NAVY
        ));

        card.add(Box.createVerticalStrut(8));

        card.add(createLabel(
                description, 12, Font.PLAIN, MUTED
        ));

        return card;
    }

    public void showAdminMenu() {

        JPanel page = createPage(
                "ADMIN / OVERVIEW",
                "Branch overview",
                "Monitor your branch operations."
        );

        String[] stats = bank.dashboard().split("\n");
        String[] values = new String[8];

        for (int i = 0; i < values.length; i++) {

            values[i] = "N/A";

            if (i < stats.length) {

                values[i] = stats[i].substring(
                        stats[i].indexOf(":") + 1
                ).trim();
            }
        }

        JPanel cards = new JPanel(
                new GridLayout(3, 2, 16, 16)
        );

        cards.setOpaque(false);

        cards.add(createStatCard(
                "Total accounts",
                values[0],
                "Registered bank accounts"
        ));

        cards.add(createStatCard(
                "Total balance",
                values[1],
                "Total money in the branch"
        ));

        cards.add(createStatCard(
                "Customers waiting",
                values[2] + " / 3",
                "Front account: " + values[3]
        ));

        cards.add(createStatCard(
                "Undo history",
                values[4] + " / 20",
                "Top transaction: " + values[5]
        ));

        cards.add(createStatCard(
                "Total transactions",
                values[6] + " / 100",
                "Transaction log"
        ));

        cards.add(createStatCard(
                "Reversed transactions",
                values[7],
                "Successfully undone transactions"
        ));

        page.add(cards, BorderLayout.CENTER);

        showWorkspace(true, "Dashboard", page);
    }

    // ==========================================
    // OPEN ACCOUNT
    // ==========================================

    private void openAccountGUI() {

        JPanel page = createPage(
                "ADMIN / ACCOUNTS",
                "Open account",
                "Create a new bank account."
        );

        JPanel form = createFormCard();

        JTextField name = addInput(
                form, "Account holder name"
        );

        JButton submit = createButton(
                "Create account", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            String holderName = name.getText().trim();

            if (holderName.isBlank()) {

                showError("Account holder name is required.");
                return;
            }

            int accountNumber =
                    bank.openAccount(holderName);

            if (accountNumber == -1) {

                showResult(output,
                        "Unable to open account.", false);

                return;
            }

            showResult(
                    output,
                    "Account created successfully.\n\n"
                            + "Account holder: " + holderName
                            + "\nAccount number: " + accountNumber
                            + "\nInitial balance: 0",
                    true
            );

            name.setText("");
            name.requestFocusInWindow();
        });

        addFormButton(form, submit);
        addOutput(form, output, 160);

        placeForm(page, form);

        showWorkspace(true, "Open account", page);
    }

    // ==========================================
    // CLOSE ACCOUNT
    // ==========================================

    private void closeAccountGUI() {

        JPanel page = createPage(
                "ADMIN / ACCOUNTS",
                "Close account",
                "Close an eligible bank account."
        );

        JPanel form = createFormCard();

        JTextField account = addInput(
                form, "Account number"
        );

        JButton submit = createButton(
                "Close account", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            Integer accountNumber = readPositiveInteger(
                    account, "account number"
            );

            if (accountNumber == null) {
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(
                    frame,
                    "Close account " + accountNumber + "?",
                    "Confirm account closure",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmation != JOptionPane.YES_OPTION) {
                return;
            }

            String result = bank.closeAccount(accountNumber);

            boolean success =
                    result.equalsIgnoreCase("Account closed");

            showResult(output, result, success);

            if (success) {
                account.setText("");
            }
        });

        addFormButton(form, submit);
        addOutput(form, output, 120);

        placeForm(page, form);

        showWorkspace(true, "Close account", page);
    }

    // ==========================================
    // VIEW ACCOUNTS
    // ==========================================

    private void viewAccountsGUI() {

        JPanel page = createPage(
                "ADMIN / ACCOUNTS",
                "View accounts",
                "Browse all registered bank accounts."
        );

        JTextArea output = createOutputArea();

        output.setText(
                captureOutput(bank::viewAccounts)
        );

        output.setCaretPosition(0);

        JScrollPane scroll = new JScrollPane(output);

        scroll.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        page.add(scroll, BorderLayout.CENTER);

        showWorkspace(true, "View accounts", page);
    }

    // ==========================================
    // SERVE CUSTOMER
    // ==========================================

    private void serveCustomerGUI() {

        JPanel page = createPage(
                "ADMIN / TELLER OPERATIONS",
                "Serve next customer",
                "Process the next request in the teller line."
        );

        JPanel form = createFormCard();

        JLabel waiting = createLabel(
                getDashboardValue(2) + " customers waiting",
                24, Font.BOLD, NAVY
        );

        JLabel front = createLabel(
                "Front account: " + getDashboardValue(3),
                14, Font.PLAIN, MUTED
        );

        form.add(waiting);
        form.add(Box.createVerticalStrut(10));
        form.add(front);
        form.add(Box.createVerticalStrut(24));

        JButton submit = createButton(
                "Serve next customer", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            String frontAccount = getDashboardValue(3);

            String result = bank.serveNextCustomer();

            boolean success = result.toLowerCase()
                    .contains("successful");

            if (success) {

                showResult(
                        output,
                        "Account served: " + frontAccount
                                + "\n\n" + result,
                        true
                );

            } else {

                showResult(output, result, false);
            }

            waiting.setText(
                    getDashboardValue(2) + " customers waiting"
            );

            front.setText(
                    "Front account: " + getDashboardValue(3)
            );
        });

        addFormButton(form, submit);
        addOutput(form, output, 160);

        placeForm(page, form);

        showWorkspace(true, "Serve customer", page);
    }

    // ==========================================
    // UNDO TRANSACTION
    // ==========================================

    private void undoTransactionGUI() {

        JPanel page = createPage(
                "ADMIN / TRANSACTIONS",
                "Undo last transaction",
                "Reverse the most recent eligible transaction."
        );

        JPanel form = createFormCard();

        JLabel history = createLabel(
                getDashboardValue(4) + " transactions in history",
                24, Font.BOLD, NAVY
        );

        JLabel top = createLabel(
                "Top transaction: " + getDashboardValue(5),
                14, Font.PLAIN, MUTED
        );

        form.add(history);
        form.add(Box.createVerticalStrut(10));
        form.add(top);
        form.add(Box.createVerticalStrut(24));

        JButton submit = createButton(
                "Undo transaction", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            int confirmation = JOptionPane.showConfirmDialog(
                    frame,
                    "Reverse the last transaction?",
                    "Confirm reversal",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmation != JOptionPane.YES_OPTION) {
                return;
            }

            String result = bank.undoLastTransaction();

            boolean success = result.toLowerCase()
                    .contains("reversed");

            showResult(output, result, success);

            history.setText(
                    getDashboardValue(4)
                            + " transactions in history"
            );

            top.setText(
                    "Top transaction: " + getDashboardValue(5)
            );
        });

        addFormButton(form, submit);
        addOutput(form, output, 150);

        placeForm(page, form);

        showWorkspace(true, "Undo transaction", page);
    }

    private String getDashboardValue(int index) {

        String[] stats = bank.dashboard().split("\n");

        if (index < 0 || index >= stats.length) {
            return "N/A";
        }

        return stats[index].substring(
                stats[index].indexOf(":") + 1
        ).trim();
    }

    // ==========================================
    // CUSTOMER WORKSPACE
    // ==========================================

    public void showCustomerMenu() {

        JPanel page = createPage(
                "CUSTOMER / OVERVIEW",
                "Customer services",
                "Access your account and banking services."
        );

        JPanel cards = new JPanel(
                new GridLayout(1, 3, 16, 16)
        );

        cards.setOpaque(false);

        cards.add(createServiceCard(
                "Join teller line",
                "Submit a deposit or withdrawal request.",
                this::joinTellerLineGUI
        ));

        cards.add(createServiceCard(
                "Check balance",
                "View your account details and balance.",
                this::checkBalanceGUI
        ));

        cards.add(createServiceCard(
                "Find transaction",
                "Search your transaction history.",
                this::findTransactionGUI
        ));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(cards, BorderLayout.NORTH);

        page.add(wrapper, BorderLayout.CENTER);

        showWorkspace(false, "Overview", page);
    }

    private JPanel createServiceCard(
            String title,
            String description,
            Runnable action) {

        JPanel card = createFormCard();

        JLabel heading = createLabel(
                title, 18, Font.BOLD, NAVY
        );

        JLabel details = createLabel(
                "<html><body style='width:145px'>"
                        + description + "</body></html>",
                13, Font.PLAIN, MUTED
        );

        JButton button = createButton("Continue", true);

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.addActionListener(e -> action.run());

        card.add(heading);
        card.add(Box.createVerticalStrut(12));
        card.add(details);
        card.add(Box.createVerticalStrut(24));
        card.add(button);

        return card;
    }

    // ==========================================
    // JOIN TELLER LINE
    // ==========================================

    private void joinTellerLineGUI() {

        JPanel page = createPage(
                "CUSTOMER / TELLER SERVICES",
                "Join teller line",
                "Submit a new banking request."
        );

        JPanel form = createFormCard();

        JTextField account = addInput(
                form, "Account number"
        );

        JLabel typeLabel = createLabel(
                "Request type", 14, Font.BOLD, NAVY
        );

        typeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<String> requestType =
                new JComboBox<>(
                        new String[]{"Deposit", "Withdraw"}
                );

        requestType.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        requestType.setAlignmentX(Component.LEFT_ALIGNMENT);
        requestType.setMaximumSize(new Dimension(450, 44));

        form.add(typeLabel);
        form.add(Box.createVerticalStrut(8));
        form.add(requestType);
        form.add(Box.createVerticalStrut(20));

        JTextField amount = addInput(form, "Amount");

        JButton submit = createButton(
                "Submit request", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            Integer accountNumber = readPositiveInteger(
                    account, "account number"
            );

            if (accountNumber == null) {
                return;
            }

            Integer requestAmount = readPositiveInteger(
                    amount, "amount"
            );

            if (requestAmount == null) {
                return;
            }

            String type =
                    (String) requestType.getSelectedItem();

            String result = bank.joinTellerLine(
                    accountNumber,
                    requestAmount,
                    type
            );

            boolean success = result.toLowerCase()
                    .contains("position");

            if (success) {

                showResult(
                        output,
                        "Request submitted successfully.\n\n"
                                + "Account: " + accountNumber
                                + "\nRequest: " + type
                                + "\nAmount: " + requestAmount
                                + "\n" + result,
                        true
                );

                amount.setText("");

            } else {

                showResult(output, result, false);
            }
        });

        addFormButton(form, submit);
        addOutput(form, output, 150);

        placeForm(page, form);

        showWorkspace(false, "Join teller line", page);
    }

    // ==========================================
    // CHECK BALANCE
    // ==========================================

    private void checkBalanceGUI() {

        JPanel page = createPage(
                "CUSTOMER / ACCOUNTS",
                "Check balance",
                "View your current account balance."
        );

        JPanel form = createFormCard();

        JTextField account = addInput(
                form, "Account number"
        );

        JButton submit = createButton(
                "Check balance", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            Integer accountNumber = readPositiveInteger(
                    account, "account number"
            );

            if (accountNumber == null) {
                return;
            }

            String result = bank.checkBalance(accountNumber);

            boolean success = !result.equalsIgnoreCase(
                    "Account not found"
            );

            showResult(output, result, success);
        });

        addFormButton(form, submit);
        addOutput(form, output, 150);

        placeForm(page, form);

        showWorkspace(false, "Check balance", page);
    }

    // ==========================================
    // FIND TRANSACTION
    // ==========================================

    private void findTransactionGUI() {

        JPanel page = createPage(
                "CUSTOMER / TRANSACTIONS",
                "Find transaction",
                "Search by account or transaction number."
        );

        JPanel form = createFormCard();

        JLabel searchLabel = createLabel(
                "Search method", 14, Font.BOLD, NAVY
        );

        searchLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<String> searchType =
                new JComboBox<>(
                        new String[]{
                                "Account number",
                                "Transaction number"
                        }
                );

        searchType.setAlignmentX(Component.LEFT_ALIGNMENT);
        searchType.setMaximumSize(new Dimension(450, 44));

        searchType.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        form.add(searchLabel);
        form.add(Box.createVerticalStrut(8));
        form.add(searchType);
        form.add(Box.createVerticalStrut(20));

        JTextField number = addInput(
                form, "Search number"
        );

        JButton submit = createButton(
                "Search transactions", true
        );

        JTextArea output = createOutputArea();

        submit.addActionListener(e -> {

            Integer searchNumber = readPositiveInteger(
                    number, "search number"
            );

            if (searchNumber == null) {
                return;
            }

            String result;

            if (searchType.getSelectedIndex() == 0) {

                result = captureOutput(
                        () -> bank.findTransactionByAccount(
                                searchNumber
                        )
                );

            } else {

                result = captureOutput(
                        () -> bank.findTransactionByNumber(
                                searchNumber
                        )
                );
            }

            boolean success = !result.trim()
                    .toLowerCase().startsWith("not found");

            showResult(output, result, success);
        });

        addFormButton(form, submit);
        addOutput(form, output, 240);

        placeForm(page, form);

        showWorkspace(false, "Find transaction", page);
    }

    // ==========================================
    // APPLICATION ENTRY POINT
    // ==========================================

    public static void main(String[] args) {

        FlatLightLaf.setup();

        UIManager.put("Button.arc", 12);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("ScrollBar.width", 10);

        SwingUtilities.invokeLater(BankGUI::new);
    }
}