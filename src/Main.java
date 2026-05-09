import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import javax.imageio.ImageIO;


public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        EcommerceSystem.initializeDemoDataIfRequired();
        SwingUtilities.invokeLater(() -> new LoginPage().setVisible(true));
    }
}


class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private double price;
    private int stock;
    protected String status;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.status = "APPROVED";
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}



class SellerProduct extends Product {
    private static final long serialVersionUID = 1L;
    private String seller;

    public SellerProduct(String name, double price, int stock, String seller) {
        super(name, price, stock);
        this.seller = seller;
        this.status = "PENDING";
    }

    public String getSeller() { return seller; }
}


class  Order implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int nextOrderId = 1;
    private int orderId;
    private List<Product> products;
    private double totalAmount;
    private String customerUsername;
    private String customerName;
    private String customerAddress;
    private String phoneNumber;
    private String status;
    private Date orderDate;

    public Order(List<Product> products, String customerUsername, String customerName,
                String customerAddress, String phoneNumber) {
        this.orderId = nextOrderId++;
        this.products = new ArrayList<>(products);
        this.totalAmount = calculateTotal(products);
        this.customerUsername = customerUsername;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.phoneNumber = phoneNumber;
        this.status = "PENDING";
        this.orderDate = new Date();
    }

    private double calculateTotal(List<Product> products) {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    // Getters
    public int getOrderId() { return orderId; }
    public List<Product> getProducts() { return new ArrayList<>(products); }
    public double getTotalAmount() { return totalAmount; }
    public String getCustomerUsername() { return customerUsername; }
    public String getCustomerName() { return customerName; }
    public String getCustomerAddress() { return customerAddress; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getStatus() { return status; }
    public Date getOrderDate() { return orderDate; }
    public void setStatus(String status) { this.status = status; }
}


class DesignUtils {

    static final Color PRIMARY_COLOR = new Color(75, 0, 130);
    static final Color SECONDARY_COLOR = new Color(147, 112, 219);
    static final Color ACCENT_COLOR = new Color(255, 105, 180);
    static final Color BG_COLOR = new Color(240, 248, 255);
    static final Color TEXT_COLOR = new Color(25, 25, 25);
    static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    static final Color ERROR_COLOR = new Color(231, 76, 60);

    static class ModernPanel extends JPanel {
        private Color color1;
        private Color color2;
        private static Image backgroundImage;
        private static final String DEFAULT_BG_PATH = "/login.jpg";

        static {
            try {
                java.net.URL bgUrl = ModernPanel.class.getResource(DEFAULT_BG_PATH);
                if (bgUrl != null) {
                    backgroundImage = ImageIO.read(bgUrl);
                    if (backgroundImage != null) {
                        backgroundImage = backgroundImage.getScaledInstance(1200, 800, Image.SCALE_SMOOTH);
                    }
                } else {
                    System.err.println("Background image not found at classpath path: " + DEFAULT_BG_PATH);
                }
            } catch (IOException | IllegalArgumentException e) {
                System.err.println("Could not load background image: " + e.getMessage());
            }
        }

        public ModernPanel(Color color1, Color color2) {
            this.color1 = color1;
            this.color2 = color2;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

            int w = getWidth();
            int h = getHeight();

            if (backgroundImage != null) {
                g2d.drawImage(backgroundImage, 0, 0, w, h, this);
                g2d.setColor(new Color(255, 255, 255, 150));
                g2d.fillRect(0, 0, w, h);
            } else {
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        }
    }

    static JButton createStyledButton(String text, Color mainColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2d.setColor(mainColor.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(mainColor.brighter());
                } else {
                    g2d.setColor(mainColor);
                }

                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                FontMetrics fm = g2d.getFontMetrics();
                Rectangle2D r = fm.getStringBounds(getText(), g2d);
                int x = (getWidth() - (int) r.getWidth()) / 2;
                int y = (getHeight() - (int) r.getHeight()) / 2 + fm.getAscent();

                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2d.drawString(getText(), x, y);
            }
        };

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setPreferredSize(new Dimension(150, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    static JTextField createStyledTextField(String placeholder) {
        JTextField textField = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(Color.GRAY);
                    g2d.setFont(getFont().deriveFont(Font.ITALIC));
                    g2d.drawString(placeholder, getInsets().left, g2d.getFontMetrics().getMaxAscent() + getInsets().top);
                }
            }
        };

        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setBackground(Color.WHITE);
        textField.setForeground(TEXT_COLOR);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SECONDARY_COLOR, 2, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        return textField;
    }

    static JPanel createStyledPanel(String title) {
        JPanel panel = new ModernPanel(new Color(255, 255, 255, 240), new Color(240, 240, 255, 240));
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SECONDARY_COLOR, 2, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        if (title != null && !title.isEmpty()) {
            JLabel titleLabel = new JLabel(title);
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            titleLabel.setForeground(PRIMARY_COLOR);
            panel.add(titleLabel, BorderLayout.NORTH);
        }

        return panel;
    }

    static String formatProductDisplay(Product product) {
        String sellerInfo = "";
        String statusInfo = "";
        if (product instanceof SellerProduct) {
            SellerProduct sellerProduct = (SellerProduct) product;
            sellerInfo = " (Seller: " + sellerProduct.getSeller() + ")";
            
            switch (product.getStatus()) {
                case "PENDING":
                    statusInfo = "<br><font color='orange'>Status: Pending Approval</font>";
                    break;
                case "REJECTED":
                    statusInfo = "<br><font color='red'>Status: Rejected</font>";
                    break;
                case "APPROVED":
                    statusInfo = "<br><font color='green'>Status: Approved</font>";
                    break;
            }
        }

        return String.format("<html><div style='padding: 5px;'>" +
                        "<b>%s</b><br>" +
                        "Price: $%.2f<br>" +
                        "Stock: %d%s%s</div></html>",
                product.getName(),
                product.getPrice(),
                product.getStock(),
                sellerInfo,
                statusInfo);
    }

    static String formatOrderDisplay(Order order) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        StringBuilder productsList = new StringBuilder();
        for (Product product : order.getProducts()) {
            String sellerInfo = product instanceof SellerProduct ?
                    " (Seller: " + ((SellerProduct) product).getSeller() + ")" : "";
            productsList.append(String.format("- %s - $%.2f%s<br>",
                    product.getName(), product.getPrice(), sellerInfo));
        }

        String statusColor;
        switch (order.getStatus()) {
            case "CONFIRMED":
                statusColor = "green";
                break;
            case "CANCELLED":
                statusColor = "red";
                break;
            default:
                statusColor = "orange";
        }

        return String.format("<html><div style='width: 500px; padding: 5px;'>" +
                        "<b>Order #%d</b> - Status: <font color='%s'><b>%s</b></font><br>" +
                        "Date: %s<br>" +
                        "Customer: %s<br>" +
                        "Phone: %s<br>" +
                        "Address: %s<br>" +
                        "Products:<br>%s" +
                        "Total Amount: $%.2f</div></html>",
                order.getOrderId(),
                statusColor,
                order.getStatus(),
                sdf.format(order.getOrderDate()),
                order.getCustomerName(),
                order.getPhoneNumber(),
                order.getCustomerAddress(),
                productsList.toString(),
                order.getTotalAmount());
    }

    static class SectionHeader extends JLabel {
        public SectionHeader(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 20));
            setForeground(PRIMARY_COLOR);
            setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        }
    }
}

