package com.kubebank.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@MappedSuperclass
@Getter
@Setter
@ToString
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {
    @CreatedDate
    @Column(updatable = false) // to prevent updates to this field after the initial creation
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(insertable = false) // to prevent setting this field during the initial creation, it will be set automatically when the entity is updated
    private LocalDateTime updatedAt;

    @CreatedBy
    @Column(updatable = false) // to prevent updates to this field after the initial creation
    private String createdBy;

    @LastModifiedDate
    @Column(insertable = false)// to prevent setting this field during the initial creation, it will be set automatically when the entity is updated
    private String updatedBy;
}
