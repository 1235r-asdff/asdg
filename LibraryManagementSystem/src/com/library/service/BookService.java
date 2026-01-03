package com.library.service;

import java.util.List;
import com.library.dao.BookDAO;
import com.library.dao.BookFileDAO;
import com.library.model.Book;
public class BookService {

private BookDAO bookDAO;
    
    public BookService() {
        this.bookDAO = new BookFileDAO();
    }
    
    // 添加图书（带验证）
    public String addBook(Book book) {
        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            return "图书ID不能为空";
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            return "书名不能为空";
        }
        if (book.getTotalCopies() <= 0) {
            return "图书数量必须大于0";
        }
        
        if (bookDAO.addBook(book)) {
            return "添加成功";
        } else {
            return "添加失败，可能ID已存在";
        }
    }
    
    // 删除图书
    public String deleteBook(String bookId) {
        if (bookDAO.deleteBook(bookId)) {
            return "删除成功";
        } else {
            return "删除失败，图书不存在";
        }
    }
    
    // 更新图书
    public String updateBook(Book book) {
        if (bookDAO.updateBook(book)) {
            return "更新成功";
        } else {
            return "更新失败，图书不存在";
        }
    }
    
    // 查找图书
    public List<Book> searchBooks(String keyword) {
        return bookDAO.findBooksByCondition(keyword);
    }
    
    // 获取分页数据
    public List<Book> getBooksByPage(int page, int pageSize) {
        return bookDAO.getBooksByPage(page, pageSize);
    }
    
    // 获取总页数
    public int getTotalPages(int pageSize) {
        int total = bookDAO.getTotalBooks();
        return (int) Math.ceil((double) total / pageSize);
    }
    
    // 排序
    public List<Book> sortBooks(String field, boolean ascending) {
        return bookDAO.sortBooks(field, ascending);
    }
    
    // 获取所有图书
    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }
    
    // 根据ID获取图书
    public Book getBookById(String bookId) {
        return bookDAO.findBookById(bookId);
    }
}
