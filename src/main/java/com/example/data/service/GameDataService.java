// service/GameDataService.java
package com.example.data.service;

import com.example.data.entity.GameData;
import com.example.data.repository.GameDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GameDataService {

    @Autowired
    private GameDataRepository gameDataRepository;

    // 获取所有记录
    public List<GameData> getAllGameData() {
        return gameDataRepository.findAll();
    }

    // 根据ID获取记录
    public Optional<GameData> getGameDataById(Long id) {
        return gameDataRepository.findById(id);
    }

    // 创建新记录
    public GameData createGameData(GameData gameData) {
        return gameDataRepository.save(gameData);
    }

    // 更新记录
    public GameData updateGameData(Long id, GameData gameDataDetails) {
        Optional<GameData> optionalGameData = gameDataRepository.findById(id);
        if (optionalGameData.isPresent()) {
            GameData gameData = optionalGameData.get();
            gameData.setName(gameDataDetails.getName());
            gameData.setMark(gameDataDetails.getMark());
            return gameDataRepository.save(gameData);
        }
        return null;
    }

    // 删除记录
    public boolean deleteGameData(Long id) {
        if (gameDataRepository.existsById(id)) {
            gameDataRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // 根据名称查找
    public List<GameData> getGameDataByName(String name) {
        return gameDataRepository.findByName(name);
    }

    // 根据名称模糊查找
    public List<GameData> searchGameDataByName(String name) {
        return gameDataRepository.findByNameContaining(name);
    }

    // 获取排行榜（按分数降序）
    public List<GameData> getLeaderboard() {
        return gameDataRepository.findAllByOrderByMarkDesc();
    }

    // 获取前N名
    public List<GameData> getTopNPlayers(int limit) {
        return gameDataRepository.findTopNByOrderByMarkDesc(limit);
    }

    // 检查记录是否存在
    public boolean existsById(Long id) {
        return gameDataRepository.existsById(id);
    }
}