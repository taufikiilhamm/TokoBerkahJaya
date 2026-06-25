package app;

import controller.*;
import helper.FormatHelper;
import helper.UIHelper;
import helper.ValidationHelper;
import model.Barang;
import model.Penjualan;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class MenuUtama extends JFrame {

    private final User activeUser;
    private final boolean isAdmin;
    
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    private JLabel lblJamHeader;
    
    // Sidebar Buttons
    private JButton btnDashboard;
    private JButton btnKategori;
    private JButton btnBarang;
    private JButton btnCustomer;
    private JButton btnTransaksi;
    private JButton btnLaporan;
    private JButton btnUser;
    private JButton btnLogout;

    // Panels
    private JPanel panelDashboard;
    private JPanel cardsPanel;
    private DefaultTableModel modelPesanan;
    private DefaultTableModel modelProduk;
    private DefaultTableModel modelStok;
    
    private FormKategori formKategori;
    private FormBarang formBarang;
    private FormCustomer formCustomer;
    private FormTransaksi formTransaksi;
    private FormLaporan formLaporan;
    private FormUser formUser;

    public MenuUtama(User user) {
        this.activeUser = user;
        this.isAdmin = "Admin".equalsIgnoreCase(user.getLevel());
        initUI();
        startClock();
        refreshDashboard();
    }

    private void initUI() {
        String roleLabel = isAdmin ? "Administrator" : activeUser.getNamaLengkap();
        setTitle("Sistem Penjualan Toko Berkah Jaya - " + roleLabel + " (" + activeUser.getLevel() + ")");
        setSize(1280, 800);
        setMinimumSize(new Dimension(1024, 768));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UIHelper.BORDER_COLOR));

        JLabel lblTitle = new JLabel("   TOKO BERKAH JAYA");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(UIHelper.PRIMARY);
        
        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 12));
        rightHeader.setOpaque(false);
        
        // Jam Icon + Text
        JPanel pnlJam = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        pnlJam.setOpaque(false);
        JPanel iconJam = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIHelper.TEXT_SECONDARY);
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(2, 2, 16, 16);
                g2.drawLine(10, 5, 10, 10);
                g2.drawLine(10, 10, 14, 10);
                g2.dispose();
            }
        };
        iconJam.setPreferredSize(new Dimension(20, 20));
        iconJam.setOpaque(false);
        
        lblJamHeader = new JLabel("00:00:00 00-00-0000");
        lblJamHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblJamHeader.setForeground(UIHelper.TEXT_SECONDARY);
        pnlJam.add(iconJam);
        pnlJam.add(lblJamHeader);
        
        // Separator
        JLabel lblSep = new JLabel("  |  ");
        lblSep.setForeground(UIHelper.BORDER_COLOR);
        
        // User Info
        JPanel userInfoPanel = new JPanel();
        userInfoPanel.setLayout(new BoxLayout(userInfoPanel, BoxLayout.Y_AXIS));
        userInfoPanel.setOpaque(false);
        
        JLabel lblUserName = new JLabel(activeUser.getNamaLengkap());
        lblUserName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUserName.setForeground(UIHelper.TEXT);
        lblUserName.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        JLabel lblUserRole = new JLabel(activeUser.getLevel());
        lblUserRole.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUserRole.setForeground(UIHelper.TEXT_SECONDARY);
        lblUserRole.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        userInfoPanel.add(lblUserName);
        userInfoPanel.add(lblUserRole);
        
        // User Avatar
        JPanel userAvatarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIHelper.PRIMARY_LIGHT);
                g2.fillOval(0, 0, 40, 40);
                UIHelper.drawIcon(g2, "user", 10, 10, 20, UIHelper.PRIMARY_DARK);
                g2.dispose();
            }
        };
        userAvatarPanel.setPreferredSize(new Dimension(40, 40));
        userAvatarPanel.setOpaque(false);
        
        rightHeader.add(pnlJam);
        rightHeader.add(lblSep);
        rightHeader.add(userInfoPanel);
        rightHeader.add(userAvatarPanel);
        rightHeader.add(Box.createHorizontalStrut(10));

        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(rightHeader, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Sidebar
        initSidebar();
        add(sidebarPanel, BorderLayout.WEST);

        // Content Area (CardLayout)
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UIHelper.BACKGROUND);

        // Initialize Panels
        initDashboardPanel();
        formCustomer = new FormCustomer(this);
        formTransaksi = new FormTransaksi(this, activeUser);
        formLaporan = new FormLaporan(this);

        contentPanel.add(panelDashboard, "Dashboard");
        contentPanel.add(formCustomer, "Customer");
        contentPanel.add(formTransaksi, "Transaksi");
        contentPanel.add(formLaporan, "Laporan");

        if (isAdmin) {
            formKategori = new FormKategori(this);
            formBarang = new FormBarang(this);
            formUser = new FormUser(this);
            contentPanel.add(formKategori, "Kategori");
            contentPanel.add(formBarang, "Barang");
            contentPanel.add(formUser, "User");
        }

        add(contentPanel, BorderLayout.CENTER);

        // Status Bar
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        statusPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UIHelper.BORDER_COLOR));
        statusPanel.setBackground(Color.WHITE);
        
        JLabel lblStatus = new JLabel("Login sebagai: " + activeUser.getNamaLengkap() + " (" + activeUser.getLevel() + ")");
        lblStatus.setFont(UIHelper.FONT_SMALL);
        lblStatus.setForeground(UIHelper.TEXT_SECONDARY);
        
        JLabel lblVersion = new JLabel("Aplikasi Kasir & Manajemen Penjualan   v1.0.0");
        lblVersion.setFont(UIHelper.FONT_SMALL);
        lblVersion.setForeground(UIHelper.TEXT_SECONDARY);
        
        JPanel pnlStatusLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pnlStatusLeft.setOpaque(false);
        pnlStatusLeft.add(lblStatus);
        
        JPanel pnlStatusRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        pnlStatusRight.setOpaque(false);
        pnlStatusRight.add(lblVersion);
        
        statusPanel.setLayout(new BorderLayout());
        statusPanel.add(pnlStatusLeft, BorderLayout.WEST);
        statusPanel.add(pnlStatusRight, BorderLayout.EAST);
        statusPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UIHelper.BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        add(statusPanel, BorderLayout.SOUTH);

        // Action Listeners
        setupSidebarActions();
        
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                handleLogout();
            }
        });
    }

    private void initSidebar() {
        sidebarPanel = new JPanel();
        sidebarPanel.setBackground(UIHelper.SIDEBAR_BG);
        sidebarPanel.setPreferredSize(new Dimension(250, getHeight()));
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        btnDashboard = UIHelper.createSidebarButton("Dashboard", "dashboard", true);
        btnCustomer = UIHelper.createSidebarButton("Data Customer", "people", false);
        btnTransaksi = UIHelper.createSidebarButton("Transaksi Penjualan", "transaksi", false);
        btnLaporan = UIHelper.createSidebarButton("Laporan Penjualan", "laporan", false);
        if (isAdmin) {
            btnUser = UIHelper.createSidebarButton("Kelola User", "user", false);
        }
        btnLogout = UIHelper.createSidebarButton("Logout", "logout", false);

        sidebarPanel.add(btnDashboard);
        sidebarPanel.add(Box.createVerticalStrut(10));

        if (isAdmin) {
            btnKategori = UIHelper.createSidebarButton("Data Kategori", "kategori", false);
            btnBarang = UIHelper.createSidebarButton("Data Barang", "inventory", false);
            
            sidebarPanel.add(btnKategori);
            sidebarPanel.add(Box.createVerticalStrut(10));
            sidebarPanel.add(btnBarang);
            sidebarPanel.add(Box.createVerticalStrut(10));
        }

        sidebarPanel.add(btnCustomer);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(btnTransaksi);
        sidebarPanel.add(Box.createVerticalStrut(10));
        sidebarPanel.add(btnLaporan);
        if (isAdmin) {
            sidebarPanel.add(Box.createVerticalStrut(10));
            sidebarPanel.add(btnUser);
        }
        sidebarPanel.add(Box.createVerticalGlue());
        sidebarPanel.add(btnLogout);
    }
    
    private void initDashboardPanel() {
        panelDashboard = new JPanel(new BorderLayout());
        panelDashboard.setBackground(UIHelper.BACKGROUND);
        
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(UIHelper.BACKGROUND);
        container.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Header Section (Welcome Text)
        JPanel headerSection = new JPanel(new BorderLayout());
        headerSection.setOpaque(false);
        headerSection.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        headerSection.setAlignmentX(Component.LEFT_ALIGNMENT);

        String welcomeText = isAdmin ? "Selamat Datang, Administrator!" : "Selamat Datang, Kasir!";
        JLabel lblWelcome = new JLabel(welcomeText);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblWelcome.setForeground(UIHelper.TEXT);
        
        JLabel lblSubtitle = new JLabel("Berikut informasi ringkasan toko hari ini.");
        lblSubtitle.setFont(UIHelper.FONT_REGULAR);
        lblSubtitle.setForeground(UIHelper.TEXT_SECONDARY);
        lblSubtitle.setBorder(BorderFactory.createEmptyBorder(2, 0, 0, 0));
        
        JPanel textGroup = new JPanel(new GridLayout(2, 1));
        textGroup.setOpaque(false);
        textGroup.add(lblWelcome);
        textGroup.add(lblSubtitle);
        
        headerSection.add(textGroup, BorderLayout.WEST);
        
        // Cards
        cardsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        cardsPanel.setBackground(UIHelper.BACKGROUND);
        cardsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        cardsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Middle Row (Pesanan Terakhir & Produk Sering Dibeli)
        JPanel middleRow = new JPanel(new GridLayout(1, 2, 20, 0));
        middleRow.setOpaque(false);
        middleRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));
        middleRow.setPreferredSize(new Dimension(1000, 210));
        middleRow.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        middleRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel pnlPesanan = createTablePanel("Pesanan Terakhir", "laporan", "Lihat Semua", e -> showMenu("Laporan", btnLaporan));
        JPanel pnlProduk = createTablePanel("Produk Yang Sering Dibeli", "star", "Lihat Semua", 
            e -> {
                if (isAdmin) {
                    showMenu("Barang", btnBarang);
                } else {
                    showMenu("Dashboard", btnDashboard);
                }
            });
        
        modelPesanan = new DefaultTableModel(new String[]{"No. Faktur", "Customer", "Total Belanja", "Tanggal"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblPesanan = new JTable(modelPesanan);
        UIHelper.styleTable(tblPesanan);
        pnlPesanan.add(UIHelper.createTableScrollPane(tblPesanan), BorderLayout.CENTER);
        
        modelProduk = new DefaultTableModel(new String[]{"No.", "Nama Barang", "Terjual", "Satuan"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblProduk = new JTable(modelProduk);
        UIHelper.styleTable(tblProduk);
        pnlProduk.add(UIHelper.createTableScrollPane(tblProduk), BorderLayout.CENTER);
        
        middleRow.add(pnlPesanan);
        middleRow.add(pnlProduk);
        
        container.add(headerSection);
        container.add(Box.createVerticalStrut(10));
        
        // Wrapper for cards to keep them left-aligned
        JPanel wrapperCards = new JPanel(new BorderLayout());
        wrapperCards.setOpaque(false);
        wrapperCards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        wrapperCards.setAlignmentX(Component.LEFT_ALIGNMENT);
        wrapperCards.add(cardsPanel, BorderLayout.WEST);
        
        container.add(wrapperCards);
        container.add(middleRow);
        
        // Bottom Row (Informasi Stok Barang) — Admin only
        if (isAdmin) {
            JPanel bottomRow = new JPanel(new BorderLayout());
            bottomRow.setOpaque(false);
            bottomRow.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
            bottomRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));
            bottomRow.setPreferredSize(new Dimension(1000, 260));
            bottomRow.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            JPanel pnlStok = createTablePanel("Informasi Stok Barang", "inventory", "Lihat Semua", e -> showMenu("Barang", btnBarang));
            
            modelStok = new DefaultTableModel(new String[]{"No.", "Nama Barang", "Stok", "Satuan", "Status"}, 0) {
                @Override public boolean isCellEditable(int r, int c) { return false; }
            };
            JTable tblStok = new JTable(modelStok);
            UIHelper.styleTable(tblStok);
            
            // Status Column Renderer for Stok
            tblStok.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 5));
                    panel.setBackground(isSelected ? table.getSelectionBackground() : (row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252)));
                    
                    String status = value != null ? value.toString() : "";
                    JLabel label = new JLabel(status);
                    label.setFont(new Font("Segoe UI", Font.BOLD, 11));
                    label.setOpaque(true);
                    label.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
                    
                    if (status.equals("Aman")) {
                        label.setBackground(new Color(230, 245, 233));
                        label.setForeground(UIHelper.SUCCESS);
                    } else {
                        label.setBackground(new Color(255, 243, 224));
                        label.setForeground(UIHelper.WARNING.darker());
                    }
                    
                    panel.add(label);
                    return panel;
                }
            });
            
            pnlStok.add(UIHelper.createTableScrollPane(tblStok), BorderLayout.CENTER);
            bottomRow.add(pnlStok, BorderLayout.CENTER);
            container.add(bottomRow);
        }
        
        JScrollPane mainScroll = new JScrollPane(container);
        mainScroll.setBorder(null);
        mainScroll.getViewport().setBackground(UIHelper.BACKGROUND);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        panelDashboard.add(mainScroll, BorderLayout.CENTER);
    }
    
    private JPanel createTablePanel(String title, String iconType, String btnText, ActionListener action) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIHelper.BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        JPanel titleGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titleGroup.setOpaque(false);
        
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIHelper.PRIMARY_LIGHT);
                g2.fillRoundRect(0, 0, 28, 28, 8, 8);
                UIHelper.drawIcon(g2, iconType, 6, 6, 16, UIHelper.PRIMARY_DARK);
                g2.dispose();
            }
        };
        iconPanel.setPreferredSize(new Dimension(28, 28));
        iconPanel.setOpaque(false);
        
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTitle.setForeground(UIHelper.TEXT);
        
        titleGroup.add(iconPanel);
        titleGroup.add(lblTitle);
        
        JButton btnLihat = UIHelper.createModernButton(btnText, UIHelper.PRIMARY, Color.WHITE);
        btnLihat.setPreferredSize(new Dimension(95, 30));
        btnLihat.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnLihat.addActionListener(action);
        
        header.add(titleGroup, BorderLayout.WEST);
        header.add(btnLihat, BorderLayout.EAST);
        
        panel.add(header, BorderLayout.NORTH);
        return panel;
    }
    
    public void refreshDashboard() {
        if(cardsPanel == null) return;
        cardsPanel.removeAll();
        
        // Fetch data
        CustomerController cc = new CustomerController();
        LaporanController lc = new LaporanController();
        
        int totalCustomer = cc.getTotal();
        int totalTransaksiHariIni = lc.getTransaksiHariIni();
        
        if (isAdmin) {
            // Admin: 5 cards
            KategoriController kc = new KategoriController();
            BarangController bc = new BarangController();
            
            int totalKategori = kc.getTotal();
            int totalBarang = bc.getTotal();
            int totalTransaksiAll = lc.getTotalTransaksi();
            double totalPendapatan = lc.getTotalPendapatan();
            
            cardsPanel.add(UIHelper.createDashboardCard("Total Kategori", new JLabel(String.valueOf(totalKategori)), "Semua kategori", new Color(224, 242, 254), "dashboard"));
            cardsPanel.add(UIHelper.createDashboardCard("Total Barang", new JLabel(String.valueOf(totalBarang)), "Semua barang", new Color(220, 252, 231), "inventory"));
            cardsPanel.add(UIHelper.createDashboardCard("Total Customer", new JLabel(String.valueOf(totalCustomer)), "Terdaftar", new Color(254, 243, 199), "people"));
            cardsPanel.add(UIHelper.createDashboardCard("Transaksi Hari Ini", new JLabel(String.valueOf(totalTransaksiHariIni)), "Dari " + totalTransaksiAll + " transaksi", new Color(243, 232, 255), "cart"));
            cardsPanel.add(UIHelper.createDashboardCard("Total Pendapatan", new JLabel(FormatHelper.formatCurrency(totalPendapatan)), "Semua pendapatan", new Color(254, 226, 226), "money"));
        } else {
            // Kasir: 3 cards
            double pendapatanHariIni = lc.getPendapatanHariIni();
            int totalTransaksiAll = lc.getTotalTransaksi();
            
            cardsPanel.add(UIHelper.createDashboardCard("Total Customer", new JLabel(String.valueOf(totalCustomer)), "Terdaftar", new Color(254, 243, 199), "people"));
            cardsPanel.add(UIHelper.createDashboardCard("Transaksi Hari Ini", new JLabel(String.valueOf(totalTransaksiHariIni)), "Dari " + totalTransaksiAll + " transaksi", new Color(243, 232, 255), "cart"));
            cardsPanel.add(UIHelper.createDashboardCard("Pendapatan Hari Ini", new JLabel(FormatHelper.formatCurrency(pendapatanHariIni)), "Pendapatan hari ini", new Color(254, 226, 226), "money"));
        }
        
        cardsPanel.revalidate();
        cardsPanel.repaint();
        
        // Populate Pesanan Terakhir
        if(modelPesanan != null) {
            modelPesanan.setRowCount(0);
            List<Penjualan> topTransaksi = lc.getTop5TransaksiTerbaru();
            for (Penjualan p : topTransaksi) {
                modelPesanan.addRow(new Object[]{
                    p.getNoFaktur(),
                    p.getNamaCustomer(),
                    FormatHelper.formatCurrency(p.getTotalBayar()),
                    p.getTglTransaksi()
                });
            }
        }
        
        // Populate Produk Terlaris
        if(modelProduk != null) {
            modelProduk.setRowCount(0);
            List<Object[]> topProduk = lc.getTop5ProdukTerlaris();
            int no = 1;
            for (Object[] obj : topProduk) {
                modelProduk.addRow(new Object[]{
                    no++,
                    obj[0], // nama_barang
                    obj[1], // total_terjual
                    obj[2]  // satuan
                });
            }
        }
        
        // Populate Stok Barang (Admin only)
        if(isAdmin && modelStok != null) {
            modelStok.setRowCount(0);
            BarangController bc = new BarangController();
            List<Barang> allBarang = bc.getAll();
            int stokNo = 1;
            for (Barang b : allBarang) {
                String status = b.getStok() < 20 ? "Hampir Habis" : "Aman";
                modelStok.addRow(new Object[]{
                    stokNo++,
                    b.getNamaBarang(),
                    b.getStok(),
                    b.getSatuan(),
                    status
                });
            }
        }
    }

    private void setupSidebarActions() {
        btnDashboard.addActionListener(e -> showMenu("Dashboard", btnDashboard));
        btnCustomer.addActionListener(e -> showMenu("Customer", btnCustomer));
        btnTransaksi.addActionListener(e -> showMenu("Transaksi", btnTransaksi));
        btnLaporan.addActionListener(e -> showMenu("Laporan", btnLaporan));
        btnLogout.addActionListener(e -> handleLogout());
        
        if (isAdmin) {
            btnKategori.addActionListener(e -> showMenu("Kategori", btnKategori));
            btnBarang.addActionListener(e -> showMenu("Barang", btnBarang));
            btnUser.addActionListener(e -> showMenu("User", btnUser));
        }
    }

    private void resetSidebarButtons() {
        btnDashboard.putClientProperty("active", false);
        btnCustomer.putClientProperty("active", false);
        btnTransaksi.putClientProperty("active", false);
        btnLaporan.putClientProperty("active", false);
        
        btnDashboard.repaint();
        btnCustomer.repaint();
        btnTransaksi.repaint();
        btnLaporan.repaint();
        
        if (isAdmin) {
            btnKategori.putClientProperty("active", false);
            btnBarang.putClientProperty("active", false);
            btnUser.putClientProperty("active", false);
            btnKategori.repaint();
            btnBarang.repaint();
            btnUser.repaint();
        }
    }

    public void showMenu(String name, JButton activeBtn) {
        cardLayout.show(contentPanel, name);
        resetSidebarButtons();
        
        if(activeBtn != null) {
            activeBtn.putClientProperty("active", true);
            activeBtn.repaint();
        }
        
        if (name.equals("Dashboard")) refreshDashboard();
        if (name.equals("Customer")) formCustomer.loadData();
        if (name.equals("Transaksi")) formTransaksi.resetForm();
        if (name.equals("Laporan")) formLaporan.loadData();
        
        if (isAdmin) {
            if (name.equals("Kategori")) formKategori.loadData();
            if (name.equals("Barang")) formBarang.loadData();
            if (name.equals("User")) formUser.loadData();
        }
    }
    
    private void handleLogout() {
        if (ValidationHelper.showConfirm("Apakah Anda yakin ingin keluar?")) {
            new FormLogin().setVisible(true);
            this.dispose();
        }
    }

    private void startClock() {
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss \n dd-MM-yyyy");
                if (lblJamHeader != null) {
                    lblJamHeader.setText(sdf.format(new Date()).replace("\n", " "));
                }
            }
        });
        timer.start();
    }
}
