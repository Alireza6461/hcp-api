package com.demisco.hcp_model.entity.hld;

import com.demisco.hcp_model.entity.security.AuditTimeStampModel;
import com.demisco.hcp_model.entity.tpa.HcpCompany;
import com.demisco.hcp_model.entity.tpa.ServiceGroup;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
@Entity
@Table(name = "Claim", schema = Schemas.HLD, indexes = {
        @Index(name = "idx_claim_id_year", columnList = "id, year, receptionDate, releaseDate")
})
@SequenceGenerator(
        name = "claim_seq_generator",
        sequenceName = "claim_id_seq",
        schema = Schemas.HLD,
        allocationSize = 1
)
public class Claim extends AuditTimeStampModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;

    @Column
    private String claimNumber;

    @Column
    private Long totalAmount;
    @Column
    private Long firstCoverAmount;
    @Column
    private Long nonInsuredAmount;
    @Column
    private Long insuredAmount;
    @Column
    private Long franchiseAmount;
    @Column
    private Long extraObligationAmount;
    @Column
    private Long coveredAmount;
    @Column
    private Long professionalFee;
    @Column(name = "diff_first_cover_franchise")
    private Long differentFirstCoverFranchiseAmount;
    @Column
    private Integer year;
    @Column
    private Date receptionDate;
    @Column
    private Date releaseDate;
    @JoinColumn(name = "used_service_group_id")
    @ManyToOne
    private ServiceGroup usedServiceGroup;
    @JoinColumn(name = "hcp_company_id")
    @ManyToOne
    private HcpCompany hcpCompany;
    @JoinColumn
    @OneToOne(mappedBy = "claim", cascade = CascadeType.ALL)
    private ExtendedClaim extendedClaim;
    @JoinColumn
    @OneToOne
    private ClaimPolicy claimPolicy;
    @Column(name = "hcp_name")
    private String hcpName;

}
