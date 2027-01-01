package com.samuelsilva.classmanager.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    private UUID enrollmentId;
    private UUID examId;
    private BigDecimal value;

    public Grade(UUID enrollmentId, UUID examId, BigDecimal value) {
        this.enrollmentId = enrollmentId;
        this.examId = examId;
        this.value = value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }
}
