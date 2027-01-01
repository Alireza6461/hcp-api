package com.demisco.hcp_model.entity.hld;

import com.demisco.hcp_model.entity.security.AuditModel;
import com.demisco.hcp_model.entity.hli.ApplicationProductCoverage;
import com.demisco.hcp_model.entity.hli.Policy;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "claim_policy", schema = Schemas.HLD)
@SequenceGenerator(
        name = "claim_policy_seq_generator",
        sequenceName = "claim_policy_id_seq",
        schema = Schemas.HLD,
        allocationSize = 1
)
public class ClaimPolicy extends AuditModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;

    @Column
    private String nationalCode;
    @JoinColumn
    @ManyToOne
    private Policy policy;
    @Column(name = "health_contract")
    private String healthContract;
    @JoinColumn(name = "application_pro_coverage_id")
    @ManyToOne
    private ApplicationProductCoverage applicationProductCoverage;
}
