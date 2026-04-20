package com.library.entity;
/**
 * 李恒 4.01 16.19
 * magine类是publication类的子类
 */

import java.time.LocalDate;

public class Magine extends Publication {
    //期刊特有属性
    private int issueNumber;
    private String publisher;

    public Magine(String id, String title, LocalDate publishDate
    ,int issueNumber,String publisher) {
        super(id, title, publishDate);//继承父类构造方法
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    @Override
    public void displayInfo() {
        //java多态性
        System.out.println("【期刊】" + getTitle() +
                " | 第" + issueNumber + "期" +
                " | 出版商：" + publisher +
                " | 状态：" + (isBorrowed() ? "已借出" : "在库"));
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

}
