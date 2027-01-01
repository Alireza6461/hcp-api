package com.demisco.hcp_model.entity.security;


import com.demisco.hcp_model.entity.annotations.CurrentTimestamp;
import com.demisco.hcp_model.entity.cor.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Setter
@Getter
public class AuditTimeStampModel <T extends Number> extends BaseModel<T> {

    @JoinColumn(name = "CREATOR_ID", nullable = false, updatable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User creator;

    @JsonIgnore
    @Column(name="CREATION_DATE", nullable = false, updatable = false)
    @CurrentTimestamp
    private LocalDateTime creationDate;

    @JsonIgnore
    @JoinColumn(name = "LAST_MODIFIER_ID",  nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private User lastModifier;

    @JsonIgnore
    @Column(name="LAST_MODIFICATION_DATE", nullable = false, updatable = false)
    @CurrentTimestamp
    private LocalDateTime lastModificationDate;

    @Column
    @Version
    private Integer version;
}
