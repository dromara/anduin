package org.dromara.anduin.config;

import org.apache.commons.lang3.StringUtils;
import org.dromara.anduin.definition.AuthSource;
import org.dromara.anduin.domain.AuthCallback;
import org.dromara.anduin.http.HttpConfig;
import org.dromara.anduin.request.AuthDefaultRequest;
import org.dromara.anduin.utils.AuthValidator;

import java.util.List;

/**
 * JustAuth配置类
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.8
 */
public class AuthConfig {

    /**
     * 客户端id：对应各平台的appKey
     */
    private String clientId;

    /**
     * 客户端Secret：对应各平台的appSecret
     */
    private String clientSecret;

    /**
     * 登录成功后的回调地址
     */
    private String redirectUri;

    /**
     * 自托管授权服务器地址。
     * <p>
     * 用于 Gitea、MaxKey、TopIAM 等支持私有化部署的平台，例如：
     * {@code https://gitea.example.com}。
     */
    private String serverUrl;

    /**
     * 支付宝公钥：当选择支付宝登录时，该值可用
     * 对应“RSA2(SHA256)密钥”中的“支付宝公钥”
     *
     * @deprecated 请使用AuthAlipayRequest的构造方法设置"alipayPublicKey"
     */
    @Deprecated
    private String alipayPublicKey;

    /**
     * 是否需要申请unionid，目前只针对qq登录
     * 注：qq授权登录时，获取unionid需要单独发送邮件申请权限。如果个人开发者账号中申请了该权限，可以将该值置为true，在获取openId时就会同步获取unionId
     * 参考链接：http://wiki.connect.qq.com/unionid%E4%BB%8B%E7%BB%8D
     * <p>
     * 1.7.1版本新增参数
     */
    private boolean unionId;

    /**
     * Stack Overflow Key
     * <p>
     *
     * @since 1.9.0
     */
    private String stackOverflowKey;

    /**
     * 企业微信，授权方的网页应用ID
     *
     * @since 1.10.0
     */
    private String agentId;

    /**
     * 企业微信第三方授权用户类型，member|admin
     *
     * @since 1.10.0
     */
    private String usertype;

    /**
     * 域名前缀。
     * <p>
     * 使用 Coding 登录和 Okta 登录时，需要传该值。
     * <p>
     * Coding 登录：团队域名前缀，比如以“ https://justauth.coding.net ”为例，{@code domainPrefix} = justauth
     * <p>
     * Okta 登录：Okta 账号域名前缀，比如以“ https://justauth.okta.com ”为例，{@code domainPrefix} = justauth
     *
     * @since 1.16.0
     */
    private String domainPrefix;

    /**
     * 针对国外服务可以单独设置代理
     * HttpConfig config = new HttpConfig();
     * config.setProxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", 10080)));
     * config.setTimeout(15000);
     *
     * @since 1.15.5
     */
    private HttpConfig httpConfig;

    /**
     * 忽略校验 {@code state} 参数，默认不开启。当 {@code ignoreCheckState} 为 {@code true} 时，
     * {@link AuthDefaultRequest#login(AuthCallback)} 将不会校验 {@code state} 的合法性。
     * <p>
     * 使用场景：当且仅当使用自实现 {@code state} 校验逻辑时开启
     * <p>
     * 以下场景使用方案仅作参考：
     * 1. 授权、登录为同端，并且全部使用 JustAuth 实现时，该值建议设为 {@code false};
     * 2. 授权和登录为不同端实现时，比如前端页面拼装 {@code authorizeUrl}，并且前端自行对{@code state}进行校验，
     * 后端只负责使用{@code code}获取用户信息时，该值建议设为 {@code true};
     *
     * <strong>如非特殊需要，不建议开启这个配置</strong>
     * <p>
     * 该方案主要为了解决以下类似场景的问题：
     *
     * @see <a href="https://github.com/justauth/JustAuth/issues/83">https://github.com/justauth/JustAuth/issues/83</a>
     * @since 1.15.6
     */
    private boolean ignoreCheckState;

    /**
     * 支持自定义授权平台的 scope 内容
     *
     * @since 1.15.7
     */
    private List<String> scopes;

