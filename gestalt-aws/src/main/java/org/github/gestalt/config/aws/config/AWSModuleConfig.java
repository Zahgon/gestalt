package org.github.gestalt.config.aws.config;

import org.github.gestalt.config.entity.GestaltModuleConfig;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;

/**
 * AWS specific configuration.
 * You can either specify the region and Gestalt will use defaults to build the SecretsManagerClient
 * or you can provide a SecretsManagerClient yourself.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class AWSModuleConfig implements GestaltModuleConfig {

    private String region;

    private SecretsManagerClient secretsClient;

    private S3Client s3Client;

    AWSModuleConfig() {
    }

    public AWSModuleConfig(String region) {
        this.region = region;
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Region to use for aws.
     *
     * @return Region to use for aws
     */
    public String getRegion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set region to use for aws.
     *
     * @param region region to use for aws
     */
    public void setRegion(String region) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSecretsClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * SecretsManagerClient to use to communicate with AWS.
     *
     * @return SecretsManagerClient to use to communicate with AWS.
     */
    public SecretsManagerClient getSecretsClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the SecretsManagerClient to use to communicate with AWS.
     * If this is not set, then you must provide the region and
     * it will be constructed using defaults.
     *
     * @param secretsClient Set the SecretsManagerClient to use to communicate with AWS.
     */
    public void setSecretsClient(SecretsManagerClient secretsClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the AWS Module Config has an S3 client registered.
     *
     * @return If the AWS Module Config has an S3 client registered.
     */
    public boolean hasS3Client() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the S3 Client.
     *
     * @return the S3 Client.
     */
    public S3Client getS3Client() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the S3 Client.
     *
     * @param s3Client the S4 Client used to interact with S3
     */
    public void setS3Client(S3Client s3Client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
