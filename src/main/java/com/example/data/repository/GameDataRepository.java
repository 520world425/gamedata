// repository/GameDataRepository.java
package com.example.data.repository;

import com.example.data.entity.GameData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameDataRepository extends JpaRepository<GameData, Long> {

    // 根据名称查找
    List<GameData> findByName(String name);

    // 根据名称模糊查找
    List<GameData> findByNameContaining(String name);

    // 根据分数范围查找
    List<GameData> findByMarkBetween(Long minMark, Long maxMark);

    // 查找分数大于指定值的记录
    List<GameData> findByMarkGreaterThan(Long mark);

    // 按分数降序排列
    List<GameData> findAllByOrderByMarkDesc();

    // 自定义查询：查找前N名最高分
    @Query("SELECT g FROM GameData g ORDER BY g.mark DESC LIMIT :limit")
    List<GameData> findTopNByOrderByMarkDesc(int limit);
}