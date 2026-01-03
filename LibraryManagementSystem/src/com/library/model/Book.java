/**
 * 
 */
package com.library.model;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 */
public class Book implements Serializable {
	 private static final long serialVersionUID = 1L;
	    
	    private String bookId;          // 图书编号
	    private String title;           // 书名
	    private String author;          // 作者
	    private String isbn;            // ISBN号
	    private String category;        // 类别
	    private double price;          // 价格
	    private int totalCopies;       // 总数量
	    private int availableCopies;   // 可借数量
	    private String publisher;      // 出版社
	    private Date publishDate;      // 出版日期
	    private Date addDate;          // 入库时间
	    
	    // 构造方法
	    public Book() {}
	    
	    public Book(String bookId, String title, String author, String isbn, 
	                String category, double price, int totalCopies, 
	                String publisher, Date publishDate) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = author;
	        this.isbn = isbn;
	        this.category = category;
	        this.price = price;
	        this.totalCopies = totalCopies;
	        this.availableCopies = totalCopies;
	        this.publisher = publisher;
	        this.publishDate = publishDate;
	        this.addDate = new Date();
	    }
	    
	    // getter和setter方法（使用Eclipse自动生成）
	    // 右键 → Source → Generate Getters and Setters
	    public String getBookId() { return bookId; }
	    public void setBookId(String bookId) { this.bookId = bookId; }
	    
	    public String getTitle() { return title; }
	    public void setTitle(String title) { this.title = title; }
	    
	    public String getAuthor() { return author; }
	    public void setAuthor(String author) { this.author = author; }
	    
	    public String getIsbn() { return isbn; }
	    public void setIsbn(String isbn) { this.isbn = isbn; }
	    
	    public String getCategory() { return category; }
	    public void setCategory(String category) { this.category = category; }
	    
	    public double getPrice() { return price; }
	    public void setPrice(double price) { this.price = price; }
	    
	    public int getTotalCopies() { return totalCopies; }
	    public void setTotalCopies(int totalCopies) { 
	        this.totalCopies = totalCopies; 
	    }
	    
	    public int getAvailableCopies() { return availableCopies; }
	    public void setAvailableCopies(int availableCopies) { 
	        this.availableCopies = availableCopies; 
	    }
	    
	    public String getPublisher() { return publisher; }
	    public void setPublisher(String publisher) { this.publisher = publisher; }
	    
	    public Date getPublishDate() { return publishDate; }
	    public void setPublishDate(Date publishDate) { this.publishDate = publishDate; }
	    
	    public Date getAddDate() { return addDate; }
	    public void setAddDate(Date addDate) { this.addDate = addDate; }
	    
	    @Override
	    public String toString() {
	        return "Book [bookId=" + bookId + ", title=" + title + ", author=" + author 
	                + ", category=" + category + ", availableCopies=" + availableCopies + "]";
	    }
}
