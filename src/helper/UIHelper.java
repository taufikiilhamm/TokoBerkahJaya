package helper;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Helper untuk membuat komponen UI modern
 * Tema: Primary #4DA6FF, Background #F8F9FA, Card #FFFFFF, Text #333333
 */
public class UIHelper {

    // === WARNA TEMA ===
    public static final Color PRIMARY = new Color(77, 166, 255);
    public static final Color PRIMARY_DARK = new Color(45, 140, 240);
    public static final Color PRIMARY_LIGHT = new Color(200, 225, 255);
    public static final Color SECONDARY = Color.WHITE;
    public static final Color BACKGROUND = new Color(248, 249, 250);
    public static final Color CARD = Color.WHITE;
    public static final Color TEXT = new Color(51, 51, 51);
    public static final Color TEXT_SECONDARY = new Color(130, 130, 130);
    public static final Color BORDER_COLOR = new Color(222, 226, 230);
    public static final Color SUCCESS = new Color(40, 167, 69);
    public static final Color DANGER = new Color(220, 53, 69);
    public static final Color WARNING = new Color(255, 193, 7);
    public static final Color SIDEBAR_BG = new Color(30, 60, 114);
    public static final Color SIDEBAR_HOVER = new Color(50, 85, 150);
    public static final Color SIDEBAR_ACTIVE = new Color(77, 166, 255);

    // === FONT ===
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_REGULAR = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_TABLE = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_TABLE_HEADER = new Font("Segoe UI", Font.BOLD, 13);

