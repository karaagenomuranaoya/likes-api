package com.portfolio.likes_api;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "likes")
@Data // Lombok: 自動でGetter/Setterを作ってくれる魔法
@NoArgsConstructor
@AllArgsConstructor
public class Like {
    @Id
    private String id; // "portfolio-site" みたいなID
    private int count; // いいねの数
}