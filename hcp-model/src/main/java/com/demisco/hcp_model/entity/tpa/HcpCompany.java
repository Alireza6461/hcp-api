package com.demisco.hcp_model.entity.tpa;

import com.demisco.hcp_model.entity.security.AuditModel;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
@Table(name = "hcp_company", schema = Schemas.TPA)
@SequenceGenerator(
        name = "hcp_company_seq_generator",
        sequenceName = "hcp_company_seq",
        schema = Schemas.TPA,
        allocationSize = 1
)
public class HcpCompany extends AuditModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "code")
    private String code;

    @Column(name = "siamCode")
    private String siamCode;

}
