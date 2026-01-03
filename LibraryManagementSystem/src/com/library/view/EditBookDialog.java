/**
 * 
 */
package com.library.view;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.library.model.Book;
import com.library.service.BookService;

/**
 * 
 */
public class EditBookDialog extends JDialog {

	private BookService bookService;
    private Book originalBook;
    private boolean success = false;
    
    // 界面组件
    private JTextField idField, titleField, authorField, isbnField;
    private JTextField categoryField, priceField, totalCopiesField, availableCopiesField;
    private JTextField publisherField, publishDateField;
    
    public EditBookDialog(JFrame parent, BookService bookService, Book book) {
        super(parent, "修改图书信息", true);
        this.bookService = bookService;
        this.originalBook = book;
        initComponents();
        loadBookData();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 表单面板
        JPanel formPanel = new JPanel(new GridLayout(11, 2, 10, 10));
        
        // 图书ID（不可编辑）
        formPanel.add(new JLabel("图书ID："));
        idField = new JTextField();
        idField.setEditable(false);  // ID不能修改
        formPanel.add(idField);
        
        formPanel.add(new JLabel("书名*："));
        titleField = new JTextField();
        formPanel.add(titleField);
        
        formPanel.add(new JLabel("作者："));
        authorField = new JTextField();
        formPanel.add(authorField);
        
        formPanel.add(new JLabel("ISBN："));
        isbnField = new JTextField();
        formPanel.add(isbnField);
        
        formPanel.add(new JLabel("类别："));
        categoryField = new JTextField();
        formPanel.add(categoryField);
        
        formPanel.add(new JLabel("价格："));
        priceField = new JTextField();
        formPanel.add(priceField);
        
        formPanel.add(new JLabel("总数量*："));
        totalCopiesField = new JTextField();
        formPanel.add(totalCopiesField);
        
        formPanel.add(new JLabel("可借数量*："));
        availableCopiesField = new JTextField();
        formPanel.add(availableCopiesField);
        
        formPanel.add(new JLabel("出版社："));
        publisherField = new JTextField();
        formPanel.add(publisherField);
        
        formPanel.add(new JLabel("出版日期(yyyy-MM-dd)："));
        publishDateField = new JTextField();
        formPanel.add(publishDateField);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("保存");
        saveButton.addActionListener(e -> saveBook());
        buttonPanel.add(saveButton);
        
        JButton cancelButton = new JButton("取消");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadBookData() {
        if (originalBook == null) return;
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        idField.setText(originalBook.getBookId());
        titleField.setText(originalBook.getTitle());
        authorField.setText(originalBook.getAuthor());
        isbnField.setText(originalBook.getIsbn());
        categoryField.setText(originalBook.getCategory());
        priceField.setText(String.valueOf(originalBook.getPrice()));
        totalCopiesField.setText(String.valueOf(originalBook.getTotalCopies()));
        availableCopiesField.setText(String.valueOf(originalBook.getAvailableCopies()));
        publisherField.setText(originalBook.getPublisher());
        
        if (originalBook.getPublishDate() != null) {
            publishDateField.setText(sdf.format(originalBook.getPublishDate()));
        }
    }
    
    private void saveBook() {
        try {
            // 验证必填字段
            if (titleField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "书名不能为空", 
                    "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int totalCopies;
            try {
                totalCopies = Integer.parseInt(totalCopiesField.getText().trim());
                if (totalCopies <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "总数量必须是正整数", 
                    "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int availableCopies;
            try {
                availableCopies = Integer.parseInt(availableCopiesField.getText().trim());
                if (availableCopies < 0 || availableCopies > totalCopies) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "可借数量必须是0到总数之间的整数", 
                    "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double price = 0;
            if (!priceField.getText().trim().isEmpty()) {
                try {
                    price = Double.parseDouble(priceField.getText().trim());
                    if (price < 0) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "价格必须是正数", 
                        "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            Date publishDate = null;
            if (!publishDateField.getText().trim().isEmpty()) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    publishDate = sdf.parse(publishDateField.getText().trim());
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "日期格式应为yyyy-MM-dd", 
                        "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // 创建更新后的图书对象
            Book updatedBook = new Book();
            updatedBook.setBookId(originalBook.getBookId());  // ID不变
            updatedBook.setTitle(titleField.getText().trim());
            updatedBook.setAuthor(authorField.getText().trim());
            updatedBook.setIsbn(isbnField.getText().trim());
            updatedBook.setCategory(categoryField.getText().trim());
            updatedBook.setPrice(price);
            updatedBook.setTotalCopies(totalCopies);
            updatedBook.setAvailableCopies(availableCopies);
            updatedBook.setPublisher(publisherField.getText().trim());
            updatedBook.setPublishDate(publishDate);
            updatedBook.setAddDate(originalBook.getAddDate());  // 保持原入库时间
            
            // 调用服务层更新
            String result = bookService.updateBook(updatedBook);
            JOptionPane.showMessageDialog(this, result);
            
            if (result.contains("成功")) {
                success = true;
                dispose();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "保存失败：" + e.getMessage(), 
                "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isSuccess() {
        return success;
    }
}
