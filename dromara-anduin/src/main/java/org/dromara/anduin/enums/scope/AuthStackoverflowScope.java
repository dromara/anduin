package org.dromara.anduin.enums.scope;

import org.dromara.anduin.definition.AuthScope;

/**
 * Stackoverflow 平台 OAuth 授权范围
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @version 1.0.0
 * @since 1.0.0
 */
public enum AuthStackoverflowScope implements AuthScope {

    /**
     * {@code scope} 含义，以{@code description} 为准
     */
    read_inbox("read_inbox", "access a user's global inbox", true),
    NO_EXPIRY("no_expiry", "access_token's with this scope do not expire", false),
    WRITE_ACCESS("write_access", "perform write operations as a user", false),
    PRIVATE_INFO("private_info", "access full history of a user's private actions on the site", false);

    private final String scope;
    private final String description;
    private final boolean defaulted;

    AuthStackoverflowScope(String scope, String description, boolean isDefault) {
        this.scope = scope;
        this.description = description;
        this.defaulted = isDefault;
    }

    @Override
    public String getScope() {
        return scope;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public boolean isDefault() {
        return defaulted;
    }
}
