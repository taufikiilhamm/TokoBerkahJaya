package app;

import controller.UserController;
import helper.UIHelper;
import helper.ValidationHelper;
import model.User;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class FormUser extends JPanel {

    private final MenuUtama menuUtama;
    private final UserController controller;

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JTextField txtNamaLengkap;
    private JComboBox<String> cbRole;
    private JTextField txtSearch;
    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnTambah;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnReset;
    private JButton btnRefresh;
    
    private List<User> listUser = new ArrayList<>();
    private int selectedIdUser = -1;
    private JLabel lblTotalData;

    public FormUser(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        this.controller = new UserController();
        initUI();
        setupActions();
    }

    private void initUI() {
        setLayout(new BorderLayout(20, 15));
        setBackground(UIHelper.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ==================== HEADER ====================
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 2));
        titlePanel.setOpaque(false);
        JLabel lblTitle = UIHelper.createHeadingLabel("Kelola User");
        lblTitle.setFont(UIHelper.FONT_TITLE);
        JLabel lblSubtitle = UIHelper.createLabel("Kelola akun Administrator dan Kasir yang dapat mengakses sistem.");
        lblSubtitle.setForeground(UIHelper.TEXT_SECONDARY);
        titlePanel.add(lblTitle);
        titlePanel.add(lblSubtitle);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        // ==================== MAIN CONTENT ====================
        JPanel contentPanel = new JPanel(new BorderLayout(20, 0));
        contentPanel.setOpaque(false);

        // ==================== LEFT PANEL (FORM USER) ====================
        JPanel formPanel = UIHelper.createRoundedPanel(20);
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(350, 0));
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form Title
        JPanel formTitlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        formTitlePanel.setOpaque(false);
        
        JPanel iconUserPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                UIHelper.drawIcon(g2, "people", 0, 4, 16, UIHelper.SIDEBAR_BG);
                g2.dispose();
            }
        };
        iconUserPanel.setPreferredSize(new Dimension(20, 24));
        iconUserPanel.setOpaque(false);
        
        JLabel lblFormTitle = UIHelper.createHeadingLabel("Form User");
        formTitlePanel.add(iconUserPanel);
        formTitlePanel.add(lblFormTitle);
        
        formPanel.add(formTitlePanel);
        formPanel.add(Box.createVerticalStrut(15));

        // Form Fields
        txtUsername = UIHelper.createModernTextField();
        txtUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        txtPassword = UIHelper.createModernPasswordField();
        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        txtNamaLengkap = UIHelper.createModernTextField();
        txtNamaLengkap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        cbRole = new JComboBox<>(new String[]{"Admin", "Kasir"});
        UIHelper.styleComboBox(cbRole);
        cbRole.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        formPanel.add(createLabelWithStar("Username"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtUsername);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(createLabelWithStar("Password"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtPassword);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(createLabelWithStar("Nama Lengkap"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtNamaLengkap);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(createLabelWithStar("Role"));
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(cbRole);
        formPanel.add(Box.createVerticalStrut(20));

        // Buttons Panel — same pattern as FormBarang
        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        btnTambah = UIHelper.createModernButton("Tambah", UIHelper.PRIMARY, Color.WHITE);
        btnEdit   = UIHelper.createModernButton("Edit", UIHelper.WARNING, Color.WHITE);
        btnHapus  = UIHelper.createModernButton("Hapus", UIHelper.DANGER, Color.WHITE);
        btnReset  = UIHelper.createModernButton("Reset", UIHelper.SECONDARY, UIHelper.TEXT);

        btnPanel.add(btnTambah);
        btnPanel.add(btnEdit);
        btnPanel.add(btnHapus);
        btnPanel.add(btnReset);

        formPanel.add(btnPanel);
        contentPanel.add(formPanel, BorderLayout.WEST);

        // ==================== RIGHT PANEL (DATA USER) ====================
        JPanel tableContainer = UIHelper.createRoundedPanel(20);
        tableContainer.setBackground(Color.WHITE);
        tableContainer.setLayout(new BorderLayout(0, 10));
        tableContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top Controls: Title, Search, Refresh
        JPanel topControls = new JPanel(new BorderLayout());
        topControls.setOpaque(false);
        
        JPanel dataTitlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        dataTitlePanel.setOpaque(false);
        JPanel iconDataPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                UIHelper.drawIcon(g2, "people", 0, 4, 16, UIHelper.SIDEBAR_BG);
                g2.dispose();
            }
        };
        iconDataPanel.setPreferredSize(new Dimension(20, 24));
        iconDataPanel.setOpaque(false);
        JLabel lblDataTitle = UIHelper.createHeadingLabel("Data User");
        dataTitlePanel.add(iconDataPanel);
        dataTitlePanel.add(lblDataTitle);
        
        topControls.add(dataTitlePanel, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        searchPanel.setOpaque(false);
        txtSearch = UIHelper.createSearchField("Cari user...");
        btnRefresh = UIHelper.createModernButton("Refresh", UIHelper.PRIMARY, Color.WHITE);
        btnRefresh.setPreferredSize(new Dimension(100, 38));
        
        searchPanel.add(txtSearch);
        searchPanel.add(btnRefresh);
        
        topControls.add(searchPanel, BorderLayout.EAST);
        tableContainer.add(topControls, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new String[]{"No", "Username", "Nama Lengkap", "Role", "Status", "Aksi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return column == 5; }
        };
        table = new JTable(tableModel);
        UIHelper.styleTable(table);
        table.setRowHeight(38);
        
        // Custom Renderers for Badge
        table.getColumnModel().getColumn(3).setCellRenderer(new BadgeRenderer(false)); // Role
        table.getColumnModel().getColumn(4).setCellRenderer(new BadgeRenderer(true));  // Status
        
        // Action Buttons Column
        TableColumn aksiCol = table.getColumnModel().getColumn(5);
        aksiCol.setCellRenderer(new ActionButtonRenderer());
        aksiCol.setCellEditor(new ActionButtonEditor(new JCheckBox()));

        // Adjust Column Widths
        table.getColumnModel().getColumn(0).setPreferredWidth(40);   // No
        table.getColumnModel().getColumn(0).setMaxWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(130);  // Username
        table.getColumnModel().getColumn(2).setPreferredWidth(180);  // Nama Lengkap
        table.getColumnModel().getColumn(3).setPreferredWidth(90);   // Role
        table.getColumnModel().getColumn(3).setMinWidth(80);
        table.getColumnModel().getColumn(4).setPreferredWidth(90);   // Status
        table.getColumnModel().getColumn(4).setMinWidth(80);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);  // Aksi
        table.getColumnModel().getColumn(5).setMinWidth(95);
        table.getColumnModel().getColumn(5).setMaxWidth(110);

        JScrollPane scrollPane = UIHelper.createTableScrollPane(table);
        tableContainer.add(scrollPane, BorderLayout.CENTER);
        
        // Total Data Info
        JPanel bottomDataPanel = new JPanel(new BorderLayout());
        bottomDataPanel.setOpaque(false);
        lblTotalData = UIHelper.createLabel("Total Data: 0 user");
        bottomDataPanel.add(lblTotalData, BorderLayout.WEST);
        
        tableContainer.add(bottomDataPanel, BorderLayout.SOUTH);

        contentPanel.add(tableContainer, BorderLayout.CENTER);
        
        // ==================== WRAPPER ====================
        JPanel centerWrapper = new JPanel(new BorderLayout(0, 15));
        centerWrapper.setOpaque(false);
        centerWrapper.add(contentPanel, BorderLayout.CENTER);
        
        // ==================== INFO PANEL ====================
        JPanel infoPanel = UIHelper.createRoundedPanel(10);
        infoPanel.setBackground(new Color(230, 242, 255));
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIHelper.PRIMARY_LIGHT, 1),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        infoPanel.setLayout(new BorderLayout(8, 0));
        
        JLabel lblInfoIcon = new JLabel("ℹ");
        lblInfoIcon.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblInfoIcon.setForeground(UIHelper.PRIMARY_DARK);
        lblInfoIcon.setVerticalAlignment(SwingConstants.TOP);
        
        String infoText = "<html><body style='font-family:Segoe UI; font-size:11px; color:#333;'>" +
                "<b style='color:" + toHex(UIHelper.PRIMARY_DARK) + ";'>Informasi</b> &nbsp; " +
                "• Admin memiliki akses penuh ke seluruh menu. " +
                "• Kasir hanya dapat mengakses menu yang diperbolehkan. " +
                "• Akun kasir digunakan untuk transaksi penjualan." +
                "</body></html>";
        JLabel lblInfoContent = new JLabel(infoText);
        
        infoPanel.add(lblInfoIcon, BorderLayout.WEST);
        infoPanel.add(lblInfoContent, BorderLayout.CENTER);
        
        centerWrapper.add(infoPanel, BorderLayout.SOUTH);

        add(centerWrapper, BorderLayout.CENTER);
    }
    
    private String toHex(Color c) {
        return String.format("#%02x%02x%02x", c.getRed(), c.getGreen(), c.getBlue());
    }
    
    private void setupActions() {
        // Table Selection
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                if (row < listUser.size()) {
                    User u = listUser.get(row);
                    selectedIdUser = u.getIdUser();
                    txtUsername.setText(u.getUsername());
                    txtPassword.setText(""); 
                    txtNamaLengkap.setText(u.getNamaLengkap());
                    cbRole.setSelectedItem(u.getLevel());
                }
            }
        });

        // Search Field Realtime Filter
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { doSearch(); }
            @Override public void removeUpdate(DocumentEvent e) { doSearch(); }
            @Override public void changedUpdate(DocumentEvent e) { doSearch(); }
        });

        // Button Refresh
        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadData();
        });

        // Button Reset
        btnReset.addActionListener(e -> resetForm());

        // Button Tambah
        btnTambah.addActionListener(e -> handleTambah());

        // Button Edit
        btnEdit.addActionListener(e -> handleEdit());

        // Button Hapus
        btnHapus.addActionListener(e -> handleHapus());
    }

    private JPanel createLabelWithStar(String text) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panel.setOpaque(false);
        JLabel lbl = UIHelper.createLabel(text);
        JLabel star = new JLabel(" *");
        star.setForeground(Color.RED);
        star.setFont(UIHelper.FONT_REGULAR);
        panel.add(lbl);
        panel.add(star);
        return panel;
    }

    // ========================================================================
    // CRUD OPERATIONS
    // ========================================================================
    
    public void loadData() {
        listUser = controller.getAll();
        populateTable(listUser);
        resetForm();
    }

    private void doSearch() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            listUser = controller.getAll();
        } else {
            listUser = controller.search(keyword);
        }
        populateTable(listUser);
    }

    private void populateTable(List<User> list) {
        tableModel.setRowCount(0);
        int no = 1;
        for (User u : list) {
            tableModel.addRow(new Object[]{
                no++,
                u.getUsername(),
                u.getNamaLengkap(),
                u.getLevel(),
                "Aktif",
                ""
            });
        }
        lblTotalData.setText("Total Data: " + list.size() + " user");
    }

    private void resetForm() {
        selectedIdUser = -1;
        txtUsername.setText("");
        txtPassword.setText("");
        txtNamaLengkap.setText("");
        cbRole.setSelectedIndex(0);
        table.clearSelection();
    }

    private boolean validateForm(boolean isEdit) {
        if (!ValidationHelper.isNotEmpty(txtUsername.getText(), "Username")) return false;
        
        if (!isEdit && String.valueOf(txtPassword.getPassword()).trim().isEmpty()) {
            ValidationHelper.showWarning("Password tidak boleh kosong!");
            txtPassword.requestFocus();
            return false;
        }

        if (!ValidationHelper.isNotEmpty(txtNamaLengkap.getText(), "Nama Lengkap")) return false;
        
        if (cbRole.getSelectedItem() == null) {
            ValidationHelper.showWarning("Role harus dipilih!");
            return false;
        }
        
        return true;
    }

    private void handleTambah() {
        if (!validateForm(false)) return;

        String username = txtUsername.getText().trim();
        if (controller.isUsernameExists(username)) {
            ValidationHelper.showWarning("Username sudah digunakan.");
            txtUsername.requestFocus();
            return;
        }

        User u = new User();
        u.setUsername(username);
        u.setPassword(String.valueOf(txtPassword.getPassword()));
        u.setNamaLengkap(txtNamaLengkap.getText().trim());
        u.setLevel(cbRole.getSelectedItem().toString());

        if (controller.insert(u)) {
            ValidationHelper.showSuccess("Data user berhasil ditambahkan.");
            loadData();
        } else {
            ValidationHelper.showError("Gagal menambahkan data user.");
        }
    }

    private void handleEdit() {
        if (selectedIdUser == -1) {
            ValidationHelper.showWarning("Pilih data user yang akan diedit dari tabel.");
            return;
        }
        
        if (!validateForm(true)) return;

        String username = txtUsername.getText().trim();
        String role = cbRole.getSelectedItem().toString();

        User existingUser = controller.getById(selectedIdUser);
        if (existingUser != null && existingUser.getUsername().equalsIgnoreCase("admin")) {
            if (!role.equalsIgnoreCase("Admin")) {
                ValidationHelper.showWarning("Username 'admin' tidak boleh diubah rolenya menjadi Kasir.");
                cbRole.setSelectedItem("Admin");
                return;
            }
        }

        if (existingUser != null && !existingUser.getUsername().equalsIgnoreCase(username)) {
            if (controller.isUsernameExists(username)) {
                ValidationHelper.showWarning("Username sudah digunakan oleh user lain.");
                txtUsername.requestFocus();
                return;
            }
        }

        User u = new User();
        u.setIdUser(selectedIdUser);
        u.setUsername(username);
        u.setNamaLengkap(txtNamaLengkap.getText().trim());
        u.setLevel(role);
        
        String inputPassword = String.valueOf(txtPassword.getPassword());
        if (inputPassword.trim().isEmpty()) {
            u.setPassword(existingUser.getPassword());
        } else {
            u.setPassword(inputPassword);
        }

        if (controller.update(u)) {
            ValidationHelper.showSuccess("Data user berhasil diupdate.");
            loadData();
        } else {
            ValidationHelper.showError("Gagal mengupdate data user.");
        }
    }

    private void handleHapus() {
        if (selectedIdUser == -1) {
            ValidationHelper.showWarning("Pilih data user yang akan dihapus dari tabel.");
            return;
        }

        User existingUser = controller.getById(selectedIdUser);
        if (existingUser != null && existingUser.getUsername().equalsIgnoreCase("admin")) {
            ValidationHelper.showWarning("Akun Administrator tidak dapat dihapus.");
            return;
        }

        if (ValidationHelper.showConfirm("Yakin ingin menghapus user ini?")) {
            if (controller.delete(selectedIdUser)) {
                ValidationHelper.showSuccess("Data user berhasil dihapus.");
                loadData();
            } else {
                ValidationHelper.showError("Gagal menghapus data user.");
            }
        }
    }

    // ========================================================================
    // CUSTOM RENDERERS FOR BADGE & ACTION BUTTONS
    // ========================================================================

    class BadgeRenderer extends DefaultTableCellRenderer {
        private boolean isStatus;
        
        public BadgeRenderer(boolean isStatus) {
            this.isStatus = isStatus;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 6));
            panel.setBackground(isSelected ? table.getSelectionBackground() : (row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252)));
            
            String text = value != null ? value.toString() : "";
            JLabel label = new JLabel(text);
            label.setFont(new Font("Segoe UI", Font.BOLD, 11));
            label.setOpaque(true);
            label.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
            
            if (!isStatus) {
                // Role Badge
                if (text.equalsIgnoreCase("Admin")) {
                    label.setBackground(new Color(220, 242, 225));
                    label.setForeground(new Color(30, 120, 50));
                } else {
                    label.setBackground(new Color(255, 243, 205));
                    label.setForeground(new Color(180, 130, 10));
                }
            } else {
                // Status Badge — always green for "Aktif"
                label.setBackground(new Color(220, 242, 225));
                label.setForeground(new Color(30, 120, 50));
            }
            
            panel.add(label);
            return panel;
        }
    }
    
    // Custom Icons for Action Buttons
    class ActionIcon implements Icon {
        private boolean isEdit;
        public ActionIcon(boolean isEdit) { this.isEdit = isEdit; }
        
        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            Color bgColor = isEdit ? UIHelper.PRIMARY : UIHelper.DANGER;
            g2.setColor(bgColor);
            g2.fillRoundRect(x, y, 28, 28, 8, 8);
            
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.5f));
            if (isEdit) {
                // Draw pencil
                g2.drawLine(x+8, y+18, x+10, y+20);
                g2.drawLine(x+8, y+18, x+16, y+10);
                g2.drawLine(x+10, y+20, x+18, y+12);
                g2.drawLine(x+16, y+10, x+18, y+12);
            } else {
                // Draw trash
                g2.fillRect(x + 8, y + 9, 12, 2);
                g2.fillRect(x + 12, y + 7, 4, 2);
                g2.fillRect(x + 10, y + 12, 8, 10);
                g2.drawLine(x + 12, y + 14, x + 12, y + 19);
                g2.drawLine(x + 15, y + 14, x + 15, y + 19);
            }
            g2.dispose();
        }
        @Override public int getIconWidth() { return 28; }
        @Override public int getIconHeight() { return 28; }
    }

    class ActionButtonRenderer extends JPanel implements javax.swing.table.TableCellRenderer {
        private JButton btnEditRender;
        private JButton btnHapusRender;

        public ActionButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 6, 4));
            setOpaque(true);
            
            btnEditRender = new JButton(new ActionIcon(true));
            btnEditRender.setContentAreaFilled(false);
            btnEditRender.setBorderPainted(false);
            btnEditRender.setPreferredSize(new Dimension(28, 28));
            btnEditRender.setFocusPainted(false);
            
            btnHapusRender = new JButton(new ActionIcon(false));
            btnHapusRender.setContentAreaFilled(false);
            btnHapusRender.setBorderPainted(false);
            btnHapusRender.setPreferredSize(new Dimension(28, 28));
            btnHapusRender.setFocusPainted(false);
            
            add(btnEditRender);
            add(btnHapusRender);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setBackground(isSelected ? table.getSelectionBackground() : (row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252)));
            return this;
        }
    }

    class ActionButtonEditor extends DefaultCellEditor {
        protected JPanel panel;
        protected JButton btnEditTable;
        protected JButton btnHapusTable;
        private int editingRow = -1;

        public ActionButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
            panel.setOpaque(true);
            
            btnEditTable = new JButton(new ActionIcon(true));
            btnEditTable.setContentAreaFilled(false);
            btnEditTable.setBorderPainted(false);
            btnEditTable.setPreferredSize(new Dimension(28, 28));
            btnEditTable.setFocusPainted(false);
            btnEditTable.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            
            btnHapusTable = new JButton(new ActionIcon(false));
            btnHapusTable.setContentAreaFilled(false);
            btnHapusTable.setBorderPainted(false);
            btnHapusTable.setPreferredSize(new Dimension(28, 28));
            btnHapusTable.setFocusPainted(false);
            btnHapusTable.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            
            btnEditTable.addActionListener(e -> {
                int row = editingRow;
                fireEditingStopped();
                if (row >= 0 && row < listUser.size()) {
                    User u = listUser.get(row);
                    selectedIdUser = u.getIdUser();
                    txtUsername.setText(u.getUsername());
                    txtPassword.setText("");
                    txtNamaLengkap.setText(u.getNamaLengkap());
                    cbRole.setSelectedItem(u.getLevel());
                    table.setRowSelectionInterval(row, row);
                }
            });
            
            btnHapusTable.addActionListener(e -> {
                int row = editingRow;
                fireEditingStopped();
                if (row >= 0 && row < listUser.size()) {
                    User u = listUser.get(row);
                    selectedIdUser = u.getIdUser();
                    table.setRowSelectionInterval(row, row);
                    handleHapus();
                }
            });
            
            panel.add(btnEditTable);
            panel.add(btnHapusTable);
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            editingRow = row;
            panel.setBackground(table.getSelectionBackground());
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "";
        }
    }
}
