import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class BusBookingSystem {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(LoginScreen::new);
    }
}

class Theme {
    public static final Color BG_COLOR = new Color(240, 244, 248);
    public static final Color CARD_BG = Color.WHITE;
    public static final Color PRIMARY = new Color(44, 62, 80);
    public static final Color SECONDARY = new Color(39, 174, 96);
    public static final Color ACCENT = new Color(52, 152, 219);
    public static final Color TEXT_DARK = new Color(45, 52, 54);
    public static final Color TEXT_LIGHT = new Color(178, 190, 195);
    public static final Color ERROR = new Color(231, 76, 60);

    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font BOLD_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font REGULAR_FONT = new Font("Segoe UI", Font.PLAIN, 14);
}

class MaterialButton extends JButton {
    private Color color;
    public MaterialButton(String text, Color color) {
        super(text);
        this.color = color;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorder(new EmptyBorder(10, 20, 10, 20));
        setFont(Theme.BOLD_FONT);
        setForeground(Color.WHITE);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { setBackground(color.brighter()); repaint(); }
            public void mouseExited(MouseEvent e) { setBackground(color); repaint(); }
        });
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground() == null ? color : getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.setColor(getForeground());
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(getText(), x, y);
        g2.dispose();
    }
}

class MaterialTextField extends JTextField {
    public MaterialTextField() {
        setOpaque(false);
        setBorder(new EmptyBorder(10, 15, 10, 15));
        setFont(Theme.REGULAR_FONT);
        setForeground(Theme.TEXT_DARK);
        setCaretColor(Theme.PRIMARY);
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.setColor(new Color(200, 200, 200));
        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        super.paintComponent(g);
        g2.dispose();
    }
}

class MaterialPasswordField extends JPasswordField {
    public MaterialPasswordField() {
        setOpaque(false);
        setBorder(new EmptyBorder(10, 15, 10, 15));
        setFont(Theme.REGULAR_FONT);
        setForeground(Theme.TEXT_DARK);
        setCaretColor(Theme.PRIMARY);
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.setColor(new Color(200, 200, 200));
        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
        super.paintComponent(g);
        g2.dispose();
    }
}

class User {
    String username, password, role;
    public User(String u, String p, String r) { this.username=u; this.password=p; this.role=r; }
}

class Bus {
    String source, dest, time;
    double price;
    int seats;
    public Bus(String s, String d, String t, double p, int st) {
        this.source=s; this.dest=d; this.time=t; this.price=p; this.seats=st;
    }
    public Object[] toRow() { return new Object[]{source + " → " + dest, time, "$" + price, seats}; }
}

class AppData {
    static java.util.List<User> users = new ArrayList<>();
    static java.util.List<Bus> buses = new ArrayList<>();
    static User currentUser;

    static {
        users.add(new User("admin", "admin", "ADMIN"));
        users.add(new User("user", "user", "USER"));
        buses.add(new Bus("New York", "Boston", "08:30 AM", 45.50, 25));
        buses.add(new Bus("Seattle", "Portland", "10:15 AM", 30.00, 40));
    }

    static boolean register(String u, String p) {
        for(User user : users) if(user.username.equals(u)) return false;
        users.add(new User(u, p, "USER"));
        return true;
    }
}

class BaseFrame extends JFrame {
    public BaseFrame(String title, int w, int h) {
        setTitle(title);
        setSize(w, h);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Theme.BG_COLOR);
        setLayout(new BorderLayout());
    }
}

class RegistrationWindow extends JFrame {
    public RegistrationWindow() {
        setTitle("Create New Account");
        setSize(400, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Theme.BG_COLOR);
        setLayout(new GridBagLayout());

        JPanel card = new JPanel(new GridLayout(4, 1, 10, 20));
        card.setBackground(Theme.CARD_BG);
        card.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Join SkyBus", SwingConstants.CENTER);
        title.setFont(Theme.HEADER_FONT);
        title.setForeground(Theme.PRIMARY);

        MaterialTextField userField = new MaterialTextField();
        MaterialPasswordField passField = new MaterialPasswordField();
        userField.setBorder(BorderFactory.createTitledBorder("Pick a Username"));
        passField.setBorder(BorderFactory.createTitledBorder("Pick a Password"));

        MaterialButton regBtn = new MaterialButton("REGISTER NOW", Theme.SECONDARY);

        card.add(title);
        card.add(userField);
        card.add(passField);
        card.add(regBtn);

        add(card);

        regBtn.addActionListener(e -> {
            String u = userField.getText();
            String p = new String(passField.getPassword());
            if(u.isEmpty() || p.isEmpty()) return;

            if(AppData.register(u, p)) {
                JOptionPane.showMessageDialog(this, "Success! Please Login.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Username Taken.");
            }
        });
        setVisible(true);
    }
}

