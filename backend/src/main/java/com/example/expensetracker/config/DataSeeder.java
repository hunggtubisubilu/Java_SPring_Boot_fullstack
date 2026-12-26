package com.example.expensetracker.config;

import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedExpenses(ExpenseRepository expenseRepository) {
        return args -> {
            if (expenseRepository.count() == 0) {
                expenseRepository.saveAll(List.of(
                        new Expense("Cà phê sáng", new BigDecimal("35000"), "Ăn uống", LocalDate.now(), "Quán quen gần nhà", "Tiền mặt"),
                        new Expense("Đổ xăng xe máy", new BigDecimal("80000"), "Di chuyển", LocalDate.now().minusDays(1), null, "Chuyển khoản"),
                        new Expense("Mua sách Spring Boot", new BigDecimal("250000"), "Học tập", LocalDate.now().minusDays(2), "Tài liệu ôn phỏng vấn", "Tiền mặt")
                ));
            }
        };
    }
}
