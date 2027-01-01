package com.demisco.hcp_model.entity.security;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import lombok.Getter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@MappedSuperclass
public class BaseModel <T extends Number> implements Serializable {

    @Transient
    private T id;


    @SuppressWarnings("unchecked")
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }
        if (this == other) return true;
        if (!(other instanceof BaseModel)) {
            return false;
        }
        final BaseModel<T> model = (BaseModel<T>) other;
        return this.getId() != null && model.getId() != null && this.getId().equals(model.getId());
    }

    @Override
    public int hashCode() {
        return this.getId() == null ? super.hashCode() : Objects.hash(this.getId());
    }
}
