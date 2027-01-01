package com.demisco.hcp_model.entity.security;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@MappedSuperclass
@Setter
@Getter
public class effectiveModel <T extends Number> extends AuditModel<T> {

    private Date effectiveDate;

    private Date disableDate;
}
