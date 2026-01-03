/**
 * 
 */
/**
 * 
 */
module LibraryManagementSystem {
	requires java.desktop;  // 包含javax.swing和java.awt
    requires java.sql;      // 如果将来要用数据库
    exports com.library.view;
    exports com.library.model;
    exports com.library.dao;
    exports com.library.service;
    exports com.library.main;
    
}