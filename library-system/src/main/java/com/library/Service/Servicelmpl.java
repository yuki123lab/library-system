package com.library.Service;
/**
 * 李恒 4.07 15：14
 * 服务层 实现接口方法
 */

import com.library.entity.BorrowRecord;
import com.library.entity.Publication;
import com.library.repository.PublicationRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class Servicelmpl  implements LibraryService{

    private final PublicationRepository repository;//图书馆资产
    private final List<BorrowRecord> borrowRecords;//图书状态
    //构造函数(参数初始化的地方之一)
    public Servicelmpl() {
        this.repository = new PublicationRepository();
        this.borrowRecords = new ArrayList<>();
    }
    //实现接口方法
    @Override
    public void addPublication(Publication pub) {
        repository.Save(pub);
    }

    @Override
    public boolean borrowPublication(String userId, String pubId) throws LibraryException {
        Optional<Publication> opt = repository.findbyid(pubId);

        Publication pub = opt.orElseThrow(() ->
                new LibraryException("出版物不存在：" + pubId)
        );

        // 检查是否已借出
        if (pub.isBorrowed()) {
            throw new LibraryException("该出版物已被借出，无法重复借阅");
        }

        // 修改状态（在库→借出）
        pub.setBorrowed(true);

        // 生成借阅记录（Java 17 Record）
        BorrowRecord record = new BorrowRecord(userId, pubId, LocalDate.now());
        borrowRecords.add(record);

        return true;
    }

    @Override
    public boolean returnPublication(String pubId) throws LibraryException {
        // 1. 查找书（空值处理）
        Publication pub = repository.findbyid(pubId)
                .orElseThrow(() -> new LibraryException("出版物不存在"));

        // 2. 检查是否未借出
        if (!pub.isBorrowed()) {
            throw new LibraryException("该出版物未被借出，无法归还");
        }

        // 3. 修改状态（借出→在库）
        pub.setBorrowed(false);

        return true;
    }

    @Override
    public List<Publication> listAll() {
        return repository.findall();
    }

    @Override
    public Optional<Publication> findById(String id) {
        return repository.findbyid(id);
    }

    @Override
    public List<BorrowRecord> getBorrowRecords(String userId) {
        List<BorrowRecord> result = new ArrayList<>();
        for (BorrowRecord record : borrowRecords) {
            // Record的getter是 userId() 不是 getUserId()！
            if (record.userId().equals(userId)) {
                result.add(record);
            }
        }
        return result;
    }
}
