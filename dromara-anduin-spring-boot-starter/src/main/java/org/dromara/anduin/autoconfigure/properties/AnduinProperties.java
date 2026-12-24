package org.dromara.anduin.autoconfigure.properties;

import org.dromara.anduin.config.AuthConfig;
import org.dromara.anduin.constant.AnduinConstant;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.Map;

/**
 * <p>Description: Anduin Starter 配置参数 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/12/24 15:37
 */
@ConfigurationProperties(prefix = AnduinConstant.PROPERTY_PREFIX__ANDUIN)
public class AnduinProperties {

    /**
     * Anduin 第三方系统登录配置信息
     */
    private Map<String, AuthConfig> configs;
    /**
     * 支付宝登录 PublicKey
     */
    private String alipayPublicKey;

    /**
     * Anduin 缓存配置
     */
    private Cache cache = new Cache();

    /**
     * Anduin 请求代理配置，可以根据不同的第三方系统配置不同的请求代理。
     */
    private Proxy proxy = new Proxy();

    public Map<String, AuthConfig> getConfigs() {
        return configs;
    }

    public void setConfigs(Map<String, AuthConfig> configs) {
        this.configs = configs;
    }

    public String getAlipayPublicKey() {
        return alipayPublicKey;
    }

    public void setAlipayPublicKey(String alipayPublicKey) {
        this.alipayPublicKey = alipayPublicKey;
    }

    public Cache getCache() {
        return cache;
    }

    public void setCache(Cache cache) {
        this.cache = cache;
    }

    public Proxy getProxy() {
        return proxy;
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public static class Cache {
        /**
         * 缓存的类型。默认使用 Anduin 内置 Caffeine 缓存。
         */
        private AnduinCacheType type = AnduinCacheType.DEFAULT;
        /**
         * 缓存前缀，目前只对 redis 缓存生效，默认 DROMARA:ANDUIN:STATE:
         */
        private String prefix = "DROMARA:ANDUIN:STATE:";
        /**
         * 超时时长，目前只对 redis 缓存生效，默认3分钟
         */
        private Duration timeout = Duration.ofMinutes(3);

        public AnduinCacheType getType() {
            return type;
        }

        public void setType(AnduinCacheType type) {
            this.type = type;
        }

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public Duration getTimeout() {
            return timeout;
        }

        public void setTimeout(Duration timeout) {
            this.timeout = timeout;
        }
    }

    public static class Proxy {
        /**
         * 代理超时统一设定。
         */
        private Duration timeout;
        /**
         * 代理配置。
         */
        private Map<String, AnduinHttpProxy> configs;

        public Duration getTimeout() {
            return timeout;
        }

        public void setTimeout(Duration timeout) {
            this.timeout = timeout;
        }

        public Map<String, AnduinHttpProxy> getConfigs() {
            return configs;
        }

        public void setConfigs(Map<String, AnduinHttpProxy> configs) {
            this.configs = configs;
        }
    }
}
