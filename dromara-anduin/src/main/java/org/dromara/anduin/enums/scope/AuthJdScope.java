package org.dromara.anduin.enums.scope;

import org.dromara.anduin.definition.AuthScope;

/**
 * 京东平台 OAuth 授权范围
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @version 1.0.0
 * @since 1.0.0
 */
public enum AuthJdScope implements AuthScope {

    /**
     * {@code scope} 含义，以{@code description} 为准
     */
    SNSAPI_BASE("snsapi_base", "基础授权", true);

    private final String scope;
    private final String description;
    private final boolean defaulted;

    AuthJdScope(String scope, String description, boolean isDefault) {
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
