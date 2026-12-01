package org.dromara.anduin.enums.scope;

import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthScope;

/**
 * 钉钉平台 OAuth 授权范围
 * <p>
 * <a href="https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug">...</a>
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @version 1.0.0
 * @since 1.16.7
 */
public enum AuthDingTalkScope implements AuthScope {

    /**
     * 无需申请	默认开启
     */
    openid(Keys.OAUTH2.SCOPES.OPENID, "授权后可获得用户userid", true),
    /**
     * 无需申请	默认开启
     */
    corpid("corpid", "授权后可获得登录过程中用户选择的组织id", false);

    private final String scope;
    private final String description;
    private final boolean defaulted;

    AuthDingTalkScope(String scope, String description, boolean isDefault) {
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