    /**
     * 设备ID, 设备唯一标识ID
     *
     * @since 1.15.8
     */
    private String deviceId;

    /**
     * 喜马拉雅：客户端操作系统类型，1-iOS系统，2-Android系统，3-Web
     *
     * @since 1.15.9
     */
    private Integer clientOsType;

    /**
     * 喜马拉雅：客户端包名，如果 {@link AuthConfig#clientOsType} 为1或2时必填。对Android客户端是包名，对IOS客户端是Bundle ID
     *
     * @since 1.15.9
     */
    private String packId;

    /**
     * 是否开启 PKCE 模式，该配置仅用于支持 PKCE 模式的平台，针对无服务应用，不推荐使用隐式授权，推荐使用 PKCE 模式
     *
     * @since 1.15.9
     */
    private boolean pkce;

    /**
     * Okta 授权服务器的 ID， 默认为 default。如果要使用自定义授权服务，此处传实际的授权服务器 ID（一个随机串）
     * <p>
     * 创建自定义授权服务器，请参考：
     * <p>
     * ① https://developer.okta.com/docs/concepts/auth-servers
     * <p>
     * ② https://developer.okta.com/docs/guides/customize-authz-server
     *
     * @since 1.16.0
     */
    private String authServerId;
    /**
     * 忽略校验 {@code redirectUri} 参数，默认不开启。当 {@code ignoreCheckRedirectUri} 为 {@code true} 时，
     * {@link AuthValidator#validateConfig(AuthConfig, AuthSource)} 将不会校验 {@code redirectUri} 的合法性。
     *
     * @since 1.16.1
     */
    private boolean ignoreCheckRedirectUri;

    /**
     * Microsoft Entra ID（原微软 AAD）中的租户 ID
     */
    private String tenantId;

    /**
     * 苹果开发者账号中的密钥标识符
     *
     * @see <a href="https://developer.apple.com/help/account/configure-app-capabilities/create-a-sign-in-with-apple-private-key/">create-a-sign-in-with-apple-private-key</a>
     */
    private String kid;

    /**
     * 苹果开发者账号中的团队ID
     *
     * @see <a href="https://developer.apple.com/help/glossary/team-id/">team id</a>
     */
    private String teamId;

    /**
     * 新版企业微信 Web 登录时的参数，
     * <p>
     * 登录类型。ServiceApp：服务商登录；CorpApp：企业自建/代开发应用登录。
     *
     * @see <a href="https://developer.work.weixin.qq.com/document/path/98152">https://developer.work.weixin.qq.com/document/path/98152</a>
     * @since 1.16.7
     */
    private String loginType = "CorpApp";

    /**
     * 企业微信平台的语言编码
     *
     * @since 1.16.7
     */
    private String lang = "zh";

    /**
     * 钉钉平台参数：控制输出特定类型的组织列表，org_type=management 表示只输出有管理权限的组织。
     * <p>
     * scope包含corpid时该参数存在意义。
     *
     * @see <a href="https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug">https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug</a>
     * @since 1.16.7
     */
    private String dingTalkOrgType;

    /**
     * 钉钉平台参数：用于指定用户需要选择的组织。
     * <p>
     * scope包含corpid时该参数存在意义。传入的corpId需要是当前用户所在的组织。
     *
     * @see <a href="https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug">https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug</a>
     * @since 1.16.7
     */
    private String dingTalkCorpId;

    /**
     * 钉钉平台参数：true表示专属帐号登录，展示组织代码输入页。
     *
     * @see <a href="https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug">https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug</a>
     * @since 1.16.7
     */
    private boolean dingTalkExclusiveLogin;

    /**
     * 钉钉平台参数：开启了专属帐号功能的组织corpId。
     * <p>
     * scope包含corpid时该参数存在意义。传入的corpId需要是当前用户所在的组织。
     *
     * @see <a href="https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug">https://open.dingtalk.com/document/orgapp/obtain-identity-credentials#title-4up-u8w-5ug</a>
     * @since 1.16.7
     */
    private String dingTalkExclusiveCorpId;

