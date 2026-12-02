package org.dromara.anduin.request;

import org.dromara.anduin.config.AuthConfig;
import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthStateCache;
import org.dromara.anduin.domain.AuthCallback;
import org.dromara.anduin.domain.AuthToken;
import org.dromara.anduin.domain.AuthUserDetails;
import org.dromara.anduin.enums.AuthDefaultSource;
import org.dromara.anduin.enums.AuthUserGender;
import org.dromara.anduin.enums.scope.AuthGiteeScope;
import org.dromara.anduin.http.UrlBuilder;
import org.dromara.anduin.utils.AuthScopeUtils;
import tools.jackson.databind.JsonNode;

/**
 * Gitee登录
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.0.0
 */
public class AuthGiteeRequest extends AuthDefaultRequest {

    public AuthGiteeRequest(AuthConfig config) {
        super(config, AuthDefaultSource.GITEE);
    }

    public AuthGiteeRequest(AuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSource.GITEE, authStateCache);
    }

    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        String response = doPostAuthorizationCode(authCallback.getCode());

        JsonNode accessTokenObject = toNode(response);
        validateResponse(accessTokenObject);

        return AuthToken.builder()
                .accessToken(getStringValue(accessTokenObject, Keys.OAUTH2.ACCESS_TOKEN))
                .expireIn(getIntValue(accessTokenObject, Keys.OAUTH2.EXPIRES_IN))
                .refreshToken(getStringValue(accessTokenObject, Keys.OAUTH2.REFRESH_TOKEN))
                .scope(getStringValue(accessTokenObject, Keys.OAUTH2.SCOPE))
                .tokenType(getStringValue(accessTokenObject, Keys.OAUTH2.TOKEN_TYPE))
                .build();
    }

    @Override
    public AuthUserDetails getUserDetails(AuthToken authToken) {
        String userInfo = doGetUserDetails(authToken);

        JsonNode userDetailsObject = toNode(userInfo);
        validateResponse(userDetailsObject);

        return AuthUserDetails.builder()
                .rawUserDetails(userDetailsObject)
                .uuid(getStringValue(userDetailsObject, Keys.USERINFO.ID))
                .username(getStringValue(userDetailsObject, "login"))
                .avatar(getStringValue(userDetailsObject, Keys.USERINFO.AVATAR_URL))
                .blog(getStringValue(userDetailsObject, "blog"))
                .nickname(getStringValue(userDetailsObject, Keys.USERINFO.NAME))
                .company(getStringValue(userDetailsObject, Keys.USERINFO.COMPANY))
                .location(getStringValue(userDetailsObject, Keys.USERINFO.ADDRESS))
                .email(getStringValue(userDetailsObject, Keys.USERINFO.EMAIL))
                .remark(getStringValue(userDetailsObject, "bio"))
                .gender(AuthUserGender.UNKNOWN)
                .token(authToken)
                .source(source.toString())
                .build();
    }

    /**
     * 返回带{@code state}参数的授权url，授权回调时会带上这个{@code state}
     *
     * @param state state 验证授权流程的参数，可以防止csrf
     * @return 返回授权地址
     */
    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(super.authorize(state))
                .queryParam(Keys.OAUTH2.SCOPE, this.getScopes(" ", true, AuthScopeUtils.getDefaultScopes(AuthGiteeScope.values())))
                .build();
    }
}
