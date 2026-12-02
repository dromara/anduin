package org.dromara.anduin.request;

import org.dromara.anduin.config.AuthConfig;
import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthStateCache;
import org.dromara.anduin.domain.AuthCallback;
import org.dromara.anduin.domain.AuthResponse;
import org.dromara.anduin.domain.AuthToken;
import org.dromara.anduin.domain.AuthUserDetails;
import org.dromara.anduin.enums.AuthUserGender;
import org.dromara.anduin.enums.scope.AuthRenrenScope;
import org.dromara.anduin.exception.AuthException;
import org.dromara.anduin.http.HttpUrlEncoding;
import org.dromara.anduin.http.UnifiedHttpClient;
import org.dromara.anduin.http.UrlBuilder;
import org.dromara.anduin.utils.AuthScopeUtils;
import tools.jackson.databind.JsonNode;

import java.util.Objects;

import static org.dromara.anduin.enums.AuthDefaultSource.RENREN;
import static org.dromara.anduin.enums.AuthResponseStatus.SUCCESS;

/**
 * 人人登录
 *
 * @author hongwei.peng (pengisgood(at)gmail(dot)com)
 * @since 1.9.0
 */
public class AuthRenrenRequest extends AuthDefaultRequest {

    public AuthRenrenRequest(AuthConfig config) {
        super(config, RENREN);
    }

    public AuthRenrenRequest(AuthConfig config, AuthStateCache authStateCache) {
        super(config, RENREN, authStateCache);
    }

    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        return this.getToken(accessTokenUrl(authCallback.getCode()));
    }

    @Override
    public AuthUserDetails getUserDetails(AuthToken authToken) {
        String response = doGetUserDetails(authToken);

        JsonNode object = toNode(response);
        JsonNode userDetailsObject = getObjectNode(object, "response");

        return AuthUserDetails.builder()
                .rawUserDetails(userDetailsObject)
                .uuid(getStringValue(userDetailsObject, Keys.USERINFO.ID))
                .avatar(getAvatarUrl(userDetailsObject))
                .nickname(getStringValue(userDetailsObject, Keys.USERINFO.NAME))
                .company(getCompany(userDetailsObject))
                .gender(getGender(userDetailsObject))
                .token(authToken)
                .source(source.toString())
                .build();
    }

    @Override
    public AuthResponse<AuthToken> refresh(AuthToken authToken) {
        return AuthResponse.<AuthToken>builder()
                .code(SUCCESS.getCode())
                .data(getToken(this.refreshTokenUrl(authToken.getRefreshToken())))
                .build();
    }

    private AuthToken getToken(String url) {
        String response = UnifiedHttpClient.getAdapter().post(url).getBody();
        JsonNode accessTokenObject = toNode(response);
        if (containsKey(accessTokenObject, Keys.RESPONSE_FIELDS.ERROR)) {
            throw new AuthException("Failed to get token from Renren: " + accessTokenObject.toString());
        }

        JsonNode userObject = getObjectNode(accessTokenObject, Keys.USERINFO.USER);

        return AuthToken.builder()
                .accessToken(HttpUrlEncoding.encode(getStringValue(accessTokenObject, Keys.OAUTH2.ACCESS_TOKEN)))
                .expireIn(getIntValue(accessTokenObject, Keys.OAUTH2.EXPIRES_IN))
                .refreshToken(HttpUrlEncoding.encode(getStringValue(accessTokenObject, Keys.OAUTH2.REFRESH_TOKEN)))
                .openId(getStringValue(userObject, Keys.USERINFO.ID))
                .tokenType(getStringValue(accessTokenObject, Keys.OAUTH2.TOKEN_TYPE))
                .build();
    }

    private String getAvatarUrl(JsonNode userObj) {
        JsonNode jsonArray = getArrayNode(userObj, Keys.USERINFO.AVATAR);
        if (Objects.isNull(jsonArray) || jsonArray.isEmpty()) {
            return null;
        }
        return getStringValue(jsonArray.asArray().get(0), Keys.USERINFO.URL);
    }

    private AuthUserGender getGender(JsonNode userObj) {
        JsonNode basicInformation = getObjectNode(userObj, "basicInformation");
        if (Objects.isNull(basicInformation)) {
            return AuthUserGender.UNKNOWN;
        }
        return AuthUserGender.getRealGender(getStringValue(basicInformation, Keys.USERINFO.SEX));
    }

    private String getCompany(JsonNode userObj) {
        JsonNode jsonArray = getArrayNode(userObj, "work");
        if (Objects.isNull(jsonArray) || jsonArray.isEmpty()) {
            return null;
        }
        return getStringValue(jsonArray.asArray().get(0), Keys.USERINFO.NAME);
    }

    /**
     * 返回获取userInfo的url
     *
     * @param authToken 用户授权后的token
     * @return 返回获取userInfo的url
     */
    @Override
    protected String userDetailsUrl(AuthToken authToken) {
        return UrlBuilder.fromBaseUrl(source.userInfo())
                .queryParam(Keys.OAUTH2.ACCESS_TOKEN, authToken.getAccessToken())
                .queryParam("userId", authToken.getOpenId())
                .build();
    }

    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(super.authorize(state))
                .queryParam(Keys.OAUTH2.SCOPE, this.getScopes(",", false, AuthScopeUtils.getDefaultScopes(AuthRenrenScope.values())))
                .build();
    }
}
