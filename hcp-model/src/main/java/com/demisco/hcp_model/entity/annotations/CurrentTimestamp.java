package com.demisco.hcp_model.entity.annotations;


import com.demisco.hcp_model.entity.helper.CurrentTimestampGeneration;
import org.hibernate.annotations.ValueGenerationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@ValueGenerationType(generatedBy = CurrentTimestampGeneration.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CurrentTimestamp {
}
