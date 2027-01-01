package com.demisco.hcp_model.entity.hli;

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
@Table(name = "application_pro_coverage" , schema = Schemas.HLI)
@Entity
@SequenceGenerator(
        name = "application_pro_coverage_seq_generator",
        sequenceName = "application_pro_coverage_id_seq",
        schema = Schemas.HLI,
        allocationSize = 1
)
public class ApplicationProductCoverage extends AuditModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;
}

