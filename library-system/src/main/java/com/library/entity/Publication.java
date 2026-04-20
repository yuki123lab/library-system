package com.library.entity;
/**
 * 李恒 4.1 15：50
 * publlication作为项目基类
 *抽象方法 dispalyInfo
 * 私有变量，分装，不提供前三给的setter，保证无法修改
 */

import java.time.LocalDate;

public abstract class Publication {

    // private = 封装，外面不能直接改，必须通过getter/setter
    private String id;           // 编号
    private String title;        // 标题
    private LocalDate publishDate;  // 出版日期（Java 8新日期类，比Date好用）
    private boolean isBorrowed;  // 是否被借出

    // 构造方法：创建对象时调用，给属性赋值，ab类的显示构造器主要给子类使用
    public Publication(String id, String title, LocalDate publishDate) {
        this.id = id;
        this.title = title;
        this.publishDate = publishDate;
        this.isBorrowed = false;  // 默认没借出
    }

    // 抽象方法：子类必须实现，体现多态（每个子类显示信息的方式不同）
    public abstract void displayInfo();

    // ===== getter/setter（封装的规矩）=====
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    // 只有setBorrowed，其他属性创建后不让改（只读）
    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    @Override
    public String toString() {
        return "Publication{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                '}';
    }

}
