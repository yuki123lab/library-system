package com.library.entity;

/**
 * 李恒  4.1 16.05
 * book继承pulication
 * alt+insert & lombok
 * book变量依旧最小权限原则
 */

import java.time.LocalDate;

public class Book extends Publication {

    private String author;
    private String isbn;

    public Book(String id, String title, LocalDate publishDate
    ,String isbn,String author) {
        super(id, title, publishDate);//调用父类publication的构造方法，super关键字方第一行
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    //重写父类的ab方法
    public  void displayInfo(){
        System.out.println("【图书】" + getTitle() +
                " | 作者：" + author +
                " | ISBN：" + isbn +
                " | 状态：" + (isBorrowed() ? "已借出" : "在库"));
    };

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

}
