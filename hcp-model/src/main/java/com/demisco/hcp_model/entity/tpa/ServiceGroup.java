package com.demisco.hcp_model.entity.tpa;

import com.demisco.hcp_model.entity.security.AuditModel;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Table(name = "service_group", schema = Schemas.TPA)
@Entity
@SequenceGenerator(
        name = "service_group_seq_generator",
        sequenceName = "service_group_seq",
        schema = Schemas.TPA,
        allocationSize = 1
)
public class ServiceGroup extends AuditModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;

    @Column
    private String code;
    @Column
    private String name;
}
