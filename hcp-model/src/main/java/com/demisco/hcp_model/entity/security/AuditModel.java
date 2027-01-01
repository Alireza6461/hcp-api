package com.demisco.hcp_model.entity.security;

import com.demisco.hcp_model.entity.annotations.Creator;
import com.demisco.hcp_model.entity.annotations.Modifier;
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
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@MappedSuperclass
@Setter
@Getter
public class AuditModel <T extends Number> extends BaseModel<T> {

    @JsonIgnore
    @Creator
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREATOR_ID", nullable = false, updatable = false)
    private User creator;

    @JsonIgnore
    @CreationTimestamp
    @Column(name = "CREATION_DATE", nullable = false, updatable = false, columnDefinition = "DATE")
    private Date creationDate;

    @JsonIgnore
    @Modifier
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LAST_MODIFIER_ID", nullable = false)
    private User lastModifier;

    @JsonIgnore
    @UpdateTimestamp
    @Column(name = "LAST_MODIFICATION_DATE", nullable = false, columnDefinition = "DATE")
    private Date lastModificationDate;

    @JsonIgnore
    @Version()
    @Column
    private Integer version;

}
