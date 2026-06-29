package com.re.greenphone.repository;

import com.re.greenphone.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByPhoneIdAndStatus(Long phoneId, String status);

    List<Review> findByUserId(Long userId);

    boolean existsByOrderDetailId(Long orderDetailId);
}
