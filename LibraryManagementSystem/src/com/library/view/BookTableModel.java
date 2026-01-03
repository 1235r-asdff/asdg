/**
 * 
 */
package com.library.view;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import com.library.model.Book;

/**
 * 
 */
public class BookTableModel extends AbstractTableModel {

	private List<Book> books;
    private String[] columnNames = {
        "图书ID", "书名", "作者", "ISBN", "类别", 
        "价格", "总数", "可借数", "出版社", "入库时间"
    };
    
    public BookTableModel() {
        books = new ArrayList<>();
    }
    
    public void setBooks(List<Book> books) {
        this.books = books;
        fireTableDataChanged();
    }
    
    public Book getBookAt(int row) {
        return books.get(row);
    }
    
    @Override
    public int getRowCount() {
        return books.size();
    }
    
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
    
    @Override
    public Object getValueAt(int row, int column) {
        Book book = books.get(row);
        switch (column) {
            case 0: return book.getBookId();
            case 1: return book.getTitle();
            case 2: return book.getAuthor();
            case 3: return book.getIsbn();
            case 4: return book.getCategory();
            case 5: return book.getPrice();
            case 6: return book.getTotalCopies();
            case 7: return book.getAvailableCopies();
            case 8: return book.getPublisher();
            case 9: return book.getAddDate();
            default: return null;
        }
    }
    
    @Override
    public Class<?> getColumnClass(int column) {
        switch (column) {
            case 5: return Double.class;
            case 6: case 7: return Integer.class;
            case 9: return java.util.Date.class;
            default: return String.class;
        }
    }
}
