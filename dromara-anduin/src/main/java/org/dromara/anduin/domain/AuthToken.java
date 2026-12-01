package org.dromara.anduin.domain;

import java.io.Serial;
import java.io.Serializable;

/**
 * 授权所需的token
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.8
 */
public class AuthToken implements Serializable {

    @Serial
    private static final long serialVersionUID = -6369956181409868606L;
    private String accessToken;
    private int expireIn;
    private String refreshToken;
    private int refreshTokenExpireIn;
    private String uid;
    private String openId;
    private String accessCode;
    private String unionId;

    /**
     * Google附带属性
     */
    private String scope;
    private String tokenType;
    private String idToken;

    /**
     * 小米附带属性
     */
    private String macAlgorithm;
    private String macKey;

    /**
     * 企业微信附带属性
     *
     * @since 1.10.0
     */
    private String code;
    /**
     * 微信公众号 - 网页授权的登录时可用
     * <p>
     * 微信针对网页授权登录，增加了一个快照页的逻辑，快照页获取到的微信用户的 uid oid 和头像昵称都是虚拟的信息
     */
    private boolean snapshotUser;

    /**
     * Twitter附带属性
     *
     * @since 1.13.0
     */
    private String oauthToken;
    private String oauthTokenSecret;
    private String userId;
    private String screenName;
    private Boolean oauthCallbackConfirmed;

    /**
     * Apple附带属性
     */
    private String username;

    /**
     * 新版钉钉附带属性
     *
     * @since 1.16.7
     */
    private String corpId;

    public AuthToken() {
    }

