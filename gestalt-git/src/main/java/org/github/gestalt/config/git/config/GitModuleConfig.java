package org.github.gestalt.config.git.config;

import org.eclipse.jgit.transport.CredentialsProvider;
import org.eclipse.jgit.transport.SshSessionFactory;
import org.github.gestalt.config.entity.GestaltModuleConfig;

/**
 * Google specific configuration.
 * You can either specify the project ID or it will get it from the default.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class GitModuleConfig implements GestaltModuleConfig {

    private CredentialsProvider credentials;

    private SshSessionFactory sshSessionFactory;

    public GitModuleConfig() {
    }

    public GitModuleConfig(CredentialsProvider credentials, SshSessionFactory sshSessionFactory) {
        this.credentials = credentials;
        this.sshSessionFactory = sshSessionFactory;
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSshSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SshSessionFactory getSshSessionFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSshSessionFactory(SshSessionFactory sshSessionFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCredentialsProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CredentialsProvider getCredentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCredentials(CredentialsProvider credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
