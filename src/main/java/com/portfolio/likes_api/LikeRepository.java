package com.portfolio.likes_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends JpaRepository<Like, String> {
    // 空っぽでOK！これだけで findById とか save とかが使えるようになります
}