class LoginScreen extends BaseFrame {
    public LoginScreen() {
        super("Login", 900, 600);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(Theme.PRIMARY);
        JLabel brand = new JLabel("<html><div style='text-align: center;'>SKYBUS<br><span style='font-size:15px; font-weight:normal'>Premium Booking System</span></div></html>");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 40));
        brand.setForeground(Color.WHITE);
        leftPanel.add(brand);

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Theme.CARD_BG);
        JPanel formBox = new JPanel(new GridLayout(5, 1, 10, 20));
        formBox.setBackground(Theme.CARD_BG);

        JLabel loginTitle = new JLabel("Welcome Back");
        loginTitle.setFont(Theme.HEADER_FONT);
        loginTitle.setForeground(Theme.PRIMARY);

        MaterialTextField userField = new MaterialTextField();
        MaterialPasswordField passField = new MaterialPasswordField();
        userField.setBorder(BorderFactory.createTitledBorder("Username"));
        passField.setBorder(BorderFactory.createTitledBorder("Password"));

        MaterialButton loginBtn = new MaterialButton("LOGIN", Theme.ACCENT);
        MaterialButton regBtn = new MaterialButton("CREATE ACCOUNT", Theme.SECONDARY);

        formBox.add(loginTitle);
        formBox.add(userField);
        formBox.add(passField);
        formBox.add(loginBtn);
        formBox.add(regBtn);

        formBox.setPreferredSize(new Dimension(300, 350));
        rightPanel.add(formBox);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        add(mainPanel);

        loginBtn.addActionListener(e -> {
            String u = userField.getText();
            String p = new String(passField.getPassword());
            User found = null;
            for(User user : AppData.users) if(user.username.equals(u) && user.password.equals(p)) found = user;

            if (found != null) {
                AppData.currentUser = found;
                dispose();
                if(found.role.equals("ADMIN")) new AdminDashboard(); else new UserDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials");
            }
        });

        regBtn.addActionListener(e -> new RegistrationWindow());

        setVisible(true);
    }
}

class UserDashboard extends BaseFrame {
    DefaultTableModel model;
    JTable table;

    public UserDashboard() {
        super("Book Your Trip", 1000, 600);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Theme.CARD_BG);
        topBar.setBorder(new EmptyBorder(15, 30, 15, 30));

        JLabel welcome = new JLabel("Hello, " + AppData.currentUser.username);
        welcome.setFont(Theme.HEADER_FONT);
        welcome.setForeground(Theme.PRIMARY);
        MaterialButton logout = new MaterialButton("Log Out", Theme.ERROR);
        topBar.add(welcome, BorderLayout.WEST);
        topBar.add(logout, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        String[] cols = {"Route Details", "Departure Time", "Price per Seat", "Seats Available"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        styleTable(table);
        refreshTable();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(Theme.BG_COLOR);
        bottom.setBorder(new EmptyBorder(20, 0, 20, 0));
        MaterialButton bookBtn = new MaterialButton("BOOK SELECTED TICKET", Theme.SECONDARY);
        bookBtn.setPreferredSize(new Dimension(250, 50));
        bottom.add(bookBtn);
        add(bottom, BorderLayout.SOUTH);

        logout.addActionListener(e -> { dispose(); new LoginScreen(); });

        bookBtn.addActionListener(e -> {
            int r = table.getSelectedRow();
            if(r == -1) { JOptionPane.showMessageDialog(this, "Select a trip first!"); return; }
            Bus b = AppData.buses.get(r);
            if(b.seats > 0) {
                b.seats--;
                refreshTable();
                JOptionPane.showMessageDialog(this, "✅ Booking Confirmed!");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Bus is full!");
            }
        });
        setVisible(true);
    }

    void styleTable(JTable t) {
        t.setRowHeight(40);
        t.setShowVerticalLines(false);
        t.setFont(Theme.REGULAR_FONT);
        t.getTableHeader().setFont(Theme.BOLD_FONT);
        t.getTableHeader().setBackground(Theme.PRIMARY);
        t.getTableHeader().setForeground(Color.WHITE);
        t.getTableHeader().setPreferredSize(new Dimension(0, 40));
        t.setSelectionBackground(new Color(236, 240, 241));
        t.setSelectionForeground(Color.BLACK);
    }
    void refreshTable() {
        model.setRowCount(0);
        for(Bus b : AppData.buses) model.addRow(b.toRow());
    }
}

class AdminDashboard extends BaseFrame {
    JPanel centerPanel;
    CardLayout cardLayout;
    DefaultTableModel tableModel;

