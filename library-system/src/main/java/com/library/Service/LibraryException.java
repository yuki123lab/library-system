package com.library.Service;

/**
 * 李恒 4.07 14：42
 * 自定义异常类继承Exception，super调用父构造器方法
 */

public class LibraryException extends Exception {

    public LibraryException(String message) {
        super(message);  // 调用爸爸Exception的构造方法
    }

}
