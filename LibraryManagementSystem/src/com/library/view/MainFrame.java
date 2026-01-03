/**
 * 
 */
package com.library.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import com.library.model.Book;
import com.library.service.BookService;

/**
 * 
 */
public class MainFrame extends JFrame {

	private BookService bookService;
    private JTable bookTable;
    private BookTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> sortFieldCombo;
    private JRadioButton ascRadio, descRadio;
    private int currentPage = 1;
    private final int PAGE_SIZE = 10;
    
    public MainFrame() {
        bookService = new BookService();
        initComponents();
        loadBooks();
    }
    
    private void initComponents() {
        setTitle("图书馆图书管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        
        // 菜单栏
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("文件");
        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
        
        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 顶部面板 - 搜索和按钮
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        
        // 搜索面板
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("搜索："));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        
        JButton searchButton = new JButton("搜索");
        searchButton.addActionListener(e -> searchBooks());
        searchPanel.add(searchButton);
        
        JButton showAllButton = new JButton("显示全部");
        showAllButton.addActionListener(e -> loadBooks());
        searchPanel.add(showAllButton);
        
        topPanel.add(searchPanel, BorderLayout.WEST);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addButton = new JButton("添加图书");
        addButton.addActionListener(e -> showAddDialog());
        buttonPanel.add(addButton);
        
        JButton editButton = new JButton("修改图书");
        editButton.addActionListener(e -> showEditDialog());
        buttonPanel.add(editButton);
        
        JButton deleteButton = new JButton("删除图书");
        deleteButton.addActionListener(e -> deleteBook());
        buttonPanel.add(deleteButton);
        
        JButton refreshButton = new JButton("刷新");
        refreshButton.addActionListener(e -> loadBooks());
        buttonPanel.add(refreshButton);
        
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // 中间面板 - 表格
        tableModel = new BookTableModel();
        bookTable = new JTable(tableModel);
        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(bookTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // 底部面板 - 排序和分页
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        
        // 排序面板
        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sortPanel.add(new JLabel("排序字段："));
        
        sortFieldCombo = new JComboBox<>(new String[]{
            "图书ID", "书名", "作者", "类别", "价格", "入库时间"
        });
        sortPanel.add(sortFieldCombo);
        
        ascRadio = new JRadioButton("升序", true);
        descRadio = new JRadioButton("降序");
        ButtonGroup sortGroup = new ButtonGroup();
        sortGroup.add(ascRadio);
        sortGroup.add(descRadio);
        sortPanel.add(ascRadio);
        sortPanel.add(descRadio);
        
        JButton sortButton = new JButton("排序");
        sortButton.addActionListener(e -> sortBooks());
        sortPanel.add(sortButton);
        
        bottomPanel.add(sortPanel, BorderLayout.WEST);
        
        // 分页面板
        JPanel pagePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton prevButton = new JButton("上一页");
        prevButton.addActionListener(e -> prevPage());
        pagePanel.add(prevButton);
        
        JButton nextButton = new JButton("下一页");
        nextButton.addActionListener(e -> nextPage());
        pagePanel.add(nextButton);
        
        JLabel pageLabel = new JLabel("第 1 页");
        pagePanel.add(pageLabel);
        
        bottomPanel.add(pagePanel, BorderLayout.EAST);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadBooks() {
        List<Book> books = bookService.getBooksByPage(currentPage, PAGE_SIZE);
        tableModel.setBooks(books);
        updateStatus();
    }
    
    private void searchBooks() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadBooks();
        } else {
            List<Book> books = bookService.searchBooks(keyword);
            tableModel.setBooks(books);
            updateStatus();
        }
    }
    
    private void sortBooks() {
        String field = sortFieldCombo.getSelectedItem().toString();
        boolean ascending = ascRadio.isSelected();
        
        // 转换字段名
        String fieldName = "";
        switch (field) {
            case "图书ID": fieldName = "bookid"; break;
            case "书名": fieldName = "title"; break;
            case "作者": fieldName = "author"; break;
            case "类别": fieldName = "category"; break;
            case "价格": fieldName = "price"; break;
            case "入库时间": fieldName = "adddate"; break;
        }
        
        List<Book> books = bookService.sortBooks(fieldName, ascending);
        tableModel.setBooks(books);
    }
    
    private void showAddDialog() {
        AddBookDialog dialog = new AddBookDialog(this, bookService);
        dialog.setVisible(true);
        if (dialog.isSuccess()) {
            loadBooks();
        }
    }
    
    private void showEditDialog() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请先选择要修改的图书", 
                "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Book book = tableModel.getBookAt(selectedRow);
        EditBookDialog dialog = new EditBookDialog(this, bookService, book);
        dialog.setVisible(true);
        if (dialog.isSuccess()) {
            loadBooks();
        }
    }
    
    private void deleteBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的图书", 
                "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Book book = tableModel.getBookAt(selectedRow);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "确定要删除图书《" + book.getTitle() + "》吗？", 
            "确认删除", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String result = bookService.deleteBook(book.getBookId());
            JOptionPane.showMessageDialog(this, result);
            loadBooks();
        }
    }
    
    private void prevPage() {
        if (currentPage > 1) {
            currentPage--;
            loadBooks();
        }
    }
    
    private void nextPage() {
        int totalPages = bookService.getTotalPages(PAGE_SIZE);
        if (currentPage < totalPages) {
            currentPage++;
            loadBooks();
        }
    }
    
    private void updateStatus() {
        int total = bookService.getTotalPages(PAGE_SIZE);
        setTitle("图书馆图书管理系统 - 第 " + currentPage + " 页/共 " + total + " 页");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
