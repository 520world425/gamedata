package com.example.data.controller;

import com.example.data.entity.GameData;
import com.example.data.service.GameDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/game")
@CrossOrigin(origins = "*") // 允许跨域请求
public class GameDataController {

    @Autowired
    private GameDataService gameDataService;

    // 核心修改：注册接口新增用户名存在校验
    @PostMapping
    public ResponseEntity<?> createGameData(@RequestBody GameData gameData) {
        try {
            // 1. 校验用户名是否已存在
            List<GameData> existingUsers = gameDataService.getGameDataByName(gameData.getName());
            if (!existingUsers.isEmpty()) {
                // 返回409状态码（冲突）+ 错误信息
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("message", "用户名已存在");
                return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
            }

            // 2. 确保分数不为null，默认设为0
            if (gameData.getMark() == null) {
                gameData.setMark(0L);
            }

            // 3. 正常创建用户
            GameData createdGameData = gameDataService.createGameData(gameData);
            return new ResponseEntity<>(createdGameData, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 以下为原有接口，保持不变
    @GetMapping("/check-username/{name}")
    public ResponseEntity<Map<String, Object>> checkUsernameAvailable(@PathVariable String name) {
        try {
            List<GameData> existingUsers = gameDataService.getGameDataByName(name);
            Map<String, Object> response = new HashMap<>();
            boolean available = existingUsers.isEmpty();
            response.put("available", available);
            response.put("message", available ? "用户名可用" : "用户名已存在");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("available", false);
            errorResponse.put("message", "检查用户名时发生错误");
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<GameData>> getAllGameData() {
        try {
            List<GameData> gameDataList = gameDataService.getAllGameData();
            return new ResponseEntity<>(gameDataList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameData> getGameDataById(@PathVariable Long id) {
        try {
            Optional<GameData> gameData = gameDataService.getGameDataById(id);
            if (gameData.isPresent()) {
                return new ResponseEntity<>(gameData.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameData> updateGameData(@PathVariable Long id, @RequestBody GameData gameDataDetails) {
        try {
            GameData updatedGameData = gameDataService.updateGameData(id, gameDataDetails);
            if (updatedGameData != null) {
                return new ResponseEntity<>(updatedGameData, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteGameData(@PathVariable Long id) {
        try {
            boolean deleted = gameDataService.deleteGameData(id);
            if (deleted) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<GameData>> getGameDataByName(@PathVariable String name) {
        try {
            List<GameData> gameDataList = gameDataService.getGameDataByName(name);
            return new ResponseEntity<>(gameDataList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<GameData>> searchGameDataByName(@RequestParam String name) {
        try {
            List<GameData> gameDataList = gameDataService.searchGameDataByName(name);
            return new ResponseEntity<>(gameDataList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<List<GameData>> getLeaderboard() {
        try {
            List<GameData> leaderboard = gameDataService.getLeaderboard();
            return new ResponseEntity<>(leaderboard, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/top/{limit}")
    public ResponseEntity<List<GameData>> getTopNPlayers(@PathVariable int limit) {
        try {
            List<GameData> topPlayers = gameDataService.getTopNPlayers(limit);
            return new ResponseEntity<>(topPlayers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return new ResponseEntity<>("Game Data API is running!", HttpStatus.OK);
    }
}