    public AuthConfig() {
    }

    public AuthConfig(String clientId, String clientSecret, String redirectUri, String serverUrl, String alipayPublicKey, boolean unionId, String stackOverflowKey, String agentId, String usertype, String domainPrefix, HttpConfig httpConfig, boolean ignoreCheckState, List<String> scopes, String deviceId, Integer clientOsType, String packId, boolean pkce, String authServerId, boolean ignoreCheckRedirectUri, String tenantId, String kid, String teamId, String loginType, String lang, String dingTalkOrgType, String dingTalkCorpId, boolean dingTalkExclusiveLogin, String dingTalkExclusiveCorpId) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.redirectUri = redirectUri;
        this.serverUrl = serverUrl;
        this.alipayPublicKey = alipayPublicKey;
        this.unionId = unionId;
        this.stackOverflowKey = stackOverflowKey;
        this.agentId = agentId;
        this.usertype = usertype;
        this.domainPrefix = domainPrefix;
        this.httpConfig = httpConfig;
        this.ignoreCheckState = ignoreCheckState;
        this.scopes = scopes;
        this.deviceId = deviceId;
        this.clientOsType = clientOsType;
        this.packId = packId;
        this.pkce = pkce;
        this.authServerId = authServerId;
        this.ignoreCheckRedirectUri = ignoreCheckRedirectUri;
        this.tenantId = tenantId;
        this.kid = kid;
        this.teamId = teamId;
        this.loginType = loginType;
        this.lang = lang;
        this.dingTalkOrgType = dingTalkOrgType;
        this.dingTalkCorpId = dingTalkCorpId;
        this.dingTalkExclusiveLogin = dingTalkExclusiveLogin;
        this.dingTalkExclusiveCorpId = dingTalkExclusiveCorpId;
    }

    /**
     * 保留新增 {@code serverUrl} 前的全参构造器签名，避免旧版本调用方升级后出现
     * {@link NoSuchMethodError}。
     */
    public AuthConfig(String clientId, String clientSecret, String redirectUri,
                      String alipayPublicKey, boolean unionId, String stackOverflowKey,
                      String agentId, String usertype, String domainPrefix, HttpConfig httpConfig,
                      boolean ignoreCheckState, List<String> scopes, String deviceId,
                      Integer clientOsType, String packId, boolean pkce, String authServerId,
                      boolean ignoreCheckRedirectUri, String tenantId, String kid, String teamId,
                      String loginType, String lang, String dingTalkOrgType, String dingTalkCorpId,
                      boolean dingTalkExclusiveLogin, String dingTalkExclusiveCorpId) {
        this(clientId, clientSecret, redirectUri, null, alipayPublicKey, unionId,
                stackOverflowKey, agentId, usertype, domainPrefix, httpConfig,
                ignoreCheckState, scopes, deviceId, clientOsType, packId, pkce,
                authServerId, ignoreCheckRedirectUri, tenantId, kid, teamId,
                loginType, lang, dingTalkOrgType, dingTalkCorpId,
                dingTalkExclusiveLogin, dingTalkExclusiveCorpId);
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public String getRedirectUri() {
        return redirectUri;
    }

    public void setRedirectUri(String redirectUri) {
        this.redirectUri = redirectUri;
    }

    public String getServerUrl() {
        return serverUrl;
    }

    public void setServerUrl(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    public String getAlipayPublicKey() {
        return alipayPublicKey;
    }

    public void setAlipayPublicKey(String alipayPublicKey) {
        this.alipayPublicKey = alipayPublicKey;
    }

    public boolean isUnionId() {
        return unionId;
    }

    public void setUnionId(boolean unionId) {
        this.unionId = unionId;
    }

    public String getStackOverflowKey() {
        return stackOverflowKey;
    }

    public void setStackOverflowKey(String stackOverflowKey) {
        this.stackOverflowKey = stackOverflowKey;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getUsertype() {
        return usertype;
    }

    public void setUsertype(String usertype) {
        this.usertype = usertype;
    }

    public String getDomainPrefix() {
        return domainPrefix;
    }

    public void setDomainPrefix(String domainPrefix) {
        this.domainPrefix = domainPrefix;
    }

    public HttpConfig getHttpConfig() {
        return httpConfig;
    }

    public void setHttpConfig(HttpConfig httpConfig) {
        this.httpConfig = httpConfig;
    }

    public boolean isIgnoreCheckState() {
        return ignoreCheckState;
    }

    public void setIgnoreCheckState(boolean ignoreCheckState) {
        this.ignoreCheckState = ignoreCheckState;
    }

    public List<String> getScopes() {
        return scopes;
    }

    public void setScopes(List<String> scopes) {
        this.scopes = scopes;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public Integer getClientOsType() {
        return clientOsType;
    }

    public void setClientOsType(Integer clientOsType) {
        this.clientOsType = clientOsType;
    }

    public String getPackId() {
        return packId;
    }

    public void setPackId(String packId) {
        this.packId = packId;
    }

    public boolean isPkce() {
        return pkce;
    }

    public void setPkce(boolean pkce) {
        this.pkce = pkce;
    }

    public String getAuthServerId() {
        return authServerId;
    }

    public void setAuthServerId(String authServerId) {
        this.authServerId = authServerId;
    }

    public boolean isIgnoreCheckRedirectUri() {
        return ignoreCheckRedirectUri;
    }

    public void setIgnoreCheckRedirectUri(boolean ignoreCheckRedirectUri) {
        this.ignoreCheckRedirectUri = ignoreCheckRedirectUri;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getKid() {
        return kid;
    }

    public void setKid(String kid) {
        this.kid = kid;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getLoginType() {
        return loginType;
    }

    public void setLoginType(String loginType) {
        this.loginType = loginType;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public String getDingTalkOrgType() {
        return dingTalkOrgType;
    }

    public void setDingTalkOrgType(String dingTalkOrgType) {
        this.dingTalkOrgType = dingTalkOrgType;
    }

    public String getDingTalkCorpId() {
        return dingTalkCorpId;
    }

    public void setDingTalkCorpId(String dingTalkCorpId) {
        this.dingTalkCorpId = dingTalkCorpId;
    }

    public boolean isDingTalkExclusiveLogin() {
        return dingTalkExclusiveLogin;
    }

    public void setDingTalkExclusiveLogin(boolean dingTalkExclusiveLogin) {
        this.dingTalkExclusiveLogin = dingTalkExclusiveLogin;
    }

    public String getDingTalkExclusiveCorpId() {
        return dingTalkExclusiveCorpId;
    }

    public void setDingTalkExclusiveCorpId(String dingTalkExclusiveCorpId) {
        this.dingTalkExclusiveCorpId = dingTalkExclusiveCorpId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String clientId;
        private String clientSecret;
        private String redirectUri;
        private String serverUrl;
        @Deprecated
        private String alipayPublicKey;
        private boolean unionId;
        private String stackOverflowKey;
        private String agentId;
        private String usertype;
        private String domainPrefix;
        private HttpConfig httpConfig;
        private boolean ignoreCheckState;
        private List<String> scopes;
        private String deviceId;
        private Integer clientOsType;
        private String packId;
        private boolean pkce;
        private String authServerId;
        private boolean ignoreCheckRedirectUri;
        private String tenantId;
        private String kid;
        private String teamId;
        private String loginType = "CorpApp";
        private String lang = "zh";
        private String dingTalkOrgType;
        private String dingTalkCorpId;
        private boolean dingTalkExclusiveLogin;
        private String dingTalkExclusiveCorpId;

        protected Builder() {

        }

        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
            return this;
        }

        public Builder redirectUri(String redirectUri) {
            this.redirectUri = redirectUri;
            return this;
        }

        public Builder serverUrl(String serverUrl) {
            this.serverUrl = serverUrl;
            return this;
        }

        public Builder alipayPublicKey(String alipayPublicKey) {
            this.alipayPublicKey = alipayPublicKey;
            return this;
        }

        public Builder unionId(boolean unionId) {
            this.unionId = unionId;
            return this;
        }

        public Builder stackOverflowKey(String stackOverflowKey) {
            this.stackOverflowKey = stackOverflowKey;
            return this;
        }

        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        public Builder usertype(String usertype) {
            this.usertype = usertype;
            return this;
        }

        public Builder domainPrefix(String domainPrefix) {
            this.domainPrefix = domainPrefix;
            return this;
        }

        public Builder httpConfig(HttpConfig httpConfig) {
            this.httpConfig = httpConfig;
            return this;
        }

        public Builder ignoreCheckState(boolean ignoreCheckState) {
            this.ignoreCheckState = ignoreCheckState;
            return this;
        }

        public Builder scopes(List<String> scopes) {
            this.scopes = scopes;
            return this;
        }

        public Builder deviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }

        public Builder clientOsType(Integer clientOsType) {
            this.clientOsType = clientOsType;
            return this;
        }

        public Builder packId(String packId) {
            this.packId = packId;
            return this;
        }

        public Builder authServerId(String authServerId) {
            this.authServerId = authServerId;
            return this;
        }

        public Builder pkce(boolean pkce) {
            this.pkce = pkce;
            return this;
        }

        public Builder ignoreCheckRedirectUri(boolean ignoreCheckRedirectUri) {
            this.ignoreCheckRedirectUri = ignoreCheckRedirectUri;
            return this;
        }

        public Builder tenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        public Builder kid(String kid) {
            this.kid = kid;
            return this;
        }

        public Builder teamId(String teamId) {
            this.teamId = teamId;
            return this;
        }

        public Builder loginType(String loginType) {
            this.loginType = loginType;
            return this;
        }

        public Builder lang(String lang) {
            this.loginType = lang;
            return this;
        }

        public Builder dingTalkOrgType(String dingTalkOrgType) {
            this.dingTalkOrgType = dingTalkOrgType;
            return this;
        }

        public Builder dingTalkCorpId(String dingTalkCorpId) {
            this.dingTalkCorpId = dingTalkCorpId;
            return this;
        }

        public Builder dingTalkExclusiveLogin(boolean dingTalkExclusiveLogin) {
            this.dingTalkExclusiveLogin = dingTalkExclusiveLogin;
            return this;
        }

        public Builder dingTalkExclusiveCorpId(String dingTalkExclusiveCorpId) {
            this.dingTalkExclusiveCorpId = dingTalkExclusiveCorpId;
            return this;
        }

        public AuthConfig build() {
            AuthConfig authConfig = new AuthConfig();
            authConfig.setClientId(this.clientId);
            authConfig.setClientSecret(this.clientSecret);
            authConfig.setRedirectUri(this.redirectUri);
            authConfig.setServerUrl(this.serverUrl);
            authConfig.setAlipayPublicKey(this.alipayPublicKey);
            authConfig.setUnionId(this.unionId);
            authConfig.setStackOverflowKey(this.stackOverflowKey);
            authConfig.setAgentId(this.agentId);
            authConfig.setUsertype(this.usertype);
            authConfig.setDomainPrefix(this.domainPrefix);
            authConfig.setHttpConfig(this.httpConfig);
            authConfig.setIgnoreCheckState(this.ignoreCheckState);
            authConfig.setScopes(this.scopes);
            authConfig.setDeviceId(this.deviceId);
            authConfig.setClientOsType(this.clientOsType);
            authConfig.setPackId(this.packId);
            authConfig.setPkce(this.pkce);
            authConfig.setAuthServerId(StringUtils.isEmpty(authServerId) ? "default" : authServerId);
            authConfig.setIgnoreCheckRedirectUri(this.ignoreCheckRedirectUri);
            authConfig.setTenantId(this.tenantId);
            authConfig.setKid(this.teamId);
            authConfig.setTeamId(this.teamId);
            authConfig.setLoginType(this.loginType);
            authConfig.setLang(this.lang);
            authConfig.setDingTalkOrgType(this.dingTalkOrgType);
            authConfig.setDingTalkCorpId(this.dingTalkCorpId);
            authConfig.setDingTalkExclusiveLogin(this.dingTalkExclusiveLogin);
            authConfig.setDingTalkExclusiveCorpId(teamId);
            return authConfig;
        }
    }
}
