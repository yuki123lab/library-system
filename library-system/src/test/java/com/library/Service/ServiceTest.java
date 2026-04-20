package com.library.Service;

import com.library.entity.Book;
import com.library.entity.Magine;
import com.library.entity.Publication;
import com.library.entity.BorrowRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceImplTest {

    private LibraryService library;

    // @BeforeEach = 每个测试方法运行前，都会执行这个
    // 保证每个测试都是"全新"的图书馆，不会互相污染
    @BeforeEach
    void setUp() {
        library = new Servicelmpl();

        // 准备测试数据：放两本书
        library.addPublication(new Book(
                "B001", "测试图书", LocalDate.now(), "测试作者", "ISBN-001"
        ));
        library.addPublication(new Magine(
                "M001", "测试期刊", LocalDate.now(), 1, "测试出版社"
        ));
    }

    @Test
    @DisplayName("正常借书应该成功")  // 给测试起个可读的名字
    void testBorrowSuccess() throws LibraryException {
        // when: 执行借书操作
        boolean result = library.borrowPublication("USER001", "B001");

        // then: 验证结果
        assertTrue(result);  // 断言：结果必须是true

        // 验证书的状态确实变了
        Optional<Publication> pub = library.findById("B001");
        assertTrue(pub.isPresent());  // 书必须存在
        assertTrue(pub.get().isBorrowed());  // 书必须是"已借出"状态
    }

    @Test
    @DisplayName("重复借同一本书应该抛异常")
    void testBorrowTwiceShouldFail() {
        // given: 先借走
        assertThrows(LibraryException.class, () -> {
            library.borrowPublication("USER001", "B001");  // 第一次
            library.borrowPublication("USER002", "B001");  // 第二次，应该报错
        });
    }

    @Test
    @DisplayName("借不存在的书应该抛异常")
    void testBorrowNotExist() {
        LibraryException exception = assertThrows(LibraryException.class, () -> {
            library.borrowPublication("USER001", "B999");  // B999不存在
        });

        // 还可以验证异常消息内容
        assertTrue(exception.getMessage().contains("不存在"));
    }

    @Test
    @DisplayName("正常还书应该成功")
    void testReturnSuccess() throws LibraryException {
        // given: 先借出去
        library.borrowPublication("USER001", "B001");

        // when: 还书
        boolean result = library.returnPublication("B001");

        // then: 验证
        assertTrue(result);
        assertFalse(library.findById("B001").get().isBorrowed());  // 必须变成"未借出"
    }

    @Test
    @DisplayName("还没借就还应该抛异常")
    void testReturnNotBorrowed() {
        assertThrows(LibraryException.class, () -> {
            library.returnPublication("B001");  // B001还没被借呢
        });
    }

    @Test
    @DisplayName("查询用户的借阅记录")
    void testGetBorrowRecords() throws LibraryException {
        // when: 借两本书
        library.borrowPublication("USER001", "B001");
        library.borrowPublication("USER001", "M001");

        // then: 查记录
        List<BorrowRecord> records = library.getBorrowRecords("USER001");

        assertEquals(2, records.size());  // 断言：必须有2条记录

        // 验证第一条记录的内容（Record的getter是方法名()）
        BorrowRecord first = records.get(0);
        assertEquals("USER001", first.userId());
        assertEquals("B001", first.pubId());
    }

    @Test
    @DisplayName("查询所有馆藏")
    void testListAll() {
        List<Publication> all = library.listAll();
        assertEquals(2, all.size());  // setUp里放了两本
    }
}