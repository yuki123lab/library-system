package com.library.Service;
/**
 * 李恒 4.07 14.38
 * 定义接口
 * 抛出自定义异常
 */

import com.library.entity.Publication;
import com.library.entity.BorrowRecord;
import java.util.List;
import java.util.Optional;

public interface LibraryService {

    // 借书：成功返回true，失败抛异常(自定义异常类)
    boolean borrowPublication(String userId, String pubId) throws LibraryException;

    // 还书：成功返回true，失败抛异常
    boolean returnPublication(String pubId) throws LibraryException;

    // 查询所有出版物
    List<Publication> listAll();

    // 按ID查询：Optional防止空指针（Java 8新特性）
    Optional<Publication> findById(String id);

    // 添加新书/期刊/电子书到图书馆
    void addPublication(Publication pub);

    // 查询某用户的借阅记录
    List<BorrowRecord> getBorrowRecords(String userId);

}