// =============== System Data ===============

class EcommerceSystem {
    private static final List<Product> products = new ArrayList<>();
    private static final List<Order> orders = new ArrayList<>();
    private static final List<Runnable> dataChangeListeners = new ArrayList<>();
    private static final String DATA_DIR = "data";
    private static final String PRODUCTS_FILE = DATA_DIR + File.separator + "products.dat";
    private static final String ORDERS_FILE = DATA_DIR + File.separator + "orders.dat";

    static {
        loadData();
    }

    public static List<Product> getProducts() {
        return products;
    }

    public static List<Order> getOrders() {
        return orders;
    }

    public static void addProduct(Product product) {
        products.add(product);
        saveData();
        notifyDataChanged();
    }

    public static void updateProduct(int index, Product product) {
        products.set(index, product);
        saveData();
        notifyDataChanged();
    }

    public static void removeProduct(int index) {
        products.remove(index);
        saveData();
        notifyDataChanged();
    }

    public static void addOrder(Order order) {
        orders.add(order);
        saveData();
        notifyDataChanged();
    }

    public static void notifyDataChanged() {
        saveData();
        List<Runnable> snapshot = new ArrayList<>(dataChangeListeners);
        for (Runnable listener : snapshot) {
            listener.run();
        }
    }

    public static void registerDataChangeListener(Runnable listener) {
        dataChangeListeners.add(listener);
    }

    public static void unregisterDataChangeListener(Runnable listener) {
        dataChangeListeners.remove(listener);
    }

