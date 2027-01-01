package com.demisco.hcp_model.entity.helper;

import com.demisco.hcp_model.entity.cor.User;
import org.hibernate.engine.spi.SessionImplementor;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;
import org.hibernate.generator.EventTypeSets;

import java.util.EnumSet;


public class ModifierGeneration
        implements BeforeExecutionGenerator {


    @Override
    public Object generate(SharedSessionContractImplementor session, Object owner, Object currentValue, EventType eventType) {
        Long userId = currentUserId();
        if (userId == null) {
            return currentValue;
        }

        return ((SessionImplementor) session).getReference(User.class, userId);
    }

    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.ALL;
    }

    private Long currentUserId() {
        throw new UnsupportedOperationException("TODO");
    }
}
