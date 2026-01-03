package com.library.dao;
import java.io.*;
import java.util.*;
import com.library.model.Book;

public class BookFileDAO implements BookDAO {
	private static final String FILE_PATH = "data/books.dat";
    private List<Book> bookList;
    public BookFileDAO() {
        bookList = loadFromFile();
    }
    @Override
    public boolean addBook(Book book) {
        // 检查ID是否重复
        for (Book b : bookList) {
            if (b.getBookId().equals(book.getBookId())) {
                return false;
            }
        }
        bookList.add(book);
        saveToFile();
        return true;
    }
    
    @Override
    public boolean deleteBook(String bookId) {
        Iterator<Book> iterator = bookList.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getBookId().equals(bookId)) {
                iterator.remove();
                saveToFile();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean updateBook(Book updatedBook) {
        for (int i = 0; i < bookList.size(); i++) {
            Book book = bookList.get(i);
            if (book.getBookId().equals(updatedBook.getBookId())) {
                bookList.set(i, updatedBook);
                saveToFile();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Book findBookById(String bookId) {
        for (Book book : bookList) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }
    
    @Override
    public List<Book> findBooksByCondition(String condition) {
        List<Book> result = new ArrayList<>();
        condition = condition.toLowerCase();
        
        for (Book book : bookList) {
            if (book.getBookId().toLowerCase().contains(condition) ||
                book.getTitle().toLowerCase().contains(condition) ||
                book.getAuthor().toLowerCase().contains(condition) ||
                book.getCategory().toLowerCase().contains(condition) ||
                book.getIsbn().toLowerCase().contains(condition)) {
                result.add(book);
            }
        }
        return result;
    }
    
    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookList);
    }
    
    @Override
    public List<Book> getBooksByPage(int page, int pageSize) {
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, bookList.size());
        
        if (start >= bookList.size()) {
            return new ArrayList<>();
        }
        
        return new ArrayList<>(bookList.subList(start, end));
    }
    
    @Override
    public int getTotalBooks() {
        return bookList.size();
    }
    
    @Override
    public List<Book> sortBooks(String field, boolean ascending) {
        List<Book> sortedList = new ArrayList<>(bookList);
        
        Comparator<Book> comparator = null;
        
        switch (field.toLowerCase()) {
            case "title":
                comparator = Comparator.comparing(Book::getTitle);
                break;
            case "author":
                comparator = Comparator.comparing(Book::getAuthor);
                break;
            case "category":
                comparator = Comparator.comparing(Book::getCategory);
                break;
            case "price":
                comparator = Comparator.comparing(Book::getPrice);
                break;
            case "adddate":
                comparator = Comparator.comparing(Book::getAddDate);
                break;
            default:
                comparator = Comparator.comparing(Book::getBookId);
        }
        
        if (!ascending) {
            comparator = comparator.reversed();
        }
        
        sortedList.sort(comparator);
        return sortedList;
    }
    
    // 从文件加载数据
    @SuppressWarnings("unchecked")
    private List<Book> loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Book>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // 保存数据到文件
    private void saveToFile() {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdir();
        }
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(bookList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
