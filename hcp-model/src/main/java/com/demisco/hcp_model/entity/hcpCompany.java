package com.demisco.hcp_model.entity;

import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
public class hcpCompany extends AuditModel{


    @Column(name = "name")
    private  String name;

    @Column(name = "code")
    private  String code;

    @Column(name = "siamCode")
    private String siamCode;

}
