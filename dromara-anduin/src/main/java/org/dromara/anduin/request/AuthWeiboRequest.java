package org.dromara.anduin.request;

import com.google.common.net.HttpHeaders;
import org.dromara.anduin.config.AuthConfig;
import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.definition.AuthStateCache;
import org.dromara.anduin.domain.AuthCallback;
import org.dromara.anduin.domain.AuthResponse;
import org.dromara.anduin.domain.AuthToken;
import org.dromara.anduin.domain.AuthUserDetails;
import org.dromara.anduin.enums.AuthDefaultSource;
import org.dromara.anduin.enums.AuthResponseStatus;
import org.dromara.anduin.enums.AuthUserGender;
import org.dromara.anduin.enums.scope.AuthWeiboScope;
import org.dromara.anduin.exception.AuthException;
import org.dromara.anduin.http.HttpHeader;
import org.dromara.anduin.http.UnifiedHttpClient;
import org.dromara.anduin.http.UrlBuilder;
import org.dromara.anduin.utils.AccessTokenUtils;
import org.dromara.anduin.utils.AuthScopeUtils;
import org.dromara.anduin.utils.IpUtils;
import tools.jackson.databind.JsonNode;


/**
 * 微博登录
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.0.0
 */
public class AuthWeiboRequest extends AuthDefaultRequest {

    public AuthWeiboRequest(AuthConfig config) {
        super(config, AuthDefaultSource.WEIBO);
    }

    public AuthWeiboRequest(AuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSource.WEIBO, authStateCache);
    }

    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        String response = doPostAuthorizationCode(authCallback.getCode());

        JsonNode accessTokenObject = toNode(response);
        validateResponse(accessTokenObject);

        return AuthToken.builder()
                .accessToken(getStringValue(accessTokenObject, Keys.OAUTH2.ACCESS_TOKEN))
                .expireIn(getIntValue(accessTokenObject, Keys.OAUTH2.EXPIRES_IN))
                .uid(getStringValue(accessTokenObject, Keys.USERINFO.UID))
                .openId(getStringValue(accessTokenObject, Keys.USERINFO.UID))
                .build();
    }

    @Override
    public AuthUserDetails getUserDetails(AuthToken authToken) {
        String accessToken = authToken.getAccessToken();
        String uid = authToken.getUid();
        String oauthParam = String.format("uid=%s&access_token=%s", uid, accessToken);

        HttpHeader header = new HttpHeader();
        header.add(HttpHeaders.AUTHORIZATION, AccessTokenUtils.oauth2(oauthParam));
        header.add("API-RemoteIP", IpUtils.getLocalIp());

        String userInfo = UnifiedHttpClient.getAdapter().get(userDetailsUrl(authToken), null, header, false).getBody();

        JsonNode userDetailsObject = toNode(userInfo);
        if (containsKey(userDetailsObject, Keys.RESPONSE_FIELDS.ERROR)) {
            throw new AuthException(getStringValue(userDetailsObject, Keys.RESPONSE_FIELDS.ERROR));
        }
        return AuthUserDetails.builder()
                .rawUserDetails(userDetailsObject)
                .uuid(getStringValue(userDetailsObject, Keys.USERINFO.ID))
                .username(getStringValue(userDetailsObject, Keys.USERINFO.NAME))
                .avatar(getStringValue(userDetailsObject, "profile_image_url"))
                .blog(containsKey(userDetailsObject, Keys.USERINFO.URL) ? "https://weibo.com/" + getStringValue(userDetailsObject, "profile_url") : getStringValue(userDetailsObject
                        , Keys.USERINFO.URL))
                .nickname(getStringValue(userDetailsObject, Keys.USERINFO.SCREENNAME))
                .location(getStringValue(userDetailsObject, Keys.USERINFO.LOCATION))
                .remark(getStringValue(userDetailsObject, Keys.USERINFO.DESCRIPTION))
                .gender(AuthUserGender.getRealGender(getStringValue(userDetailsObject, Keys.USERINFO.GENDER)))
                .token(authToken)
                .source(source.toString())
                .build();
    }

    /**
     * 返回获取userInfo的url
     *
     * @param authToken authToken
     * @return 返回获取userInfo的url
     */
    @Override
    protected String userDetailsUrl(AuthToken authToken) {
        return UrlBuilder.fromBaseUrl(source.userInfo())
                .queryParam(Keys.OAUTH2.ACCESS_TOKEN, authToken.getAccessToken())
                .queryParam(Keys.USERINFO.UID, authToken.getUid())
                .build();
    }

    @Override
    public String authorize(String state) {
        return UrlBuilder.fromBaseUrl(super.authorize(state))
                .queryParam(Keys.OAUTH2.SCOPE, this.getScopes(",", false, AuthScopeUtils.getDefaultScopes(AuthWeiboScope.values())))
                .build();
    }

    @Override
    public AuthResponse<?> revoke(AuthToken authToken) {
        String response = doGetRevoke(authToken);

        JsonNode object = toNode(response);
        if (containsKey(object, Keys.RESPONSE_FIELDS.ERROR)) {
            return AuthResponse.builder()
                    .code(AuthResponseStatus.FAILURE.getCode())
                    .message(getStringValue(object, Keys.RESPONSE_FIELDS.ERROR))
                    .build();
        }
        // 返回 result = true 表示取消授权成功，否则失败
        AuthResponseStatus status = getBooleanValue(object, Keys.RESPONSE_FIELDS.RESULT) ? AuthResponseStatus.SUCCESS : AuthResponseStatus.FAILURE;
        return AuthResponse.builder().code(status.getCode()).message(status.getMsg()).build();
    }
}
