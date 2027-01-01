package com.demisco.hcp_model.entity.hld;


import com.demisco.hcp_model.entity.security.AuditModel;
import com.demisco.hcp_model.entity.tpa.HcpPerson;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "extended_claim", schema = Schemas.HLD)
@Entity
public class ExtendedClaim extends AuditModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Claim claim;

    @JoinColumn(name = "attending_doctor_id")
    @ManyToOne
    private HcpPerson attendingDoctor;

    @Column
    private Integer epInquiryVersion;

    @Column
    private String epInquiryUniqueCodeOrDate;

    @Column(name = "e_assessment")
    private Boolean eAssessment;

}
