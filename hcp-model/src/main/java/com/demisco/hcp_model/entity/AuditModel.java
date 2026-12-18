package com.demisco.hcp_model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@MappedSuperclass
@Setter
@Getter
public class AuditModel {

    @Id
    private  Long id;

    @Column(name = "creation_date")
    private Date creationDate;

    @Column(name = "lastModification_date")
    private Date lastModificationDate;
}
