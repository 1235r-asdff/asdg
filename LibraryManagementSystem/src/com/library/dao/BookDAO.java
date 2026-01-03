package com.library.dao;

import java.util.List;
import com.library.model.Book;

public interface BookDAO {
	// 增加图书
    boolean addBook(Book book);
    
    // 删除图书
    boolean deleteBook(String bookId);
    
    // 修改图书信息
    boolean updateBook(Book book);
    
    // 根据ID查找图书
    Book findBookById(String bookId);
    
    // 多条件查找
    List<Book> findBooksByCondition(String condition);
    
    // 获取所有图书
    List<Book> getAllBooks();
    
    // 分页浏览
    List<Book> getBooksByPage(int page, int pageSize);
    
    // 获取图书总数
    int getTotalBooks();
    
    // 排序
    List<Book> sortBooks(String field, boolean ascending);
}
