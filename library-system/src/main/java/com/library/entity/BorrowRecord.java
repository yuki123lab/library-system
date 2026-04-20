package com.library.entity;

/**
 * 李恒 4.01 16：37
 * record记录定义借阅规则
 */

import java.time.LocalDate;

// 变量都是隐式不可变的
public record BorrowRecord(String userId, String pubId, LocalDate borrowDate) {

    // 计算是否逾期
    public boolean isOverdue(LocalDate dueDate) {
        // 借书超过30天算逾期
        return borrowDate.plusDays(30).isBefore(dueDate);
    }

}