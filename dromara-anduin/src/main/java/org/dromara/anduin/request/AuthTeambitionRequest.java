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
import org.dromara.anduin.exception.AuthException;
import org.dromara.anduin.http.HttpHeader;
import org.dromara.anduin.http.UnifiedHttpClient;
import org.dromara.anduin.http.UrlBuilder;
import org.dromara.anduin.utils.AccessTokenUtils;
import tools.jackson.databind.JsonNode;

import java.util.HashMap;
import java.util.Map;

/**
 * Teambition授权登录
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.9.0
 */
public class AuthTeambitionRequest extends AuthDefaultRequest {

    public AuthTeambitionRequest(AuthConfig config) {
        super(config, AuthDefaultSource.TEAMBITION);
    }

    public AuthTeambitionRequest(AuthConfig config, AuthStateCache authStateCache) {
        super(config, AuthDefaultSource.TEAMBITION, authStateCache);
    }

    /**
     * @param authCallback 回调返回的参数
     * @return 所有信息
     */
    @Override
    public AuthToken getAccessToken(AuthCallback authCallback) {
        String response = doPostAuthorizationCode(authCallback.getCode());

        JsonNode accessTokenObject = toNode(response);
        validateResponse(accessTokenObject);

        return generateToken(accessTokenObject);
    }

    @Override
    public AuthUserDetails getUserDetails(AuthToken authToken) {
        String accessToken = authToken.getAccessToken();

        HttpHeader header = new HttpHeader();
        header.add(HttpHeaders.AUTHORIZATION, AccessTokenUtils.oauth2(accessToken));

        String response = UnifiedHttpClient.getAdapter().get(source.userInfo(), null, header, false).getBody();

        JsonNode userDetailsObject = toNode(response);
        validateResponse(userDetailsObject);

        authToken.setUid(getStringValue(userDetailsObject, "_id"));

        return AuthUserDetails.builder()
                .rawUserDetails(userDetailsObject)
                .uuid(getStringValue(userDetailsObject, "_id"))
                .username(getStringValue(userDetailsObject, Keys.USERINFO.NAME))
                .nickname(getStringValue(userDetailsObject, Keys.USERINFO.NAME))
                .avatar(getStringValue(userDetailsObject, "avatarUrl"))
                .blog(getStringValue(userDetailsObject, "website"))
                .location(getStringValue(userDetailsObject, Keys.USERINFO.LOCATION))
                .email(getStringValue(userDetailsObject, Keys.USERINFO.EMAIL))
                .gender(AuthUserGender.UNKNOWN)
                .token(authToken)
                .source(source.toString())
                .build();
    }

    @Override
    public AuthResponse<AuthToken> refresh(AuthToken oldToken) {
        String uid = oldToken.getUid();
        String refreshToken = oldToken.getRefreshToken();

        Map<String, String> params = new HashMap<>(4);
        params.put("_userId", uid);
        params.put(Keys.OAUTH2.REFRESH_TOKEN, refreshToken);

        String response = UnifiedHttpClient.getAdapter().post(source.refresh(), params, false).getBody();

        JsonNode refreshTokenObject = toNode(response);
        validateResponse(refreshTokenObject);

        return AuthResponse.<AuthToken>builder()
                .code(AuthResponseStatus.SUCCESS.getCode())
                .data(generateToken(refreshTokenObject))
                .build();
    }

    private AuthToken generateToken(JsonNode jsonNode) {
        return AuthToken.builder()
                .accessToken(getStringValue(jsonNode, Keys.OAUTH2.ACCESS_TOKEN))
                .refreshToken(getStringValue(jsonNode, Keys.OAUTH2.REFRESH_TOKEN))
                .build();
    }

    @Override
    protected String accessTokenUrl(String code) {
        return UrlBuilder.fromBaseUrl(source.accessToken())
                .queryParam(Keys.OAUTH2.CLIENT_ID, config.getClientId())
                .queryParam(Keys.OAUTH2.CLIENT_SECRET, config.getClientSecret())
                .queryParam(Keys.OAUTH2.CODE, code)
                .queryParam(Keys.OAUTH2.GRANT_TYPE, Keys.OAUTH2.CODE)
                .build();
    }

    /**
     * 检查响应内容是否正确
     *
     * @param object 请求响应内容
     */
    @Override
    protected void validateResponse(JsonNode object) {
        if ((containsKey(object, Keys.USERINFO.MESSAGE) && containsKey(object, Keys.USERINFO.NAME))) {
            throw new AuthException(getStringValue(object, Keys.USERINFO.NAME) + ", " + getStringValue(object, Keys.USERINFO.MESSAGE));
        }
    }
}
