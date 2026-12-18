package com.demisco.hcp_model.entity.hli;

import com.demisco.hcp_model.entity.AuditModel;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Entity;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Table(name = "policy", schema = Schemas.HLI)
@Entity
@SequenceGenerator(
        name = "policy_seq_generator",
        sequenceName = "policy_id_seq",
        schema = Schemas.HLI,
        allocationSize = 1
)
public class Policy extends AuditModel {
}
