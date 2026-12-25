package org.dromara.anduin.autoconfigure;

import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.dromara.anduin.autoconfigure.properties.AnduinHttpProxy;
import org.dromara.anduin.autoconfigure.properties.AnduinProperties;
import org.dromara.anduin.config.AuthConfig;
import org.dromara.anduin.definition.AuthRequest;
import org.dromara.anduin.definition.AuthStateCache;
import org.dromara.anduin.enums.AuthDefaultSource;
import org.dromara.anduin.http.HttpConfig;
import org.dromara.anduin.request.*;
import org.dromara.anduin.utils.AuthStateUtils;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * <p>Description: Anduin 认证请求工厂 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/12/24 17:00
 */
public class AnduinRequestFactory {

    private final AnduinProperties anduinProperties;
    private final AuthStateCache authStateCache;

    public AnduinRequestFactory(AnduinProperties anduinProperties, AuthStateCache authStateCache) {
        this.anduinProperties = anduinProperties;
        this.authStateCache = authStateCache;
    }

    /**
     * 获取认证配置
     *
     * @return {@link Optional}
     */
    private Optional<Map<String, AuthConfig>> getAuthConfigs() {
        return Optional.ofNullable(anduinProperties.getConfigs());
    }

    private void processHttpProxy(AuthDefaultSource authDefaultSource, AuthConfig authConfig, AnduinProperties.Proxy proxyProperties) {
        if (MapUtils.isNotEmpty(proxyProperties.getConfigs())) {
            AnduinHttpProxy anduinHttpProxy = proxyProperties.getConfigs().get(authDefaultSource.name());
            if (ObjectUtils.isNotEmpty(anduinHttpProxy)) {

                Proxy proxy = new Proxy(anduinHttpProxy.getType(), new InetSocketAddress(anduinHttpProxy.getHostname(), anduinHttpProxy.getPort()));
                long timeout = proxyProperties.getTimeout().toMillis();
                HttpConfig httpConfig = new HttpConfig(Long.valueOf(timeout).intValue(), proxy);

                authConfig.setHttpConfig(httpConfig);
            }
        }
    }

    /**
     * 根据 {@link AuthDefaultSource} 和 {@link AuthConfig} 生成对应的 {@link AuthRequest}。
     * 这里都是 Anduin 中的内容
     *
     * @param authDefaultSource 登录类型 {@link AuthDefaultSource}
     * @param authConfig        登录认证配置 {@link AuthConfig}
     * @return 认证请求 {@link AuthRequest} 或者 null
     */
    private AuthRequest getAuthRequest(AuthDefaultSource authDefaultSource, AuthConfig authConfig) {
        processHttpProxy(authDefaultSource, authConfig, anduinProperties.getProxy());

        return switch (authDefaultSource) {
            case GITHUB -> new AuthGithubRequest(authConfig, authStateCache);
            case WEIBO -> new AuthWeiboRequest(authConfig, authStateCache);
            case GITEE -> new AuthGiteeRequest(authConfig, authStateCache);
            case DINGTALK -> new AuthDingTalkRequest(authConfig, authStateCache);
            case BAIDU -> new AuthBaiduRequest(authConfig, authStateCache);
//            case CSDN -> new AuthCsdnRequest(authConfig, this.getJustAuthStateRedisCache());
            case CODING -> new AuthCodingRequest(authConfig, authStateCache);
            case OSCHINA -> new AuthOschinaRequest(authConfig, authStateCache);
            case ALIPAY -> new AuthAlipayRequest(authConfig, anduinProperties.getAlipayPublicKey(), authStateCache);
            case QQ -> new AuthQqRequest(authConfig, authStateCache);
            case WECHAT_MP -> new AuthWeChatMpRequest(authConfig, authStateCache);
            case WECHAT_OPEN -> new AuthWeChatOpenRequest(authConfig, authStateCache);
            case WECHAT_ENTERPRISE -> new AuthWeChatEnterpriseQrcodeRequest(authConfig, authStateCache);
            case WECHAT_ENTERPRISE_WEB -> new AuthWeChatEnterpriseWebRequest(authConfig, authStateCache);
            case TAOBAO -> new AuthTaobaoRequest(authConfig, authStateCache);
            case GOOGLE -> new AuthGoogleRequest(authConfig, authStateCache);
            case FACEBOOK -> new AuthFacebookRequest(authConfig, authStateCache);
            case DOUYIN -> new AuthDouyinRequest(authConfig, authStateCache);
            case LINKEDIN -> new AuthLinkedinRequest(authConfig, authStateCache);
            case MICROSOFT -> new AuthMicrosoftRequest(authConfig, authStateCache);
            case MI -> new AuthMiRequest(authConfig, authStateCache);
            case TOUTIAO -> new AuthToutiaoRequest(authConfig, authStateCache);
            case TEAMBITION -> new AuthTeambitionRequest(authConfig, authStateCache);
            case RENREN -> new AuthRenrenRequest(authConfig, authStateCache);
            case PINTEREST -> new AuthPinterestRequest(authConfig, authStateCache);
            case STACK_OVERFLOW -> new AuthStackOverflowRequest(authConfig, authStateCache);
            case HUAWEI_V3 -> new AuthHuaweiV3Request(authConfig, authStateCache);
            case GITLAB -> new AuthGitlabRequest(authConfig, authStateCache);
            case KUJIALE -> new AuthKujialeRequest(authConfig, authStateCache);
            case ELEME -> new AuthElemeRequest(authConfig, authStateCache);
            case MEITUAN -> new AuthMeituanRequest(authConfig, authStateCache);
            case TWITTER -> new AuthTwitterRequest(authConfig, authStateCache);
            case FEISHU -> new AuthFeishuRequest(authConfig, authStateCache);
            case JD -> new AuthJdRequest(authConfig, authStateCache);
            case ALIYUN -> new AuthAliyunRequest(authConfig, authStateCache);
            case XMLY -> new AuthXmlyRequest(authConfig, authStateCache);
            case AFDIAN -> new AuthAfDianRequest(authConfig, authStateCache);
            default -> null;
        };
    }

