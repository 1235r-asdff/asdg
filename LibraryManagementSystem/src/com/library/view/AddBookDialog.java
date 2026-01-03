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
public class AddBookDialog extends JDialog {

	 private BookService bookService;
	    private boolean success = false;
	    
	    private JTextField idField, titleField, authorField, isbnField;
	    private JTextField categoryField, priceField, copiesField, publisherField;
	    private JTextField publishDateField;
	    
	    public AddBookDialog(JFrame parent, BookService bookService) {
	        super(parent, "添加新图书", true);
	        this.bookService = bookService;
	        initComponents();
	        pack();
	        setLocationRelativeTo(parent);
	    }
	    
	    private void initComponents() {
	        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        
	        // 表单面板
	        JPanel formPanel = new JPanel(new GridLayout(9, 2, 10, 10));
	        
	        formPanel.add(new JLabel("图书ID*："));
	        idField = new JTextField();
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
	        
	        formPanel.add(new JLabel("数量*："));
	        copiesField = new JTextField();
	        formPanel.add(copiesField);
	        
	        formPanel.add(new JLabel("出版社："));
	        publisherField = new JTextField();
	        formPanel.add(publisherField);
	        
	        formPanel.add(new JLabel("出版日期(yyyy-MM-dd)："));
	        publishDateField = new JTextField();
	        formPanel.add(publishDateField);
	        
	        mainPanel.add(formPanel, BorderLayout.CENTER);
	        
	        // 按钮面板
	        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
	        JButton okButton = new JButton("确定");
	        okButton.addActionListener(e -> addBook());
	        buttonPanel.add(okButton);
	        
	        JButton cancelButton = new JButton("取消");
	        cancelButton.addActionListener(e -> dispose());
	        buttonPanel.add(cancelButton);
	        
	        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
	        
	        add(mainPanel);
	    }
	    
	    private void addBook() {
	        try {
	            // 验证必填字段
	            if (idField.getText().trim().isEmpty()) {
	                JOptionPane.showMessageDialog(this, "图书ID不能为空", 
	                    "错误", JOptionPane.ERROR_MESSAGE);
	                return;
	            }
	            
	            if (titleField.getText().trim().isEmpty()) {
	                JOptionPane.showMessageDialog(this, "书名不能为空", 
	                    "错误", JOptionPane.ERROR_MESSAGE);
	                return;
	            }
	            
	            int copies;
	            try {
	                copies = Integer.parseInt(copiesField.getText().trim());
	                if (copies <= 0) {
	                    throw new NumberFormatException();
	                }
	            } catch (NumberFormatException e) {
	                JOptionPane.showMessageDialog(this, "数量必须是正整数", 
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
	            
	            Book book = new Book(
	                idField.getText().trim(),
	                titleField.getText().trim(),
	                authorField.getText().trim(),
	                isbnField.getText().trim(),
	                categoryField.getText().trim(),
	                price,
	                copies,
	                publisherField.getText().trim(),
	                publishDate
	            );
	            
	            String result = bookService.addBook(book);
	            JOptionPane.showMessageDialog(this, result);
	            
	            if (result.contains("成功")) {
	                success = true;
	                dispose();
	            }
	            
	        } catch (Exception e) {
	            JOptionPane.showMessageDialog(this, "添加失败：" + e.getMessage(), 
	                "错误", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	    
	    public boolean isSuccess() {
	        return success;
	    }
}
