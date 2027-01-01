package com.samuelsilva.classmanager.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    private UUID studentId;
    private UUID classId;
    private ActivityStatus status;

    public Enrollment(UUID studentId, UUID classId, ActivityStatus status) {
        this.studentId = studentId;
        this.classId = classId;
        this.status = status;
    }

    public void setStatus(ActivityStatus status) {
        this.status = status;
    }
}
