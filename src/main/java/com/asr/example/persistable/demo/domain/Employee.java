package com.asr.example.persistable.demo.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Persistable;

import java.time.ZonedDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee implements Persistable<Long> {

    @JsonIgnore
    @Builder.Default
    transient Boolean isNew = true;

    @Id
    @Column(updatable = false)
    Long id;

    String employeeName;

    @JsonFormat(pattern = "E MMM dd yyyy HH:mm:ss 'GMT'Z (zzzz)")
    @Column(updatable = false)
    ZonedDateTime joiningDate;

    @JsonIgnore
    @Override
    public boolean isNew() {
        return this.isNew;
    }
}