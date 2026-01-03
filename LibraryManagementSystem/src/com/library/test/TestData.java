package com.library.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import com.library.model.Book;
import com.library.service.BookService;
public class TestData {

	public static void main(String[] args) throws Exception {
        BookService service = new BookService();
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        // 添加测试数据
        Book book1 = new Book(
            "B001", 
            "Java编程思想", 
            "Bruce Eckel", 
            "9787111213826", 
            "计算机", 
            108.0, 
            10, 
            "机械工业出版社", 
            sdf.parse("2007-06-01")
        );
        
        Book book2 = new Book(
            "B002", 
            "Effective Java", 
            "Joshua Bloch", 
            "9787111561277", 
            "计算机", 
            79.0, 
            8, 
            "机械工业出版社", 
            sdf.parse("2018-01-01")
        );
        
        Book book3 = new Book(
            "B003", 
            "深入理解计算机系统", 
            "Randal E. Bryant", 
            "9787111544937", 
            "计算机", 
            139.0, 
            15, 
            "机械工业出版社", 
            sdf.parse("2016-11-01")
        );
        
        service.addBook(book1);
        service.addBook(book2);
        service.addBook(book3);
        
        System.out.println("测试数据添加完成！");
    }
}
