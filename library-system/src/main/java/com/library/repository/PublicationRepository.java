package com.library.repository;

/**
 * 李恒 4.07 14：54
 * 控制台程序 数据先存内存中（MAP），后期换mysql。
 */

import com.library.entity.Publication;
import java.util.*;

public class PublicationRepository {
    //多态容器（泛型）
    private final Map<String,Publication> Storage = new HashMap<>();

    //保存、更新
    public void Save(Publication pub){
        Storage.put(pub.getId(), pub);
    }

    //根据ID查询，单查询可能会出现空结果
    public Optional<Publication> findbyid(String id){
        return Optional.ofNullable(Storage.get(id));
    }

    //查全部
    public List<Publication> findall(){
        return new ArrayList<>(Storage.values());
    }

    //删除
    public void delete(String id){
        Storage.remove(id);
    }
}
