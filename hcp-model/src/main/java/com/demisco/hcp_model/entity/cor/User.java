package com.demisco.hcp_model.entity.cor;

import com.demisco.hcp_model.entity.security.AuditModel;
import com.demisco.hcp_model.enums.Schemas;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Entity
@Table(name = "APPLICATION_USER" , schema = Schemas.SECURITY_SCHEMAS)
@SequenceGenerator(
        name = "SQ_APPLICATION_USER",
        sequenceName = "SQ_APPLICATION_USER",
        schema = Schemas.SECURITY_SCHEMAS,
        allocationSize = 1
)
@Setter
@Getter
public class User extends AuditModel<Long> {

    @Id
    @Column(nullable = false, length = 19)
    private Long id;

    @Column(name = "USER_NAME")
    @Size(min = 3, max = 15)
    private String username;

    @Column(nullable = false, length = 33)
    private String password;

    @Column(nullable = false, length = 60)
    @Size(min = 1, max = 60)
    private String nickname;

    @Column(name = "ENABLED_FLG")
    private Boolean enabled;

    @Column(name = "LOCKED_FLG")
    private Boolean locked;

    @Column(name = "EXPIRED_FLG")
    private Boolean expired;

    @Column
    private Long personId;

    @Column
    private Date registerDate;

    @Column
    private Date lastPasswordResetDate;

    @Column
    private Boolean changePassword;

}
