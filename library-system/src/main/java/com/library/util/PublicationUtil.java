package com.library.util;

import com.library.entity.Book;
import com.library.entity.Magine;
import com.library.entity.Publication;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// 工具类：用Lambda + Stream API 处理集合
public class PublicationUtil {

    /**
     * Lambda排序：按标题排序（A-Z）
     * 方法引用写法：Publication::getTitle
     */
    public static List<Publication> sortByTitle(List<Publication> list) {
        return list.stream()
                .sorted(Comparator.comparing(Publication::getTitle))
                .collect(Collectors.toList());
    }

    /**
     * Lambda过滤：只显示"可借"的（未借出）
     */
    public static List<Publication> filterAvailable(List<Publication> list) {
        return list.stream()
                .filter(p -> !p.isBorrowed())  // Lambda表达式：p就是每个Publication
                .collect(Collectors.toList());
    }

    /**
     * Lambda统计：按类型统计数量（演示多态+instanceof）
     */
    public static void printStatistics(List<Publication> list) {
        long bookCount = list.stream()
                .filter(p -> p instanceof Book)  // 判断是否是Book类型
                .count();

        long magazineCount = list.stream()
                .filter(p -> p instanceof Magine)
                .count();

        long ebookCount = list.stream()
                .filter(p -> p instanceof com.library.entity.Ebook)
                .count();

        System.out.println("📊 馆藏统计：");
        System.out.println("   图书：" + bookCount + " 本");
        System.out.println("   期刊：" + magazineCount + " 本");
        System.out.println("   电子书：" + ebookCount + " 本");
        System.out.println("   总计：" + list.size() + " 本");
    }

    /**
     * 使用instanceof模式匹配（Java 16+）处理多态数组
     * 如果pub是Book，直接赋值给变量b，不用强转！
     */
    public static void displayAll(Publication[] items) {
        System.out.println("\n=== 多态数组遍历（instanceof模式匹配）===");

        for (Publication pub : items) {
            if (pub == null) continue;  // 跳过空位

            // Java 16+ 模式匹配：判断是Book的同时，赋值给变量b
            if (pub instanceof Book b) {
                System.out.println("📖 发现图书：《" + b.getTitle() + "》作者：" + b.getAuthor());
            }
            else if (pub instanceof Magine m) {
                System.out.println("📰 发现期刊：《" + m.getTitle() + "》第" + m.getIssueNumber() + "期");
            }
            else if (pub instanceof com.library.entity.Ebook e) {
                System.out.println("💻 发现电子书：《" + e.getTitle() + "》" + e.getFileSizeMB() + "MB");
            }

            // 调用多态方法：同一句话，不同表现
            pub.displayInfo();
            System.out.println("---");
        }
    }

    /**
     * 方法引用：按出版日期排序（新的在前）
     */
    public static List<Publication> sortByDateDesc(List<Publication> list) {
        return list.stream()
                .sorted(Comparator.comparing(Publication::getPublishDate).reversed())
                .collect(Collectors.toList());
    }
}