    /**
     * 根据指定的 {@link AuthDefaultSource} 获取到对应的 {@link AuthRequest}
     *
     * @param source 第三方系统标识 {@link AuthDefaultSource}
     * @return 认证请求对象 {@link Optional<AuthRequest>}
     */
    private Optional<AuthRequest> getAuthRequest(AuthDefaultSource source) {
        return getAuthConfigs()
                .filter(MapUtils::isNotEmpty)
                .map(data -> data.get(source.name()))
                .map(config -> getAuthRequest(source, config));
    }

    /**
     * 根据指定的第三方系统标识获取到对应的 {@link AuthRequest}
     *
     * @param source 第三方系统标识
     * @return 认证请求对象 {@link Optional<AuthRequest>}
     */
    private Optional<AuthRequest> getAuthRequest(String source) {
        return Optional
                .ofNullable(EnumUtils.getEnum(AuthDefaultSource.class, source.toUpperCase()))
                .flatMap(this::getAuthRequest);
    }

    /**
     * 根据登录类型生成对应的 {@link AuthRequest}。
     *
     * @param source 登录类型
     * @return 认证请求 {@link AuthRequest} 或者 null (无法根据 source找到对应的配置信息)
     */
    public AuthRequest get(String source) {
        return getAuthRequest(source).orElse(null);
    }

    /**
     * 返回带有指定 state参数的授权url
     *
     * @param source 第三方登录的类别
     * @return 返回授权地址 或者 null (无法根据 source找到对应的配置信息)
     */
    public String getAuthorizeUrl(String source, String state) {
        return getAuthRequest(source)
                .map(authRequest -> authRequest.authorize(state))
                .orElse(null);
    }

    /**
     * 返回带有动态 state参数的授权url
     *
     * @param source 第三方登录的类别
     * @return 返回授权地址 或者 null (无法根据 source找到对应的配置信息)
     */
    public String getAuthorizeUrl(String source) {
        return getAuthorizeUrl(source, AuthStateUtils.createState());
    }

    /**
     * 返回当前 Oauth 列表
     *
     * @return Oauth 列表
     */
    public List<String> oauthList() {
        return getAuthConfigs()
                .filter(MapUtils::isNotEmpty)
                .map(Map::keySet)
                .map(ArrayList::new)
                .orElse(new ArrayList<>());
    }
}
