package org.dromara.anduin.enums.scope;

import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthScope;

/**
 * Line 平台 OAuth 授权范围
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.16.0
 */
public enum AuthLineScope implements AuthScope {

    /**
     * {@code scope} 含义，以{@code description} 为准
     */

    PROFILE(Keys.OAUTH2.SCOPES.PROFILE, "Get profile details", true),
    OPENID(Keys.OAUTH2.SCOPES.OPENID, "Get id token", true),
    EMAIL(Keys.OAUTH2.SCOPES.EMAIL, "Get email (separate authorization required)", false);

    private final String scope;
    private final String description;
    private final boolean defaulted;

    AuthLineScope(String scope, String description, boolean isDefault) {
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
