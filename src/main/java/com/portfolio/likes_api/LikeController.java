package com.portfolio.likes_api;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
// ▼これ重要！Next.js (localhost:3000) からのアクセスを許可する設定
@CrossOrigin(origins = "*") 
public class LikeController {

    private final LikeRepository repository;

    // 現在のいいね数を取得 (GET /api/likes)
    @GetMapping
    public Like getLikes() {
        return repository.findById("portfolio")
                .orElse(new Like("portfolio", 0));
    }

    // いいねを+1する (POST /api/likes)
    @PostMapping
    public Like addLike() {
        Like like = repository.findById("portfolio")
                .orElse(new Like("portfolio", 0));
        like.setCount(like.getCount() + 1);
        return repository.save(like);
    }
}