    public static void initializeDemoDataIfRequired() {
        if (!products.isEmpty() || !orders.isEmpty()) {
            return;
        }

        // Regular products
        products.add(new Product("Laptop", 999.99, 10));
        products.add(new Product("Smartphone", 599.99, 15));
        products.add(new Product("Headphones", 99.99, 20));
        products.add(new Product("Tablet", 299.99, 12));

        // Seller products
        products.add(new SellerProduct("Gaming Mouse", 79.99, 25, "seller1"));
        products.add(new SellerProduct("Mechanical Keyboard", 129.99, 15, "seller1"));
        products.add(new SellerProduct("Monitor", 249.99, 8, "seller2"));
        products.add(new SellerProduct("Webcam", 59.99, 30, "seller2"));

        // Demo orders
        List<Product> seller1Products = new ArrayList<>();
        seller1Products.add(products.get(4));
        seller1Products.add(products.get(5));
        orders.add(new Order(seller1Products, "customer1", "John Doe", "123 Main St", "555-0123"));

        List<Product> seller2Products = new ArrayList<>();
        seller2Products.add(products.get(6));
        orders.add(new Order(seller2Products, "customer2", "Jane Smith", "456 Oak Ave", "555-0456"));
        saveData();
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        products.clear();
        orders.clear();

        File productsData = new File(PRODUCTS_FILE);
        File ordersData = new File(ORDERS_FILE);
        if (!productsData.exists() || !ordersData.exists()) {
            return;
        }

        try (ObjectInputStream productInput = new ObjectInputStream(new FileInputStream(productsData));
             ObjectInputStream orderInput = new ObjectInputStream(new FileInputStream(ordersData))) {
            Object loadedProducts = productInput.readObject();
            Object loadedOrders = orderInput.readObject();
            if (loadedProducts instanceof List && loadedOrders instanceof List) {
                products.addAll((List<Product>) loadedProducts);
                orders.addAll((List<Order>) loadedOrders);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Could not load saved data: " + e.getMessage());
            products.clear();
            orders.clear();
        }
    }

    private static void saveData() {
        File directory = new File(DATA_DIR);
        if (!directory.exists() && !directory.mkdirs()) {
            System.err.println("Could not create data directory.");
            return;
        }

        try (ObjectOutputStream productOutput = new ObjectOutputStream(new FileOutputStream(PRODUCTS_FILE));
             ObjectOutputStream orderOutput = new ObjectOutputStream(new FileOutputStream(ORDERS_FILE))) {
            productOutput.writeObject(new ArrayList<>(products));
            orderOutput.writeObject(new ArrayList<>(orders));
        } catch (IOException e) {
            System.err.println("Could not save data: " + e.getMessage());
        }
    }
}

class SessionManager {
    private static String currentUsername;
    private static String currentUserType;

    public static void login(String username, String userType) {
        currentUsername = username;
        currentUserType = userType;
    }

    public static void logout(JFrame currentFrame) {
        currentUsername = null;
        currentUserType = null;
        currentFrame.dispose();
        SwingUtilities.invokeLater(() -> new LoginPage().setVisible(true));
    }

    public static boolean isLoggedIn() {
        return currentUsername != null && currentUserType != null;
    }

    public static boolean hasRole(String role) {
        return isLoggedIn() && role.equals(currentUserType);
    }
}

// =============== UI Components ===============

class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> userTypeCombo;

    public LoginPage() {
        setTitle("E-commerce Login");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setContentPane(new DesignUtils.ModernPanel(
            new Color(0, 0, 0, 0),
            new Color(0, 0, 0, 0)
        ));
        
        initializeComponents();
    }

