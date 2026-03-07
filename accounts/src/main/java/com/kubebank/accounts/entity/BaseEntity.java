package com.kubebank.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@MappedSuperclass
@Getter
@Setter
@ToString
public class BaseEntity {
    @Column(updatable = false) // to prevent updates to this field after the initial creation
    private LocalDateTime createdAt;
    @Column(insertable = false) // to prevent setting this field during the initial creation, it will be set automatically when the entity is updated
    private LocalDateTime updatedAt;
    @Column(updatable = false) // to prevent updates to this field after the initial creation
    private String createdBy;
    @Column(insertable = false)// to prevent setting this field during the initial creation, it will be set automatically when the entity is updated
    private String updatedBy;
}
