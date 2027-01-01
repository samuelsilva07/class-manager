package com.samuelsilva.classmanager.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import org.springframework.data.annotation.Id;

import java.time.DayOfWeek;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
public class Class {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    private String name;
    private String room;
    private Set<DayOfWeek> days;
    private String classStartTime;
    private String classFinishTime;
    private int examAmount;
    private final int average;
    private ActivityStatus status;

    public Class(String name, String room, Set<DayOfWeek> days, String classStartTime, String classFinishTime, int examAmount, int average) {
        this.name = name;
        this.room = room;
        this.days = days;
        this.classStartTime = classStartTime;
        this.classFinishTime = classFinishTime;
        this.examAmount = examAmount;
        this.average = average;
    }

    public void update(String name, String room, Set<DayOfWeek> days, String classStartTime, String classFinishTime, int examAmount) {
        this.name = name;
        this.room = room;
        this.days = days;
        this.classStartTime = classStartTime;
        this.classFinishTime = classFinishTime;
        this.examAmount = examAmount;
    }
}
