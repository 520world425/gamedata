// entity/GameData.java
package com.example.data.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "gamer")
public class GameData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "mark")
    private Long mark;

    // 默认构造函数
    public GameData() {}

    // 带参数构造函数
    public GameData(String name, Long mark) {
        this.name = name;
        this.mark = mark;
    }

    // Getter 和 Setter 方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getMark() {
        return mark;
    }

    public void setMark(Long mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "GameData{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", mark=" + mark +
                '}';
    }
}