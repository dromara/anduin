package org.dromara.anduin.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;

/**
 * 授权回调时的参数类
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.8.0
 */
public class AuthCallback implements Serializable {

    /**
     * 访问AuthorizeUrl后回调时带的参数code
     */
    private String code;

    /**
     * 访问AuthorizeUrl后回调时带的参数state，用于和请求AuthorizeUrl前的state比较，防止CSRF攻击
     */
    private String state;

    /**
     * 访问AuthorizeUrl后回调时带的参数auth_code，该参数目前只使用于支付宝登录
     */
    @JsonProperty("auth_code")
    private String alipayAuthCode;

    /**
     * 华为授权登录接受code的参数名
     *
     * @since 1.10.0
     */
    @JsonProperty("authorization_code")
    private String huaweiAuthorizationCode;

    /**
     * Twitter回调后返回的oauth_token
     *
     * @since 1.13.0
     */
    @JsonProperty("oauth_token")
    private String twitterOAuthToken;

    /**
     * Twitter回调后返回的oauth_verifier
     *
     * @since 1.13.0
     */
    @JsonProperty("oauth_verifier")
    private String twitterOAuthVerifier;

    /**
     * 苹果仅在用户首次授权应用程序时返回此值。如果您的应用程序已经获得了用户的授权，那么苹果将不会再次返回此值
     *
     * @see <a href="https://developer.apple.com/documentation/sign_in_with_apple/useri">user info</a>
     */
    @JsonProperty("user")
    private String appleUser;

    /**
     * 苹果错误信息，仅在用户取消授权时返回此值
     *
     * @see <a href="https://developer.apple.com/documentation/sign_in_with_apple/sign_in_with_apple_js/incorporating_sign_in_with_apple_into_other_platforms">error response</a>
     */
    private String error;

    public String getCode() {
        return StringUtils.isEmpty(code) ? alipayAuthCode : code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getAlipayAuthCode() {
        return alipayAuthCode;
    }

    public void setAlipayAuthCode(String alipayAuthCode) {
        this.alipayAuthCode = alipayAuthCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getHuaweiAuthorizationCode() {
        return huaweiAuthorizationCode;
    }

    public void setHuaweiAuthorizationCode(String huaweiAuthorizationCode) {
        this.huaweiAuthorizationCode = huaweiAuthorizationCode;
    }

    public String getTwitterOAuthToken() {
        return twitterOAuthToken;
    }

    public void setTwitterOAuthToken(String twitterOAuthToken) {
        this.twitterOAuthToken = twitterOAuthToken;
    }

    public String getTwitterOAuthVerifier() {
        return twitterOAuthVerifier;
    }

    public void setTwitterOAuthVerifier(String twitterOAuthVerifier) {
        this.twitterOAuthVerifier = twitterOAuthVerifier;
    }

    public String getAppleUser() {
        return appleUser;
    }

    public void setAppleUser(String appleUser) {
        this.appleUser = appleUser;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String code;
        private String state;
        private String alipayAuthCode;
        private String huaweiAuthorizationCode;
        private String twitterOAuthToken;
        private String twitterOAuthVerifier;
        private String appleUser;
        private String error;

        protected Builder() {
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public Builder alipayAuthCode(String alipayAuthCode) {
            this.alipayAuthCode = alipayAuthCode;
            return this;
        }


        public Builder huaweiAuthorizationCode(String huaweiAuthorizationCode) {
            this.huaweiAuthorizationCode = huaweiAuthorizationCode;
            return this;
        }

        public Builder twitterOAuthToken(String twitterOAuthToken) {
            this.twitterOAuthToken = twitterOAuthToken;
            return this;
        }

        public Builder twitterOAuthVerifier(String twitterOAuthVerifier) {
            this.twitterOAuthVerifier = twitterOAuthVerifier;
            return this;
        }

        public Builder appleUser(String appleUser) {
            this.appleUser = appleUser;
            return this;
        }

        public Builder error(String error) {
            this.error = error;
            return this;
        }

        public AuthCallback build() {
            AuthCallback domain = new AuthCallback();
            domain.setCode(this.code);
            domain.setState(this.state);
            domain.setAlipayAuthCode(this.alipayAuthCode);
            domain.setHuaweiAuthorizationCode(this.huaweiAuthorizationCode);
            domain.setTwitterOAuthToken(this.twitterOAuthToken);
            domain.setTwitterOAuthVerifier(this.twitterOAuthVerifier);
            domain.setAppleUser(this.appleUser);
            domain.setError(this.error);
            return domain;
        }
    }
}
