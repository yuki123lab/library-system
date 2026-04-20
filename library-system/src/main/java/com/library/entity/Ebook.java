package com.library.entity;
/**
 * 李恒 4.01 16.04
 * 继承publication类
 * 实现Ebook类
 */

import java.time.LocalDate;

public class Ebook extends Publication {

    private String downloadUrL;
    private Double fileSizeMB;

    public Ebook(String id, String title, LocalDate publishDate
    ,String downloadUrL,Double fileSizeMB) {
        super(id, title, publishDate);
        this.downloadUrL = downloadUrL;
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public void displayInfo() {
        System.out.println("【电子书】" + getTitle() +
                " | 大小：" + fileSizeMB + "MB" +
                " | 下载地址：" + downloadUrL +
                " | 状态：" + (isBorrowed() ? "已下载" : "未下载"));
    }

    public String getDownloadUrL() {
        return downloadUrL;
    }

    public Double getFileSizeMB() {
        return fileSizeMB;
    }

}
