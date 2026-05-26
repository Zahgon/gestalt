package com.github.gestalt.config.validation.hibernate.builder;

import com.github.gestalt.config.validation.hibernate.config.HibernateModuleConfig;
import jakarta.validation.Validator;

/**
 * Builder for creating Vault specific configuration.
 * You can either provide the HibernateModuleConfig and the builder will create the client,
 * or you can provide a Vault client yourself.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class HibernateModuleBuilder {

    private Validator validator;

    private HibernateModuleBuilder() {
    }

    public static HibernateModuleBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the jakarta validator.
     *
     * @return the jakarta validator
     */
    public Validator getValidator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the jakarta validator.
     *
     * @param validator the jakarta validator
     * @return builder
     */
    public HibernateModuleBuilder setValidator(Validator validator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the HibernateModuleConfig.
     *
     * @return HibernateModuleConfig
     */
    public HibernateModuleConfig build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