    public AuthToken(String accessToken, int expireIn, String refreshToken, int refreshTokenExpireIn, String uid, String openId, String accessCode, String unionId, String scope, String tokenType, String idToken, String macAlgorithm, String macKey, String code, boolean snapshotUser, String oauthToken, String oauthTokenSecret, String userId, String screenName, Boolean oauthCallbackConfirmed, String username, String corpId) {
        this.accessToken = accessToken;
        this.expireIn = expireIn;
        this.refreshToken = refreshToken;
        this.refreshTokenExpireIn = refreshTokenExpireIn;
        this.uid = uid;
        this.openId = openId;
        this.accessCode = accessCode;
        this.unionId = unionId;
        this.scope = scope;
        this.tokenType = tokenType;
        this.idToken = idToken;
        this.macAlgorithm = macAlgorithm;
        this.macKey = macKey;
        this.code = code;
        this.snapshotUser = snapshotUser;
        this.oauthToken = oauthToken;
        this.oauthTokenSecret = oauthTokenSecret;
        this.userId = userId;
        this.screenName = screenName;
        this.oauthCallbackConfirmed = oauthCallbackConfirmed;
        this.username = username;
        this.corpId = corpId;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public int getExpireIn() {
        return expireIn;
    }

    public void setExpireIn(int expireIn) {
        this.expireIn = expireIn;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public int getRefreshTokenExpireIn() {
        return refreshTokenExpireIn;
    }

    public void setRefreshTokenExpireIn(int refreshTokenExpireIn) {
        this.refreshTokenExpireIn = refreshTokenExpireIn;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getAccessCode() {
        return accessCode;
    }

    public void setAccessCode(String accessCode) {
        this.accessCode = accessCode;
    }

    public String getUnionId() {
        return unionId;
    }

    public void setUnionId(String unionId) {
        this.unionId = unionId;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public String getIdToken() {
        return idToken;
    }

    public void setIdToken(String idToken) {
        this.idToken = idToken;
    }

    public String getMacAlgorithm() {
        return macAlgorithm;
    }

    public void setMacAlgorithm(String macAlgorithm) {
        this.macAlgorithm = macAlgorithm;
    }

    public String getMacKey() {
        return macKey;
    }

    public void setMacKey(String macKey) {
        this.macKey = macKey;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public boolean isSnapshotUser() {
        return snapshotUser;
    }

    public void setSnapshotUser(boolean snapshotUser) {
        this.snapshotUser = snapshotUser;
    }

    public String getOauthToken() {
        return oauthToken;
    }

    public void setOauthToken(String oauthToken) {
        this.oauthToken = oauthToken;
    }

    public String getOauthTokenSecret() {
        return oauthTokenSecret;
    }

    public void setOauthTokenSecret(String oauthTokenSecret) {
        this.oauthTokenSecret = oauthTokenSecret;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public Boolean getOauthCallbackConfirmed() {
        return oauthCallbackConfirmed;
    }

    public void setOauthCallbackConfirmed(Boolean oauthCallbackConfirmed) {
        this.oauthCallbackConfirmed = oauthCallbackConfirmed;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCorpId() {
        return corpId;
    }

    public void setCorpId(String corpId) {
        this.corpId = corpId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String accessToken;
        private int expireIn;
        private String refreshToken;
        private int refreshTokenExpireIn;
        private String uid;
        private String openId;
        private String accessCode;
        private String unionId;
        private String scope;
        private String tokenType;
        private String idToken;
        private String macAlgorithm;
        private String macKey;
        private String code;
        private boolean snapshotUser;
        private String oauthToken;
        private String oauthTokenSecret;
        private String userId;
        private String screenName;
        private Boolean oauthCallbackConfirmed;
        private String username;
        private String corpId;

        protected Builder() {
        }

        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder expireIn(int expireIn) {
            this.expireIn = expireIn;
            return this;
        }

        public Builder refreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public Builder refreshTokenExpireIn(int refreshTokenExpireIn) {
            this.refreshTokenExpireIn = refreshTokenExpireIn;
            return this;
        }

        public Builder uid(String uid) {
            this.uid = uid;
            return this;
        }

        public Builder openId(String openId) {
            this.openId = openId;
            return this;
        }

        public Builder accessCode(String accessCode) {
            this.accessCode = accessCode;
            return this;
        }

        public Builder unionId(String unionId) {
            this.unionId = unionId;
            return this;
        }

        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        public Builder tokenType(String tokenType) {
            this.tokenType = tokenType;
            return this;
        }

        public Builder idToken(String idToken) {
            this.idToken = idToken;
            return this;
        }

        public Builder macAlgorithm(String macAlgorithm) {
            this.macAlgorithm = macAlgorithm;
            return this;
        }

        public Builder macKey(String macKey) {
            this.macKey = macKey;
            return this;
        }

        public Builder code(String code) {
            this.code = code;
            return this;
        }

        public Builder snapshotUser(boolean snapshotUser) {
            this.snapshotUser = snapshotUser;
            return this;
        }

        public Builder oauthToken(String oauthToken) {
            this.oauthToken = oauthToken;
            return this;
        }

        public Builder oauthTokenSecret(String oauthTokenSecret) {
            this.oauthTokenSecret = oauthTokenSecret;
            return this;
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder screenName(String screenName) {
            this.screenName = screenName;
            return this;
        }

        public Builder oauthCallbackConfirmed(Boolean oauthCallbackConfirmed) {
            this.oauthCallbackConfirmed = oauthCallbackConfirmed;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder corpId(String corpId) {
            this.corpId = corpId;
            return this;
        }

        public AuthToken build() {
            AuthToken authToken = new AuthToken();
            authToken.setAccessToken(this.accessToken);
            authToken.setExpireIn(this.expireIn);
            authToken.setRefreshToken(this.refreshToken);
            authToken.setRefreshTokenExpireIn(this.refreshTokenExpireIn);
            authToken.setUid(this.uid);
            authToken.setOpenId(this.openId);
            authToken.setAccessCode(this.accessCode);
            authToken.setUnionId(this.unionId);
            authToken.setScope(this.scope);
            authToken.setTokenType(this.tokenType);
            authToken.setIdToken(this.idToken);
            authToken.setMacAlgorithm(this.macAlgorithm);
            authToken.setMacKey(this.macKey);
            authToken.setCode(this.code);
            authToken.setSnapshotUser(this.snapshotUser);
            authToken.setOauthToken(this.oauthToken);
            authToken.setOauthTokenSecret(this.oauthTokenSecret);
            authToken.setUserId(this.userId);
            authToken.setScreenName(this.screenName);
            authToken.setOauthCallbackConfirmed(this.oauthCallbackConfirmed);
            authToken.setUsername(this.username);
            authToken.setCorpId(this.corpId);
            return authToken;
        }
    }
}
