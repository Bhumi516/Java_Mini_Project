package library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Main GUI class for the Library Management System.
 */
public class MainGUI extends JFrame {
    private Library library;
    private JTabbedPane tabbedPane;
    
    // Dashboard Components
    private JLabel lblTotalBooks, lblAvailableBooks, lblIssuedBooks;

    // Books Components
    private DefaultTableModel tableModel;
    private JTable tableBooks;
    
    // Search Components
    private DefaultTableModel searchTableModel;
    private JTable searchTable;

    public MainGUI() {
        library = new Library();
        setTitle("Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen

        tabbedPane = new JTabbedPane();

        // Add tabs with colorful icons
        tabbedPane.addTab("📊 Dashboard", createDashboardPanel());
        tabbedPane.addTab("📚 Manage Books", createBooksPanel());
        tabbedPane.addTab("🔍 Search Catalog", createSearchPanel());

        tabbedPane.addChangeListener(e -> refreshData());

        add(tabbedPane, BorderLayout.CENTER);
        refreshData();
    }

    private JPanel createDashboardPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top Metrics Panel (Cards)
        JPanel metricsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        
        lblTotalBooks = createMetricCard(metricsPanel, "Total Books", new Color(70, 130, 180)); // Steel Blue
        lblAvailableBooks = createMetricCard(metricsPanel, "Available", new Color(46, 139, 87)); // Sea Green
        lblIssuedBooks = createMetricCard(metricsPanel, "Issued", new Color(178, 34, 34)); // Firebrick

        mainPanel.add(metricsPanel, BorderLayout.NORTH);

        // Center Chart Panel
        JPanel chartPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawDashboardChart(g, getWidth(), getHeight());
            }
        };
        chartPanel.setBorder(BorderFactory.createTitledBorder("Library Distribution Status"));
        mainPanel.add(chartPanel, BorderLayout.CENTER);

        return mainPanel;
    }

    private JLabel createMetricCard(JPanel parent, String title, Color color) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(color);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Subtle gradient overlay
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 255, 255, 30), 0, getHeight(), new Color(0, 0, 0, 30));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitle = new JLabel(title.toUpperCase());
        lblTitle.setForeground(new Color(255, 255, 255, 200));
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        card.add(lblTitle, BorderLayout.NORTH);

        JLabel lblValue = new JLabel("0");
        lblValue.setForeground(Color.WHITE);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 36));
        card.add(lblValue, BorderLayout.CENTER);

        parent.add(card);
        return lblValue;
    }

    private void drawDashboardChart(Graphics g, int w, int h) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int total = library.getTotalBooks();
        if (total == 0) {
            g2d.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            g2d.drawString("No data available to display chart.", w / 2 - 100, h / 2);
            return;
        }

        int available = library.getAvailableBooks();
        int issued = library.getIssuedBooks();

        int size = Math.min(w, h) - 120;
        int x = (w - size) / 2;
        int y = (h - size) / 2;

        int availableAngle = (int) ((available / (double) total) * 360);
        int issuedAngle = 360 - availableAngle;

        // Draw Shadows
        g2d.setColor(new Color(0, 0, 0, 20));
        g2d.fillOval(x + 5, y + 5, size, size);

        // Draw Available Slice
        g2d.setColor(new Color(46, 139, 87));
        g2d.fillArc(x, y, size, size, 90, availableAngle);
        
        // Draw Issued Slice
        g2d.setColor(new Color(178, 34, 34));
        g2d.fillArc(x, y, size, size, 90 + availableAngle, issuedAngle);

        // Center Hole (Donut look)
        g2d.setColor(getBackground());
        g2d.fillOval(x + size/4, y + size/4, size/2, size/2);

        // Legend
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 12));
        int legendX = x + size + 30;
        int legendY = y + size/2 - 20;

        g2d.setColor(new Color(46, 139, 87));
        g2d.fillRoundRect(legendX, legendY, 15, 15, 5, 5);
        g2d.setColor(Color.DARK_GRAY);
        g2d.drawString("Available (" + available + ")", legendX + 25, legendY + 12);
        
        g2d.setColor(new Color(178, 34, 34));
        g2d.fillRoundRect(legendX, legendY + 30, 15, 15, 5, 5);
        g2d.setColor(Color.DARK_GRAY);
        g2d.drawString("Issued (" + issued + ")", legendX + 25, legendY + 42);
    }

    private JButton createStyledButton(String text, Color baseColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(baseColor);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover Effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(baseColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(baseColor);
            }
        });

        return btn;
    }

    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(245, 248, 255)); // Very light blue
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Modern Table Setup
        String[] columnNames = {"Book ID", "Title", "Author", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tableBooks = new JTable(tableModel);
        tableBooks.setRowHeight(35);
        tableBooks.setSelectionBackground(new Color(70, 130, 180, 40));
        tableBooks.setSelectionForeground(Color.BLACK);
        tableBooks.setShowVerticalLines(false);
        tableBooks.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        // Right-Click Context Menu
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem itemIssue = new JMenuItem("Issue Book");
        JMenuItem itemReturn = new JMenuItem("Return Book");
        JMenuItem itemDelete = new JMenuItem("Delete Book");
        
        itemIssue.addActionListener(e -> issueSelectedBook());
        itemReturn.addActionListener(e -> returnSelectedBook());
        itemDelete.addActionListener(e -> deleteSelectedBook());
        
        popupMenu.add(itemIssue);
        popupMenu.add(itemReturn);
        popupMenu.addSeparator();
        popupMenu.add(itemDelete);
        
        tableBooks.setComponentPopupMenu(popupMenu);

        // Double Click Support
        tableBooks.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = tableBooks.getSelectedRow();
                    if (row != -1) {
                        String status = (String) tableModel.getValueAt(row, 3);
                        if (status.equals("Available")) issueSelectedBook();
                        else returnSelectedBook();
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tableBooks);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 130, 180)), 
            "BOOK INVENTORY", 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(70, 130, 180)
        ));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Controls Setup
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        controlPanel.setOpaque(false);
        JButton btnAdd = createStyledButton("Add New Book", new Color(70, 130, 180));
        JButton btnDelete = createStyledButton("Delete", new Color(178, 34, 34));
        JButton btnIssue = createStyledButton("Issue", new Color(46, 139, 87));
        JButton btnReturn = createStyledButton("Return", new Color(218, 165, 32));

        JButton btnLogout = createStyledButton("Logout", new Color(100, 100, 100));

        btnAdd.addActionListener(e -> showAddBookDialog());
        btnDelete.addActionListener(e -> deleteSelectedBook());
        btnIssue.addActionListener(e -> issueSelectedBook());
        btnReturn.addActionListener(e -> returnSelectedBook());
        btnLogout.addActionListener(e -> logout());

        controlPanel.add(btnAdd);
        controlPanel.add(btnIssue);
        controlPanel.add(btnReturn);
        controlPanel.add(btnDelete);
        controlPanel.add(btnLogout);

        panel.add(controlPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(255, 253, 240)); // Very light yellow/cream
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(218, 165, 32), 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Search Input
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setOpaque(false);
        JTextField txtSearch = new JTextField(25);
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JButton btnSearch = createStyledButton("Search Catalog", new Color(70, 130, 180));
        topPanel.add(new JLabel("Find Book:"));
        topPanel.add(txtSearch);
        topPanel.add(btnSearch);
        panel.add(topPanel, BorderLayout.NORTH);

        // Modern Search Table Setup
        String[] columnNames = {"Book ID", "Title", "Author", "Availability"};
        searchTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        searchTable = new JTable(searchTableModel);
        searchTable.setRowHeight(30);
        searchTable.setShowVerticalLines(false);
        searchTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        searchTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(searchTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(218, 165, 32)), 
            "SEARCH RESULTS", 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(218, 165, 32)
        ));
        panel.add(scrollPane, BorderLayout.CENTER);

        btnSearch.addActionListener(e -> {
            String query = txtSearch.getText().trim();
            if (query.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a search term.", "Search", JOptionPane.WARNING_MESSAGE);
                return;
            }
            List<Book> results = library.searchBook(query);
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No books found matching '" + query + "'.", "Search", JOptionPane.INFORMATION_MESSAGE);
            }
            updateTableModel(searchTableModel, results);
        });

        return panel;
    }

    private void showAddBookDialog() {
        JTextField idField = new JTextField(10);
        JTextField titleField = new JTextField(20);
        JTextField authorField = new JTextField(20);

        JPanel myPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        myPanel.add(new JLabel("Book ID:"));
        myPanel.add(idField);
        myPanel.add(new JLabel("Title:"));
        myPanel.add(titleField);
        myPanel.add(new JLabel("Author:"));
        myPanel.add(authorField);

        int result = JOptionPane.showConfirmDialog(null, myPanel, 
                 "Add New Book", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String title = titleField.getText().trim();
                String author = authorField.getText().trim();
                
                if (title.isEmpty() || author.isEmpty()) {
                    throw new IllegalArgumentException("Title and Author cannot be empty.");
                }
                
                // Check if ID already exists
                boolean exists = library.getAllBooks().stream().anyMatch(b -> b.getBookId() == id);
                if (exists) {
                    JOptionPane.showMessageDialog(this, "Book ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                library.addBook(new Book(id, title, author, true));
                refreshData();
                JOptionPane.showMessageDialog(this, "Book added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format! Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteSelectedBook() {
        int selectedRow = tableBooks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int bookId = (int) tableModel.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete Book ID: " + bookId + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (library.deleteBook(bookId)) {
                refreshData();
                JOptionPane.showMessageDialog(this, "Book deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete book.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void issueSelectedBook() {
        int selectedRow = tableBooks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to issue.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int bookId = (int) tableModel.getValueAt(selectedRow, 0);
        if (library.issueBook(bookId)) {
            refreshData();
            JOptionPane.showMessageDialog(this, "Book issued successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Book is already issued or not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void returnSelectedBook() {
        int selectedRow = tableBooks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to return.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int bookId = (int) tableModel.getValueAt(selectedRow, 0);
        if (library.returnBook(bookId)) {
            refreshData();
            JOptionPane.showMessageDialog(this, "Book returned successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Book is already available or not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshData() {
        // Update Dashboard
        lblTotalBooks.setText(String.valueOf(library.getTotalBooks()));
        lblAvailableBooks.setText(String.valueOf(library.getAvailableBooks()));
        lblIssuedBooks.setText(String.valueOf(library.getIssuedBooks()));

        // Update Main Table
        updateTableModel(tableModel, library.getAllBooks());
        
        // Refresh visuals
        repaint();
    }

    private void updateTableModel(DefaultTableModel model, List<Book> books) {
        model.setRowCount(0); // clear existing
        for (Book book : books) {
            model.addRow(new Object[]{
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.isAvailable() ? "Available" : "Issued"
            });
        }
        
        // Apply Color Rendering to the Status Column (index 3)
        tableBooks.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if ("Available".equals(value)) {
                    c.setForeground(new Color(46, 139, 87));
                    setFont(getFont().deriveFont(Font.BOLD));
                } else {
                    c.setForeground(new Color(178, 34, 34));
                    setFont(getFont().deriveFont(Font.BOLD));
                }
                if (isSelected) c.setBackground(table.getSelectionBackground());
                else c.setBackground(Color.WHITE);
                return c;
            }
        });

        // Also apply to search table if it exists
        if (searchTable != null && searchTable.getColumnCount() > 3) {
            searchTable.getColumnModel().getColumn(3).setCellRenderer(tableBooks.getColumnModel().getColumn(3).getCellRenderer());
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginGUI().setVisible(true);
        }
    }
}
