import com.library.Service.Servicelmpl;
import com.library.entity.*;
import com.library.Service.LibraryException;
import com.library.util.PublicationUtil;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 图书管理系统 2.0 启动...\n");

        // 1. 初始化服务（就像图书馆开业，雇佣管理员）
        Servicelmpl library = new Servicelmpl();

        // 2. 采购图书（多态：都是Publication，但实际是不同子类）
        System.out.println("📚 正在入库新书...");
        library.addPublication(new Book(
                "B001",
                "Java核心技术",
                LocalDate.of(2020, 1, 15),
                "Cay Horstmann",
                "978-7-111-54735-9"
        ));

        library.addPublication(new Magine(
                "M001",
                "程序员杂志",
                LocalDate.of(2023, 6, 1),
                6,
                "图灵教育"
        ));

        library.addPublication(new com.library.entity.Ebook(
                "E001",
                "Spring实战",
                LocalDate.of(2022, 3, 15),
                "https://example.com/spring.pdf",
                15.5
        ));

        library.addPublication(new Book(
                "B002",
                "深入理解JVM",
                LocalDate.of(2019, 9, 1),
                "周志明",
                "978-7-111-34966-2"
        ));

        // 3. 显示所有（测试多态：同一方法，不同输出）
        System.out.println("\n=== 所有馆藏（多态展示）===");
        List<Publication> all = library.listAll();
        all.forEach(Publication::displayInfo);  // 方法引用Lambda：每个都displayInfo()

        // 4. 测试Lambda排序（按标题）
        System.out.println("\n=== 按标题排序（A-Z）===");
        List<Publication> sorted = PublicationUtil.sortByTitle(all);
        sorted.forEach(p -> System.out.println("📌 " + p.getTitle()));

        // 5. 测试借书
        System.out.println("\n=== 借书操作 ===");
        try {
            library.borrowPublication("USER001", "B001");  // 借Java核心技术
            library.borrowPublication("USER001", "E001");  // 借Spring实战
            System.out.println("✅ 借书成功！");
        } catch (LibraryException e) {
            System.err.println("❌ 借书失败：" + e.getMessage());
        }

        // 6. 测试过滤（只显示可借的）
        System.out.println("\n=== 当前可借藏书 ===");
        PublicationUtil.filterAvailable(all)
                .forEach(Publication::displayInfo);

        // 7. 测试重复借书（应该报错）
        System.out.println("\n=== 测试重复借书（应该失败）===");
        try {
            library.borrowPublication("USER002", "B001");  // B001已被USER001借走
        } catch (LibraryException e) {
            System.out.println("⚠️ 预期内的错误：" + e.getMessage());
        }

        // 8. 测试多态数组（题目要求）
        System.out.println("\n=== 多态数组测试 ===");
        Publication[] items = new Publication[3];
        items[0] = new Book("B003", "算法导论", LocalDate.now(), "Thomas Cormen", "123");
        items[1] = new Magine("M002", "InfoQ", LocalDate.now(), 12, "极客邦");
        items[2] = null;  // 空位测试

        PublicationUtil.displayAll(items);

        // 9. 测试Record（Java 17）
        System.out.println("\n=== 借阅记录（Java 17 Record）===");
        BorrowRecord record = new BorrowRecord("USER001", "B001", LocalDate.now());
        System.out.println("记录详情：" + record);  // 自动toString()
        System.out.println("用户ID：" + record.userId());  // 注意没有get！
        System.out.println("是否逾期（假设今天还）：" + record.isOverdue(LocalDate.now()));
        System.out.println("是否逾期（假设30天后还）：" + record.isOverdue(LocalDate.now().plusDays(31)));

        // 10. 统计
        System.out.println("\n=== 馆藏统计 ===");
        PublicationUtil.printStatistics(all);

        // 11. 测试还书
        System.out.println("\n=== 还书操作 ===");
        try {
            library.returnPublication("B001");
            System.out.println("✅ 还书成功！");

            // 还书后再查可借列表，应该有了
            System.out.println("\n还书后可借藏书：");
            PublicationUtil.filterAvailable(all)
                    .forEach(p -> System.out.println("   ✅ " + p.getTitle()));
        } catch (LibraryException e) {
            System.err.println("❌ 还书失败：" + e.getMessage());
        }

        System.out.println("\n🎉 系统运行完毕！");
    }
}