package com.booking.movie.Repository;

import com.booking.movie.Repository.Entity.PaymentEnity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEnity, Integer> {
} 