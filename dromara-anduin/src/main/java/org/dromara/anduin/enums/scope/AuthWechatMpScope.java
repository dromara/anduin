package org.dromara.anduin.enums.scope;

import org.dromara.anduin.definition.AuthScope;

/**
 * 微信公众平台 OAuth 授权范围
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @version 1.0.0
 * @since 1.0.0
 */
public enum AuthWechatMpScope implements AuthScope {
    /**
     * {@code scope} 含义，以{@code description} 为准
     */
    SNSAPI_USERINFO("snsapi_userinfo", "弹出授权页面，可通过openid拿到昵称、性别、所在地。并且， 即使在未关注的情况下，只要用户授权，也能获取其信息", true),
    SNSAPI_BASE("snsapi_base", "不弹出授权页面，直接跳转，只能获取用户openid", false);

    private final String scope;
    private final String description;
    private final boolean defaulted;

    AuthWechatMpScope(String scope, String description, boolean isDefault) {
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
