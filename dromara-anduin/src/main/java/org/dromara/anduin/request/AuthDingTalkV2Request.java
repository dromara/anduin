package org.dromara.anduin.request;

import org.dromara.anduin.config.AuthConfig;
import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthStateCache;
import org.dromara.anduin.domain.AuthCallback;
import org.dromara.anduin.domain.AuthToken;
import org.dromara.anduin.domain.AuthUserDetails;
import org.dromara.anduin.enums.AuthDefaultSource;
import org.dromara.anduin.enums.scope.AuthDingTalkScope;
import org.dromara.anduin.exception.AuthException;
import org.dromara.anduin.http.HttpHeader;
import org.dromara.anduin.http.UnifiedHttpClient;
import org.dromara.anduin.http.UrlBuilder;
import org.dromara.anduin.utils.AuthScopeUtils;
import org.dromara.anduin.utils.GlobalAuthUtils;
import org.dromara.anduin.utils.JsonUtils;
import tools.jackson.databind.JsonNode;

/**
 * 新版钉钉二维码登录
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.16.7
 */
public class AuthDingTalkV2Request extends AuthDefaultRequest {

    public AuthDingTalkV2Request(AuthConfig config) {
        super(config, AuthDefaultSource.DINGTALK_V2);
    }

    public AuthDingTalkV2Request(AuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSource.DINGTALK_V2, authStateCache);
    }

    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(source.authorize())
                .queryParam(Keys.OAUTH2.RESPONSE_TYPE, Keys.OAUTH2.CODE)
                .queryParam(Keys.OAUTH2.CLIENT_ID, config.getClientId())
                .queryParam(Keys.OAUTH2.SCOPE, this.getScopes(",", true, AuthScopeUtils.getDefaultScopes(AuthDingTalkScope.values())))
                .queryParam(Keys.OAUTH2.REDIRECT_URI, GlobalAuthUtils.urlEncode(config.getRedirectUri()))
                .queryParam("prompt", "consent")
                .queryParam("org_type", config.getDingTalkOrgType())
                .queryParam("corpId", config.getDingTalkCorpId())
                .queryParam("exclusiveLogin", config.isDingTalkExclusiveLogin())
                .queryParam("exclusiveCorpId", config.getDingTalkExclusiveCorpId())
                .queryParam(Keys.OAUTH2.STATE, getRealState(state))
                .build();
    }

    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        String response = doPostAuthorizationCode(authCallback.getCode());

        JsonNode accessTokenObject = toNode(response);
        if (!containsKey(accessTokenObject, "accessToken")) {
            throw new AuthException(JsonUtils.toJson(response), source);
        }

        return AuthToken.builder()
                .accessToken(getStringValue(accessTokenObject, "accessToken"))
                .expireIn(getIntValue(accessTokenObject, "expireIn"))
                .refreshToken(getStringValue(accessTokenObject, "refreshToken"))
                .corpId(getStringValue(accessTokenObject, "corpId"))
                .build();
    }

    @Override
    public AuthUserDetails getUserDetails(AuthToken authToken) {
        HttpHeader header = new HttpHeader();
        header.add("x-acs-dingtalk-access-token", authToken.getAccessToken());

        String response = UnifiedHttpClient.getAdapter().get(this.source.userInfo(), null, header, false).getBody();

        JsonNode userDetailsObject = toNode(response);

        authToken.setOpenId(getStringValue(userDetailsObject, "openId"));
        authToken.setUnionId(getStringValue(userDetailsObject, "unionId"));

        return AuthUserDetails.builder()
                .rawUserDetails(userDetailsObject)
                .uuid(getStringValue(userDetailsObject, "unionId"))
                .username(getStringValue(userDetailsObject, "nick"))
                .nickname(getStringValue(userDetailsObject, "nick"))
                .avatar(getStringValue(userDetailsObject, "avatarUrl"))
                .snapshotUser(getBooleanValue(userDetailsObject, "visitor"))
                .token(authToken)
                .source(source.toString())
                .build();
    }

    /**
     * 返回获取accessToken的url
     *
     * @param code 授权码
     * @return 返回获取accessToken的url
     */
    @Override
    protected String accessTokenUrl(String code) {
        return UrlBuilder.fromBaseUrl(source.accessToken())
                .queryParam(Keys.OAUTH2.CODE, code)
                .queryParam(Keys.PARAM.CLIENT_ID, config.getClientId())
                .queryParam(Keys.PARAM.CLIENT_SECRET, config.getClientSecret())
                .queryParam("grantType", Keys.OAUTH2.GRANT_TYPES.AUTHORIZATION_CODE)
                .build();
    }
}