    public AdminDashboard() {
        super("Admin Control Center", 1000, 600);

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Theme.PRIMARY);
        sidebar.setPreferredSize(new Dimension(200, 600));
        sidebar.setBorder(new EmptyBorder(20, 10, 20, 10));

        JLabel menuTitle = new JLabel("MENU");
        menuTitle.setForeground(Theme.TEXT_LIGHT);
        menuTitle.setFont(Theme.BOLD_FONT);
        menuTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        MaterialButton btnView = new MaterialButton("View Fleet", Theme.ACCENT);
        MaterialButton btnAdd = new MaterialButton("Add New Bus", Theme.SECONDARY);
        MaterialButton btnLogout = new MaterialButton("Logout", Theme.ERROR);

        fixBtn(btnView); fixBtn(btnAdd); fixBtn(btnLogout);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(btnView);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(btnAdd);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        cardLayout = new CardLayout();
        centerPanel = new JPanel(cardLayout);
        centerPanel.setBackground(Theme.BG_COLOR);

        JPanel viewPanel = createViewPanel();
        JPanel addPanel = createAddPanel();

        centerPanel.add(viewPanel, "VIEW");
        centerPanel.add(addPanel, "ADD");
        add(centerPanel, BorderLayout.CENTER);

        btnView.addActionListener(e -> {
            refreshTable();
            cardLayout.show(centerPanel, "VIEW");
        });
        btnAdd.addActionListener(e -> cardLayout.show(centerPanel, "ADD"));
        btnLogout.addActionListener(e -> { dispose(); new LoginScreen(); });

        setVisible(true);
    }

    void fixBtn(JButton b) {
        b.setMaximumSize(new Dimension(180, 40));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    JPanel createViewPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG_COLOR);
        p.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lbl = new JLabel("Current Fleet Status");
        lbl.setFont(Theme.HEADER_FONT);
        lbl.setForeground(Theme.PRIMARY);

        String[] cols = {"Route", "Time", "Price", "Seats"};
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);
        table.setRowHeight(35);
        table.getTableHeader().setBackground(Theme.PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);
        refreshTable();

        p.add(lbl, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    JPanel createAddPanel() {
        JPanel container = new JPanel(new GridBagLayout());
        container.setBackground(Theme.BG_COLOR);

        JPanel card = new JPanel(new GridLayout(6, 1, 10, 15));
        card.setBackground(Theme.CARD_BG);
        card.setBorder(new EmptyBorder(30, 40, 30, 40));
        card.setPreferredSize(new Dimension(400, 500));

        JLabel lbl = new JLabel("Add New Bus");
        lbl.setFont(Theme.HEADER_FONT);
        lbl.setForeground(Theme.PRIMARY);

        JTextField source = new MaterialTextField(); source.setBorder(BorderFactory.createTitledBorder("Source"));
        JTextField dest = new MaterialTextField(); dest.setBorder(BorderFactory.createTitledBorder("Destination"));
        JTextField time = new MaterialTextField(); time.setBorder(BorderFactory.createTitledBorder("Time"));
        JTextField price = new MaterialTextField(); price.setBorder(BorderFactory.createTitledBorder("Price"));
        JTextField seats = new MaterialTextField(); seats.setBorder(BorderFactory.createTitledBorder("Total Seats"));

        MaterialButton saveBtn = new MaterialButton("SAVE TO FLEET", Theme.ACCENT);

        card.add(lbl);
        card.add(source); card.add(dest); card.add(time); card.add(price); card.add(seats);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Theme.CARD_BG);
        btnPanel.add(saveBtn);

        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(Theme.CARD_BG);
        outer.add(card, BorderLayout.CENTER);
        outer.add(btnPanel, BorderLayout.SOUTH);

        container.add(outer);

        saveBtn.addActionListener(e -> {
            try {
                String s = source.getText();
                String d = dest.getText();
                String t = time.getText();
                double p = Double.parseDouble(price.getText());
                int st = Integer.parseInt(seats.getText());
                AppData.buses.add(new Bus(s, d, t, p, st));
                JOptionPane.showMessageDialog(this, "Bus Added!");
                source.setText(""); dest.setText(""); time.setText(""); price.setText(""); seats.setText("");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Data!");
            }
        });

        return container;
    }

    void refreshTable() {
        tableModel.setRowCount(0);
        for(Bus b : AppData.buses) tableModel.addRow(b.toRow());
    }
}