    // ===================================================================
    // ROUNDED PANEL
    // ===================================================================
    public static JPanel createRoundedPanel(int radius) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), radius, radius));
                g2.dispose();
            }
        };
    }

    // ===================================================================
    // CARD PANEL (Dashboard Card)
    // ===================================================================
    public static JPanel createCardPanel(String title, String value, Color accentColor) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Shadow
                g2.setColor(new Color(0, 0, 0, 20));
                g2.fill(new RoundRectangle2D.Double(3, 3, getWidth() - 4, getHeight() - 4, 20, 20));

                // Card background
                g2.setColor(CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 4, getHeight() - 4, 20, 20));

                // Accent bar on left
                g2.setColor(accentColor);
                g2.fill(new RoundRectangle2D.Double(0, 0, 6, getHeight() - 4, 6, 6));

                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(220, 110));
        card.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 15));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(FONT_SMALL);
        lblTitle.setForeground(TEXT_SECONDARY);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(FONT_TITLE);
        lblValue.setForeground(TEXT);
        lblValue.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(lblTitle);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(lblValue);

        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }

    // ===================================================================
    // MODERN BUTTON
    // ===================================================================
    public static JButton createModernButton(String text, Color bgColor, Color fgColor) {
        JButton btn = new JButton(text) {
            private boolean isHovered = false;
            private boolean isPressed = false;

            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);
                setOpaque(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        isHovered = true;
                        repaint();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        isHovered = false;
                        isPressed = false;
                        repaint();
                    }
                    @Override
                    public void mousePressed(MouseEvent e) {
                        isPressed = true;
                        repaint();
                    }
                    @Override
                    public void mouseReleased(MouseEvent e) {
                        isPressed = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg = bgColor;
                if (isPressed) {
                    bg = bgColor.darker();
                } else if (isHovered) {
                    bg = bgColor.brighter().equals(Color.WHITE) ? bgColor.darker() : blendColors(bgColor, Color.WHITE, 0.2f);
                }

                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 12, 12));

                g2.setColor(fgColor);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);

                g2.dispose();
            }
        };
        btn.setFont(FONT_BUTTON);
        btn.setForeground(fgColor);
        btn.setPreferredSize(new Dimension(120, 38));
        return btn;
    }

    // ===================================================================
    // SIDEBAR BUTTON
    // ===================================================================
    public static JButton createSidebarButton(String text, boolean isActive) {
        JButton btn = new JButton(text) {
            private boolean hovered = false;
            private boolean active = isActive;

            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);
                setOpaque(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                setHorizontalAlignment(SwingConstants.LEFT);

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    @Override
                    public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (active) {
                    g2.setColor(SIDEBAR_ACTIVE);
                    g2.fill(new RoundRectangle2D.Double(8, 2, getWidth() - 16, getHeight() - 4, 10, 10));
                } else if (hovered) {
                    g2.setColor(SIDEBAR_HOVER);
                    g2.fill(new RoundRectangle2D.Double(8, 2, getWidth() - 16, getHeight() - 4, 10, 10));
                }

                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), 25, y);

                g2.dispose();
            }

            public void setActive(boolean b) {
                this.active = b;
                repaint();
            }
        };
        btn.setFont(FONT_REGULAR);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(220, 48));
        btn.setMaximumSize(new Dimension(220, 48));
        return btn;
    }

    // ===================================================================
    // MODERN TEXT FIELD
    // ===================================================================
    public static JTextField createModernTextField() {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 10, 10));
                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isFocusOwner() ? PRIMARY : BORDER_COLOR);
                g2.setStroke(new BasicStroke(isFocusOwner() ? 2f : 1f));
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, getWidth() - 1, getHeight() - 1, 10, 10));
                g2.dispose();
            }
        };
        field.setFont(FONT_REGULAR);
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        field.setPreferredSize(new Dimension(200, 38));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) { field.repaint(); }
            @Override
            public void focusLost(FocusEvent e) { field.repaint(); }
        });

        return field;
    }

    // ===================================================================
    // MODERN PASSWORD FIELD
    // ===================================================================
    public static JPasswordField createModernPasswordField() {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 10, 10));
                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isFocusOwner() ? PRIMARY : BORDER_COLOR);
                g2.setStroke(new BasicStroke(isFocusOwner() ? 2f : 1f));
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, getWidth() - 1, getHeight() - 1, 10, 10));
                g2.dispose();
            }
        };
        field.setFont(FONT_REGULAR);
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        field.setPreferredSize(new Dimension(200, 38));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) { field.repaint(); }
            @Override
            public void focusLost(FocusEvent e) { field.repaint(); }
        });

        return field;
    }

    // ===================================================================
    // MODERN TABLE
    // ===================================================================
    public static void styleTable(JTable table) {
        table.setFont(FONT_TABLE);
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(240, 240, 240));
        table.setRowHeight(32);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(PRIMARY_LIGHT);
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);

        // Header
        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_TABLE_HEADER);
        header.setForeground(Color.WHITE);
        header.setBackground(PRIMARY);
        header.setPreferredSize(new Dimension(header.getWidth(), 45));
        header.setReorderingAllowed(false);

        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setBackground(PRIMARY);
                label.setForeground(Color.WHITE);
                label.setFont(FONT_TABLE_HEADER);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return label;
            }
        });

        // Alternating row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(PRIMARY_LIGHT);
                    c.setForeground(TEXT);
                } else {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                    c.setForeground(TEXT);
                }
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });
    }

    public static JScrollPane createTableScrollPane(JTable table) {
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        sp.getViewport().setBackground(Color.WHITE);
        return sp;
    }

    // ===================================================================
    // MODERN COMBOBOX
    // ===================================================================
    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_REGULAR);
        combo.setBackground(Color.WHITE);
        combo.setForeground(TEXT);
        combo.setPreferredSize(new Dimension(200, 38));
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
    }

    // ===================================================================
    // MODERN LABEL
    // ===================================================================
    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_REGULAR);
        label.setForeground(TEXT);
        return label;
    }

    public static JLabel createHeadingLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SUBTITLE);
        label.setForeground(TEXT);
        return label;
    }

    // ===================================================================
    // SEARCH FIELD
    // ===================================================================
    public static JTextField createSearchField(String placeholder) {
        JTextField field = new JTextField() {
            private String ph = placeholder;
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g3 = (Graphics2D) g.create();
                    g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g3.setColor(TEXT_SECONDARY);
                    g3.setFont(getFont());
                    Insets insets = getInsets();
                    g3.drawString(ph, insets.left + 5, getHeight() / 2 + g3.getFontMetrics().getAscent() / 2 - 2);
                    g3.dispose();
                }
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isFocusOwner() ? PRIMARY : BORDER_COLOR);
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Double(0.5, 0.5, getWidth() - 1, getHeight() - 1, 20, 20));
                g2.dispose();
            }
        };
        field.setFont(FONT_REGULAR);
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        field.setPreferredSize(new Dimension(300, 38));

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) { field.repaint(); }
            @Override
            public void focusLost(FocusEvent e) { field.repaint(); }
        });

        return field;
    }

    // ===================================================================
    // HELPER UTILITY
    // ===================================================================
    private static Color blendColors(Color c1, Color c2, float ratio) {
        int r = (int)(c1.getRed() * (1 - ratio) + c2.getRed() * ratio);
        int g = (int)(c1.getGreen() * (1 - ratio) + c2.getGreen() * ratio);
        int b = (int)(c1.getBlue() * (1 - ratio) + c2.getBlue() * ratio);
        return new Color(Math.min(r, 255), Math.min(g, 255), Math.min(b, 255));
    }

    public static void setUILookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("OptionPane.messageFont", FONT_REGULAR);
            UIManager.put("OptionPane.buttonFont", FONT_BUTTON);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===================================================================
    // DRAW ICON (Graphics2D shapes - no image files needed)
    // ===================================================================
    public static void drawIcon(Graphics2D g2, String type, int x, int y, int size, Color color) {
        Graphics2D g = (Graphics2D) g2.create();
        g.setColor(color);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        switch (type) {
            case "dashboard": {
                int gap = size / 6;
                int s = (size - gap) / 2;
                g.fillRoundRect(x, y, s, s, 3, 3);
                g.fillRoundRect(x + s + gap, y, s, s, 3, 3);
                g.fillRoundRect(x, y + s + gap, s, s, 3, 3);
                g.fillRoundRect(x + s + gap, y + s + gap, s, s, 3, 3);
                break;
            }
            case "kategori": {
                g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                int sp = size / 3;
                for (int i = 0; i < 3; i++) {
                    int ly = y + i * sp + sp / 2;
                    g.fillOval(x, ly - 2, 4, 4);
                    g.drawLine(x + 7, ly, x + size, ly);
                }
                break;
            }
            case "barang": {
                g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawRoundRect(x + 1, y + size / 5, size - 2, size - size / 5, 4, 4);
                g.drawLine(x + 1, y + size / 5 + (size - size / 5) / 3,
                           x + size - 1, y + size / 5 + (size - size / 5) / 3);
                break;
            }
            case "customer": {
                int headR = size / 4;
                int cx = x + size / 2;
                g.fillOval(cx - headR, y + 1, headR * 2, headR * 2);
                g.fillArc(x + size / 6, y + headR * 2 + 2, size - size / 3, size - headR * 2 - 2, 0, 180);
                break;
            }
            case "transaksi": {
                g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawRoundRect(x + 2, y, size - 4, size, 3, 3);
                g.drawLine(x + 6, y + size / 4, x + size - 6, y + size / 4);
                g.drawLine(x + 6, y + size / 2, x + size - 6, y + size / 2);
                g.drawLine(x + 6, y + 3 * size / 4, x + size - 8, y + 3 * size / 4);
                break;
            }
            case "laporan": {
                int barW = size / 4;
                int gap = (size - 3 * barW) / 2;
                g.fillRoundRect(x, y + size * 2 / 3, barW, size / 3, 2, 2);
                g.fillRoundRect(x + barW + gap, y + size / 3, barW, size * 2 / 3, 2, 2);
                g.fillRoundRect(x + 2 * (barW + gap), y, barW, size, 2, 2);
                break;
            }
            case "logout": {
                g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(x + size / 2, y + 1, x + size, y + 1);
                g.drawLine(x + size, y + 1, x + size, y + size - 1);
                g.drawLine(x + size, y + size - 1, x + size / 2, y + size - 1);
                int ay = y + size / 2;
                g.drawLine(x, ay, x + size / 2 + 2, ay);
                g.drawLine(x, ay, x + size / 4, ay - size / 4);
                g.drawLine(x, ay, x + size / 4, ay + size / 4);
                break;
            }
            case "people": {
                int hr = size / 5;
                g.fillOval(x + size / 3 - hr, y + 1, hr * 2, hr * 2);
                g.fillArc(x + 1, y + hr * 2 + 2, size * 2 / 3 - 2, size - hr * 2 - 3, 0, 180);
                g.fillOval(x + 2 * size / 3 - hr + 1, y + 3, hr * 2, hr * 2);
                g.fillArc(x + size / 3 + 1, y + hr * 2 + 4, size * 2 / 3 - 2, size - hr * 2 - 5, 0, 180);
                break;
            }
            case "cart": {
                g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(x, y + 2, x + 4, y + 2);
                g.drawLine(x + 4, y + 2, x + size / 4 + 1, y + size - 6);
                g.drawLine(x + size / 4 + 1, y + size - 6, x + size - 3, y + size - 6);
                g.drawLine(x + size - 3, y + size - 6, x + size, y + 5);
                g.drawLine(x + size, y + 5, x + 6, y + 5);
                g.fillOval(x + size / 4, y + size - 4, 5, 5);
                g.fillOval(x + size - 6, y + size - 4, 5, 5);
                break;
            }
            case "money": {
                g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                int cx = x + size / 2;
                g.drawLine(cx, y + 1, cx, y + size - 1);
                g.drawArc(cx - size / 3, y + 2, 2 * size / 3, size / 3, 270, 180);
                g.drawArc(cx - size / 3, y + size / 3 + 1, 2 * size / 3, size / 3, 90, 180);
                break;
            }
            case "star": {
                int cx = x + size / 2;
                int cy = y + size / 2;
                int outerR = size / 2;
                int innerR = outerR / 2;
                int[] sx = new int[10];
                int[] sy = new int[10];
                for (int i = 0; i < 10; i++) {
                    double angle = -Math.PI / 2 + i * Math.PI / 5;
                    int r = (i % 2 == 0) ? outerR : innerR;
                    sx[i] = cx + (int) (r * Math.cos(angle));
                    sy[i] = cy + (int) (r * Math.sin(angle));
                }
                g.fillPolygon(sx, sy, 10);
                break;
            }
            case "inventory": {
                g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawRoundRect(x + 1, y + 3, size - 2, size - 3, 4, 4);
                g.fillRoundRect(x + size / 3, y, size / 3, 5, 2, 2);
                g.drawLine(x + 5, y + size / 3 + 2, x + size - 5, y + size / 3 + 2);
                g.drawLine(x + 5, y + size / 2 + 2, x + size - 5, y + size / 2 + 2);
                g.drawLine(x + 5, y + 2 * size / 3 + 2, x + size - 7, y + 2 * size / 3 + 2);
                break;
            }
            case "user": {
                int hr = size * 3 / 8;
                int cx = x + size / 2;
                g.fillOval(cx - hr, y, hr * 2, hr * 2);
                g.fillArc(x + 2, y + hr * 2 + 2, size - 4, size - hr * 2 - 2, 0, 180);
                break;
            }
        }
        g.dispose();
    }

    // ===================================================================
    // SIDEBAR BUTTON WITH ICON (overload)
    // ===================================================================
    public static JButton createSidebarButton(String text, String iconType, boolean isActive) {
        JButton btn = new JButton(text) {
            private boolean hovered = false;

            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);
                setOpaque(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                setHorizontalAlignment(SwingConstants.LEFT);
                putClientProperty("active", isActive);
                putClientProperty("iconType", iconType);

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    @Override
                    public void mouseExited(MouseEvent e) { hovered = false; repaint(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                boolean active = Boolean.TRUE.equals(getClientProperty("active"));

                if (active) {
                    g2.setColor(SIDEBAR_ACTIVE);
                    g2.fill(new RoundRectangle2D.Double(8, 2, getWidth() - 16, getHeight() - 4, 10, 10));
                } else if (hovered) {
                    g2.setColor(SIDEBAR_HOVER);
                    g2.fill(new RoundRectangle2D.Double(8, 2, getWidth() - 16, getHeight() - 4, 10, 10));
                }

                String type = (String) getClientProperty("iconType");
                if (type != null) {
                    drawIcon(g2, type, 22, (getHeight() - 18) / 2, 18, Color.WHITE);
                }

                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), type != null ? 48 : 25, textY);

                g2.dispose();
            }
        };
        btn.setFont(FONT_REGULAR);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setMaximumSize(new Dimension(220, 45));
        return btn;
    }

    // ===================================================================
    // DASHBOARD CARD (Modern with circular icon)
    // ===================================================================
    public static JPanel createDashboardCard(String title, JLabel lblValue, String subtitle,
                                              Color iconBg, String iconType) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Double(2, 2, getWidth() - 2, getHeight() - 2, 16, 16));

                g2.setColor(CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 2, getHeight() - 2, 16, 16));

                int iconDiam = 34;
                int iconX = 10;
                int iconY = (getHeight() - iconDiam) / 2;
                g2.setColor(iconBg);
                g2.fillOval(iconX, iconY, iconDiam, iconDiam);

                drawIcon(g2, iconType, iconX + 9, iconY + 9, 16, Color.WHITE);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(8, 55, 8, 10));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblTitle.setForeground(TEXT_SECONDARY);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblValue.setForeground(TEXT);
        lblValue.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblSub.setForeground(TEXT_SECONDARY);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        textPanel.add(lblTitle);
        textPanel.add(Box.createVerticalStrut(3));
        textPanel.add(lblValue);
        textPanel.add(Box.createVerticalStrut(2));
        textPanel.add(lblSub);

        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }
}
