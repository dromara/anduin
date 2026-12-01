package org.dromara.anduin.enums.scope;

import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthScope;

/**
 * @see <a href="https://developer.apple.com/documentation/sign_in_with_apple/clientconfigi/3230955-scope/">scope</a>
 */
public enum AuthAppleScope implements AuthScope {

    EMAIL(Keys.OAUTH2.SCOPES.EMAIL, "用户邮箱", true),
    NAME(Keys.OAUTH2.SCOPES.NAME, "用户名", true);

    private final String scope;
    private final String description;
    private final boolean defaulted;

    AuthAppleScope(String scope, String description, boolean isDefault) {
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
