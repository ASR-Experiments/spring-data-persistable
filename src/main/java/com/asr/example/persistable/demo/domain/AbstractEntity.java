package com.asr.example.persistable.demo.domain;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@SuperBuilder
@MappedSuperclass
@AllArgsConstructor
public abstract class AbstractEntity {
    @Id
    UUID id;
    @CreatedDate
    LocalDateTime createdAt;
    @CreatedBy
    LocalDateTime createdBy;
    @LastModifiedDate
    LocalDateTime lastModifiedAt;
    @LastModifiedBy
    LocalDateTime lastModifiedBy;
}