    private void initializeComponents() {
        setLayout(new GridBagLayout());

        JPanel loginPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 240));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        loginPanel.setOpaque(false);
        loginPanel.setLayout(new GridBagLayout());
        loginPanel.setPreferredSize(new Dimension(600, 600));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 30, 10, 30);

        // Welcome text
        JLabel welcomeLabel = new JLabel("Welcome Back!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setForeground(new Color(51, 51, 51));
        gbc.insets = new Insets(30, 30, 5, 30);
        loginPanel.add(welcomeLabel, gbc);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Sign in to continue shopping", JLabel.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(128, 128, 128));
        gbc.insets = new Insets(0, 30, 20, 30);
        loginPanel.add(subtitleLabel, gbc);

        // User type combo
        userTypeCombo = new JComboBox<>(new String[]{"Customer", "Seller", "Admin"});
        styleComboBox(userTypeCombo);
        gbc.insets = new Insets(10, 30, 10, 30);
        loginPanel.add(userTypeCombo, gbc);

        // Username field
        usernameField = DesignUtils.createStyledTextField("Username");
        usernameField.setPreferredSize(new Dimension(300, 40));
        loginPanel.add(usernameField, gbc);

        // Password field
        passwordField = new JPasswordField();
        stylePasswordField(passwordField);
        loginPanel.add(passwordField, gbc);

        // Login button
        JButton loginButton = createLoginButton();
        gbc.insets = new Insets(20, 30, 30, 30);
        loginPanel.add(loginButton, gbc);

        add(loginPanel);
    }

    private void styleComboBox(JComboBox<String> comboBox) {
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBox.setBackground(Color.WHITE);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        comboBox.setPreferredSize(new Dimension(300, 40));
    }

    private void stylePasswordField(JPasswordField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(new Color(51, 51, 51));
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setPreferredSize(new Dimension(300, 40));
    }

    private JButton createLoginButton() {
        JButton loginButton = new JButton("Login") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(64, 159, 255),
                        0, getHeight(), new Color(59, 139, 235)
                );
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                FontMetrics fm = g2d.getFontMetrics();
                Rectangle2D r = fm.getStringBounds(getText(), g2d);
                int x = (getWidth() - (int) r.getWidth()) / 2;
                int y = (getHeight() - (int) r.getHeight()) / 2 + fm.getAscent();

                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2d.drawString(getText(), x, y);
            }
        };
        loginButton.setPreferredSize(new Dimension(300, 45));
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(e -> handleLogin());
        return loginButton;
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String userType = (String) userTypeCombo.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password");
            return;
        }

        if (validateCredentials(username, password, userType)) {
            SessionManager.login(username, userType);
            dispose();
            SwingUtilities.invokeLater(() -> {
                JFrame dashboard = null;
                switch (userType) {
                    case "Customer":
                        dashboard = new CustomerDashboard(username);
                        break;
                    case "Seller":
                        dashboard = new SellerDashboard(username);
                        break;
                    case "Admin":
                        dashboard = new AdminDashboard();
                        break;
                }
                if (dashboard != null) {
                    dashboard.setVisible(true);
                    showWelcomeMessage(userType, username);
                }
            });
        } else {
            showError("Invalid credentials. Please try again.");
        }
    }

    private boolean validateCredentials(String username, String password, String userType) {
        switch (userType) {
            case "Customer":
                return username.startsWith("customer") && password.equals("customer123");
            case "Seller":
                return username.startsWith("seller") && password.equals("seller123");
            case "Admin":
                return username.equals("admin") && password.equals("admin123");
            default:
                return false;
        }
    }

    private void showWelcomeMessage(String userType, String username) {
        JOptionPane.showMessageDialog(
                null,
                "Welcome " + username + "!\nYou are logged in as " + userType,
                "Login Successful",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Login Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

class CustomerDashboard extends JFrame {
    private List<Product> cart = new ArrayList<>();
    private final List<Product> catalogProducts = new ArrayList<>();
    private final Runnable dataListener = this::refreshAllData;
    private DefaultListModel<String> catalogListModel;
    private DefaultListModel<String> cartListModel;
    private DefaultListModel<String> orderHistoryModel;
    private JLabel totalAmountLabel;
    private double totalAmount = 0.0;
    private String customerUsername;

    public CustomerDashboard(String username) {
        this.customerUsername = username;
        if (!SessionManager.hasRole("Customer")) {
            SessionManager.logout(this);
            return;
        }
        setTitle("Customer Dashboard");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new DesignUtils.ModernPanel(
            new Color(0, 0, 0, 0),
            new Color(0, 0, 0, 0)
        ));
        
        initializeComponents();
        EcommerceSystem.registerDataChangeListener(dataListener);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                EcommerceSystem.unregisterDataChangeListener(dataListener);
            }
        });
        refreshAllData();
    }

    private void initializeComponents() {
        setLayout(new BorderLayout(20, 20));

        // Header
        add(createHeaderPanel(), BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add panels
        mainPanel.add(createProductCatalogPanel());
        mainPanel.add(createShoppingCartPanel());
        mainPanel.add(createOrderHistoryPanel());

        add(mainPanel, BorderLayout.CENTER);

        // Footer
        add(createFooterPanel(), BorderLayout.SOUTH);

    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = DesignUtils.createStyledPanel("");
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel welcomeLabel = new JLabel("Welcome, " + customerUsername + "!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setForeground(DesignUtils.PRIMARY_COLOR);
        headerPanel.add(welcomeLabel);
        return headerPanel;
    }

    private JPanel createProductCatalogPanel() {
        JPanel catalogPanel = DesignUtils.createStyledPanel("Product Catalog");
        catalogPanel.setLayout(new BorderLayout(10, 10));

        catalogListModel = new DefaultListModel<>();
        refreshCatalogProducts();

        JList<String> catalogList = new JList<>(catalogListModel);
        catalogList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane catalogScroll = new JScrollPane(catalogList);

        JButton addToCartButton = DesignUtils.createStyledButton("Add to Cart", DesignUtils.PRIMARY_COLOR);
        addToCartButton.addActionListener(e -> {
            int selectedIndex = catalogList.getSelectedIndex();
            if (selectedIndex != -1) {
                Product selectedProduct = selectedIndex < catalogProducts.size() ? catalogProducts.get(selectedIndex) : null;

                if (selectedProduct != null && selectedProduct.getStock() > 0) {
                    cart.add(selectedProduct);
                    selectedProduct.setStock(selectedProduct.getStock() - 1);
                    cartListModel.addElement(DesignUtils.formatProductDisplay(selectedProduct));
                    totalAmount += selectedProduct.getPrice();
                    totalAmountLabel.setText(String.format("Total: $%.2f", totalAmount));
                    EcommerceSystem.notifyDataChanged();
                } else {
                    JOptionPane.showMessageDialog(this, "Product out of stock!");
                }
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(addToCartButton);

        catalogPanel.add(catalogScroll, BorderLayout.CENTER);
        catalogPanel.add(buttonPanel, BorderLayout.SOUTH);

        return catalogPanel;
    }

    private JPanel createShoppingCartPanel() {
        JPanel cartPanel = DesignUtils.createStyledPanel("Shopping Cart");
        cartPanel.setLayout(new BorderLayout(10, 10));

        cartListModel = new DefaultListModel<>();
        JList<String> cartList = new JList<>(cartListModel);
        cartList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane cartScroll = new JScrollPane(cartList);

        totalAmountLabel = new JLabel("Total: $0.00");
        totalAmountLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton removeButton = DesignUtils.createStyledButton("Remove", DesignUtils.ERROR_COLOR);
        JButton checkoutButton = DesignUtils.createStyledButton("Checkout", DesignUtils.SUCCESS_COLOR);

        removeButton.addActionListener(e -> {
            int selectedIndex = cartList.getSelectedIndex();
            if (selectedIndex != -1) {
                Product removedProduct = cart.remove(selectedIndex);
                cartListModel.remove(selectedIndex);
                removedProduct.setStock(removedProduct.getStock() + 1);
                totalAmount -= removedProduct.getPrice();
                totalAmountLabel.setText(String.format("Total: $%.2f", totalAmount));
                EcommerceSystem.notifyDataChanged();
            }
        });

        checkoutButton.addActionListener(e -> handleCheckout());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(removeButton);
        buttonPanel.add(checkoutButton);
        buttonPanel.add(totalAmountLabel);

        cartPanel.add(cartScroll, BorderLayout.CENTER);
        cartPanel.add(buttonPanel, BorderLayout.SOUTH);

        return cartPanel;
    }

    private JPanel createOrderHistoryPanel() {
        JPanel historyPanel = DesignUtils.createStyledPanel("Order History");
        historyPanel.setLayout(new BorderLayout(10, 10));

        orderHistoryModel = new DefaultListModel<>();
        JList<String> orderHistoryList = new JList<>(orderHistoryModel);
        orderHistoryList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane historyScroll = new JScrollPane(orderHistoryList);

        JButton refreshButton = DesignUtils.createStyledButton("Refresh", DesignUtils.SECONDARY_COLOR);
        refreshButton.addActionListener(e -> refreshOrderHistory());

        historyPanel.add(historyScroll, BorderLayout.CENTER);
        historyPanel.add(refreshButton, BorderLayout.SOUTH);

        return historyPanel;
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setOpaque(false);
        JButton logoutButton = DesignUtils.createStyledButton("Logout", DesignUtils.ACCENT_COLOR);
        logoutButton.addActionListener(e -> SessionManager.logout(this));
        footerPanel.add(logoutButton);
        return footerPanel;
    }

    private void handleCheckout() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty!");
            return;
        }

        JDialog checkoutDialog = new JDialog(this, "Checkout", true);
        checkoutDialog.setSize(400, 300);
        checkoutDialog.setLocationRelativeTo(this);

        JPanel checkoutPanel = DesignUtils.createStyledPanel("");
        checkoutPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField nameField = DesignUtils.createStyledTextField("Full Name");
        JTextField addressField = DesignUtils.createStyledTextField("Delivery Address");
        JTextField phoneField = DesignUtils.createStyledTextField("Phone Number");

        gbc.gridx = 0; gbc.gridy = 0;
        checkoutPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        checkoutPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        checkoutPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        checkoutPanel.add(addressField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        checkoutPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        checkoutPanel.add(phoneField, gbc);

        JButton confirmButton = DesignUtils.createStyledButton("Confirm Order", DesignUtils.SUCCESS_COLOR);
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        checkoutPanel.add(confirmButton, gbc);

        confirmButton.addActionListener(ev -> {
            String name = nameField.getText().trim();
            String address = addressField.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(checkoutDialog,
                        "Please fill in all fields!");
                return;
            }

            Order order = new Order(
                    new ArrayList<>(cart),
                    customerUsername,
                    name,
                    address,
                    phone
            );
            EcommerceSystem.addOrder(order);

            cart.clear();
            cartListModel.clear();
            totalAmount = 0.0;
            totalAmountLabel.setText("Total: $0.00");

            checkoutDialog.dispose();
            JOptionPane.showMessageDialog(this,
                    "Order placed successfully! Order ID: " + order.getOrderId());

        });

        checkoutDialog.add(checkoutPanel);
        checkoutDialog.setVisible(true);
    }

    private void refreshOrderHistory() {
        orderHistoryModel.clear();
        for (Order order : EcommerceSystem.getOrders()) {
            if (order.getCustomerUsername().equals(customerUsername)) {
                orderHistoryModel.addElement(DesignUtils.formatOrderDisplay(order));
            }
        }
    }

    private void refreshCatalogProducts() {
        catalogProducts.clear();
        catalogListModel.clear();
        for (Product product : EcommerceSystem.getProducts()) {
            if (product.getStatus().equals("APPROVED")) {
                catalogProducts.add(product);
                catalogListModel.addElement(DesignUtils.formatProductDisplay(product));
            }
        }
    }

    private void refreshAllData() {
        refreshCatalogProducts();
        refreshOrderHistory();
    }
}

class SellerDashboard extends JFrame {
    private DefaultListModel<String> productListModel;
    private DefaultListModel<String> orderListModel;
    private String sellerUsername;
    private final Runnable dataListener = this::refreshAllData;

    public SellerDashboard(String username) {
        this.sellerUsername = username;
        if (!SessionManager.hasRole("Seller")) {
            SessionManager.logout(this);
            return;
        }
        setTitle("Seller Dashboard - " + username);
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new DesignUtils.ModernPanel(
            new Color(0, 0, 0, 0),
            new Color(0, 0, 0, 0)
        ));

        initializeComponents();
        EcommerceSystem.registerDataChangeListener(dataListener);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                EcommerceSystem.unregisterDataChangeListener(dataListener);
            }
        });
        refreshAllData();
    }

    private void initializeComponents() {
        setLayout(new BorderLayout(20, 20));

        // Header
        add(createHeaderPanel(), BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainPanel.add(createProductPanel());
        mainPanel.add(createOrderPanel());

        add(mainPanel, BorderLayout.CENTER);

        // Footer
        add(createFooterPanel(), BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = DesignUtils.createStyledPanel("");
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel welcomeLabel = new JLabel("Seller Dashboard - " + sellerUsername, JLabel.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setForeground(DesignUtils.PRIMARY_COLOR);
        headerPanel.add(welcomeLabel);
        return headerPanel;
    }

    private JPanel createProductPanel() {
        JPanel productsPanel = DesignUtils.createStyledPanel("My Products");
        productsPanel.setLayout(new BorderLayout(10, 10));

        productListModel = new DefaultListModel<>();
        JList<String> productList = new JList<>(productListModel);
        productList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane productScroll = new JScrollPane(productList);

        JButton addButton = DesignUtils.createStyledButton("Add Product", DesignUtils.SUCCESS_COLOR);
        addButton.addActionListener(e -> addProduct());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(addButton);

        productsPanel.add(productScroll, BorderLayout.CENTER);
        productsPanel.add(buttonPanel, BorderLayout.SOUTH);

        return productsPanel;
    }

    private JPanel createOrderPanel() {
        JPanel ordersPanel = DesignUtils.createStyledPanel("Order Management");
        ordersPanel.setLayout(new BorderLayout(10, 10));

        orderListModel = new DefaultListModel<>();
        JList<String> orderList = new JList<>(orderListModel);
        orderList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane orderScroll = new JScrollPane(orderList);

        JButton confirmButton = DesignUtils.createStyledButton("Confirm Order", DesignUtils.SUCCESS_COLOR);
        JButton cancelButton = DesignUtils.createStyledButton("Cancel Order", DesignUtils.ERROR_COLOR);
        JButton refreshButton = DesignUtils.createStyledButton("Refresh", DesignUtils.ACCENT_COLOR);

        confirmButton.addActionListener(e -> handleOrderStatus(orderList, "CONFIRMED"));
        cancelButton.addActionListener(e -> handleOrderStatus(orderList, "CANCELLED"));
        refreshButton.addActionListener(e -> {
            refreshAllData();
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(refreshButton);

        ordersPanel.add(orderScroll, BorderLayout.CENTER);
        ordersPanel.add(buttonPanel, BorderLayout.SOUTH);

        return ordersPanel;
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setOpaque(false);
        JButton logoutButton = DesignUtils.createStyledButton("Logout", DesignUtils.ACCENT_COLOR);
        logoutButton.addActionListener(e -> SessionManager.logout(this));
        footerPanel.add(logoutButton);
        return footerPanel;
    }

    private void addProduct() {
        JDialog dialog = new JDialog(this, "Add New Product", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel panel = DesignUtils.createStyledPanel("");
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField nameField = DesignUtils.createStyledTextField("Product Name");
        JTextField priceField = DesignUtils.createStyledTextField("Price");
        JTextField stockField = DesignUtils.createStyledTextField("Stock");

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Price:"), gbc);
        gbc.gridx = 1;
        panel.add(priceField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 1;
        panel.add(stockField, gbc);

        JButton saveButton = DesignUtils.createStyledButton("Save", DesignUtils.SUCCESS_COLOR);
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(saveButton, gbc);

        saveButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int stock = Integer.parseInt(stockField.getText().trim());

                if (name.isEmpty() || price <= 0 || stock < 0) {
                    JOptionPane.showMessageDialog(dialog,
                            "Please enter valid values!");
                    return;
                }

                EcommerceSystem.addProduct(new SellerProduct(name, price, stock, sellerUsername));
                dialog.dispose();
                JOptionPane.showMessageDialog(this,
                        "Product added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog,
                        "Please enter valid numbers!");
            }
        });

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void handleOrderStatus(JList<String> orderList, String status) {
        int selectedIndex = orderList.getSelectedIndex();
        if (selectedIndex != -1) {
            Order selectedOrder = findSellerOrder(selectedIndex);
            if (selectedOrder != null) {
                // Check if trying to confirm a cancelled order
                if (status.equals("CONFIRMED") && selectedOrder.getStatus().equals("CANCELLED")) {
                    JOptionPane.showMessageDialog(this,
                        "Cannot confirm a cancelled order!",
                        "Operation Not Allowed",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Check if trying to cancel a confirmed order
                if (status.equals("CANCELLED") && selectedOrder.getStatus().equals("CONFIRMED")) {
                    JOptionPane.showMessageDialog(this,
                        "Cannot cancel a confirmed order!",
                        "Operation Not Allowed",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                selectedOrder.setStatus(status);
                EcommerceSystem.notifyDataChanged();
                JOptionPane.showMessageDialog(this,
                    "Order has been " + status.toLowerCase() + "!");
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Please select an order!");
        }
    }

    private void updateSellerProducts() {
        productListModel.clear();
        for (Product product : EcommerceSystem.getProducts()) {
            if (product instanceof SellerProduct) {
                SellerProduct sellerProduct = (SellerProduct) product;
                if (sellerProduct.getSeller().equals(sellerUsername)) {
                    productListModel.addElement(DesignUtils.formatProductDisplay(product));
                }
            }
        }
    }

    private void updateSellerOrders() {
        orderListModel.clear();
        for (Order order : EcommerceSystem.getOrders()) {
            for (Product product : order.getProducts()) {
                if (product instanceof SellerProduct &&
                        ((SellerProduct) product).getSeller().equals(sellerUsername)) {
                    orderListModel.addElement(DesignUtils.formatOrderDisplay(order));
                    break;
                }
            }
        }
    }

    private Order findSellerOrder(int displayIndex) {
        int currentIndex = -1;
        for (Order order : EcommerceSystem.getOrders()) {
            boolean containsSellerProduct = false;
            for (Product product : order.getProducts()) {
                if (product instanceof SellerProduct &&
                        ((SellerProduct) product).getSeller().equals(sellerUsername)) {
                    containsSellerProduct = true;
                    break;
                }
            }
            if (containsSellerProduct) {
                currentIndex++;
                if (currentIndex == displayIndex) {
                    return order;
                }
            }
        }
        return null;
    }

    private void refreshAllData() {
        updateSellerProducts();
        updateSellerOrders();
    }
}

class AdminDashboard extends JFrame {
    private DefaultListModel<String> productListModel;
    private JList<String> productList;
    private DefaultListModel<String> statsModel;
    private final Runnable dataListener = this::refreshAllData;

    public AdminDashboard() {
        if (!SessionManager.hasRole("Admin")) {
            SessionManager.logout(this);
            return;
        }
        setTitle("Admin Dashboard");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new DesignUtils.ModernPanel(
            new Color(0, 0, 0, 0),
            new Color(0, 0, 0, 0)
        ));

        initializeComponents();
        EcommerceSystem.registerDataChangeListener(dataListener);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                EcommerceSystem.unregisterDataChangeListener(dataListener);
            }
        });
        refreshAllData();
    }

    private void initializeComponents() {
        setLayout(new BorderLayout(20, 20));

        // Header
        add(createHeaderPanel(), BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainPanel.add(createProductManagementPanel());
        mainPanel.add(createSystemStatsPanel());

        add(mainPanel, BorderLayout.CENTER);

        // Footer
        add(createFooterPanel(), BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = DesignUtils.createStyledPanel("");
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel welcomeLabel = new JLabel("Admin Dashboard", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setForeground(DesignUtils.PRIMARY_COLOR);
        headerPanel.add(welcomeLabel);
        return headerPanel;
    }

    private JPanel createProductManagementPanel() {
        JPanel productPanel = DesignUtils.createStyledPanel("Product Management");
        productPanel.setLayout(new BorderLayout(10, 10));

        productListModel = new DefaultListModel<>();
        updateProductList();
        productList = new JList<>(productListModel);
        productList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane productScroll = new JScrollPane(productList);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setOpaque(false);

        JButton approveButton = DesignUtils.createStyledButton("Approve", DesignUtils.SUCCESS_COLOR);
        JButton rejectButton = DesignUtils.createStyledButton("Reject", DesignUtils.ERROR_COLOR);
        JButton editButton = DesignUtils.createStyledButton("Edit", DesignUtils.PRIMARY_COLOR);
        JButton deleteButton = DesignUtils.createStyledButton("Delete", DesignUtils.ERROR_COLOR);
        JButton refreshButton = DesignUtils.createStyledButton("Refresh", DesignUtils.ACCENT_COLOR);

        approveButton.addActionListener(e -> handleProductApproval("APPROVED"));
        rejectButton.addActionListener(e -> handleProductApproval("REJECTED"));
        editButton.addActionListener(e -> editProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        refreshButton.addActionListener(e -> refreshAllData());

        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        productPanel.add(productScroll, BorderLayout.CENTER);
        productPanel.add(buttonPanel, BorderLayout.SOUTH);

        return productPanel;
    }

    private JPanel createSystemStatsPanel() {
        JPanel statsPanel = DesignUtils.createStyledPanel("System Statistics");
        statsPanel.setLayout(new BorderLayout(10, 10));

        statsModel = new DefaultListModel<>();
        JList<String> statsList = new JList<>(statsModel);
        statsList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane statsScroll = new JScrollPane(statsList);

        JButton refreshButton = DesignUtils.createStyledButton("Refresh Stats", DesignUtils.SECONDARY_COLOR);
        refreshButton.addActionListener(e -> updateStatistics(statsModel));

        statsPanel.add(statsScroll, BorderLayout.CENTER);
        statsPanel.add(refreshButton, BorderLayout.SOUTH);

        updateStatistics(statsModel);

        return statsPanel;
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setOpaque(false);
        JButton logoutButton = DesignUtils.createStyledButton("Logout", DesignUtils.ACCENT_COLOR);
        logoutButton.addActionListener(e -> SessionManager.logout(this));
        footerPanel.add(logoutButton);
        return footerPanel;
    }

    private void handleProductApproval(String status) {
        int selectedIndex = productList.getSelectedIndex();
        if (selectedIndex != -1) {
            Product product = EcommerceSystem.getProducts().get(selectedIndex);
            if (product instanceof SellerProduct && product.getStatus().equals("PENDING")) {
                product.setStatus(status);
                EcommerceSystem.notifyDataChanged();
                JOptionPane.showMessageDialog(this,
                        "Product has been " + status.toLowerCase() + "!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Only pending seller products can be approved/rejected!");
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please select a product!");
        }
    }

    private void editProduct() {
        int selectedIndex = productList.getSelectedIndex();
        if (selectedIndex != -1) {
            Product selectedProduct = EcommerceSystem.getProducts().get(selectedIndex);

            JDialog dialog = new JDialog(this, "Edit Product", true);
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(this);

            JPanel panel = DesignUtils.createStyledPanel("");
            panel.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JTextField nameField = DesignUtils.createStyledTextField("");
            nameField.setText(selectedProduct.getName());
            JTextField priceField = DesignUtils.createStyledTextField("");
            priceField.setText(String.valueOf(selectedProduct.getPrice()));
            JTextField stockField = DesignUtils.createStyledTextField("");
            stockField.setText(String.valueOf(selectedProduct.getStock()));

            gbc.gridx = 0; gbc.gridy = 0;
            panel.add(new JLabel("Name:"), gbc);
            gbc.gridx = 1;
            panel.add(nameField, gbc);

            gbc.gridx = 0; gbc.gridy = 1;
            panel.add(new JLabel("Price:"), gbc);
            gbc.gridx = 1;
            panel.add(priceField, gbc);

            gbc.gridx = 0; gbc.gridy = 2;
            panel.add(new JLabel("Stock:"), gbc);
            gbc.gridx = 1;
            panel.add(stockField, gbc);

            JButton saveButton = DesignUtils.createStyledButton("Save Changes", DesignUtils.SUCCESS_COLOR);
            gbc.gridx = 0; gbc.gridy = 3;
            gbc.gridwidth = 2;
            panel.add(saveButton, gbc);

            saveButton.addActionListener(e -> {
                try {
                    String name = nameField.getText().trim();
                    double price = Double.parseDouble(priceField.getText().trim());
                    int stock = Integer.parseInt(stockField.getText().trim());

                    if (name.isEmpty() || price < 0 || stock < 0) {
                        JOptionPane.showMessageDialog(dialog,
                                "Please enter valid values!");
                        return;
                    }

                    if (selectedProduct instanceof SellerProduct) {
                        SellerProduct sp = (SellerProduct) selectedProduct;
                        SellerProduct updatedProduct = new SellerProduct(name, price, stock, sp.getSeller());
                        updatedProduct.setStatus(selectedProduct.getStatus());
                        EcommerceSystem.updateProduct(selectedIndex, updatedProduct);
                    } else {
                        EcommerceSystem.updateProduct(selectedIndex, new Product(name, price, stock));
                    }

                    dialog.dispose();
                    JOptionPane.showMessageDialog(this,
                            "Product updated successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog,
                            "Please enter valid numbers!");
                }
            });

            dialog.add(panel);
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please select a product to edit!");
        }
    }

    private void deleteProduct() {
        int selectedIndex = productList.getSelectedIndex();
        if (selectedIndex != -1) {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this product?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                EcommerceSystem.removeProduct(selectedIndex);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please select a product to delete!");
        }
    }

    private void updateProductList() {
        productListModel.clear();
        for (Product product : EcommerceSystem.getProducts()) {
            productListModel.addElement(DesignUtils.formatProductDisplay(product));
        }
    }

    private void updateStatistics(DefaultListModel<String> statsModel) {
        statsModel.clear();

        double totalRevenue = 0;
        int totalOrders = EcommerceSystem.getOrders().size();
        int pendingOrders = 0;
        int confirmedOrders = 0;
        int cancelledOrders = 0;
        int pendingProducts = 0;

        for (Order order : EcommerceSystem.getOrders()) {
            switch (order.getStatus()) {
                case "CONFIRMED":
                    totalRevenue += order.getTotalAmount();
                    confirmedOrders++;
                    break;
                case "PENDING":
                    pendingOrders++;
                    break;
                case "CANCELLED":
                    cancelledOrders++;
                    break;
            }
        }

        for (Product product : EcommerceSystem.getProducts()) {
            if (product instanceof SellerProduct && product.getStatus().equals("PENDING")) {
                pendingProducts++;
            }
        }

        statsModel.addElement(String.format("Total Revenue: $%.2f", totalRevenue));
        statsModel.addElement(String.format("Total Orders: %d", totalOrders));
        statsModel.addElement(String.format("Pending Orders: %d", pendingOrders));
        statsModel.addElement(String.format("Confirmed Orders: %d", confirmedOrders));
        statsModel.addElement(String.format("Cancelled Orders: %d", cancelledOrders));
        statsModel.addElement(String.format("Pending Products: %d", pendingProducts));

    }

    private void refreshAllData() {
        updateProductList();
        if (statsModel != null) {
            updateStatistics(statsModel);
        }
    }
}