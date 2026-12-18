package com.demisco.hcp_model.enums;

import lombok.Getter;

@Getter
public enum DbSchema {

    TPA(Schemas.TPA),
    HLI(Schemas.HLI),
    HLD(Schemas.HLD);

    private final String schemaName;

    DbSchema(String schemaName) {
        this.schemaName = schemaName;
    }

}