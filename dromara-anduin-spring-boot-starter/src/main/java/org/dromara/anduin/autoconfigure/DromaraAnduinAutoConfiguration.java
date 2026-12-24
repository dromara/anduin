package org.dromara.anduin.autoconfigure;

import org.dromara.anduin.autoconfigure.cache.RedisStateCache;
import org.dromara.anduin.autoconfigure.properties.AnduinProperties;
import org.dromara.anduin.cache.AuthDefaultStateCache;
import org.dromara.anduin.constant.AnduinConstant;
import org.dromara.anduin.definition.AuthStateCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * <p>Description: Anduin Starter 自动配置 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/12/24 15:35
 */
@AutoConfiguration
@ConditionalOnProperty(prefix = AnduinConstant.PROPERTY_PREFIX__ANDUIN, name = "configs")
@EnableConfigurationProperties(AnduinProperties.class)
public class DromaraAnduinAutoConfiguration {

    private static final Logger log = LoggerFactory.getLogger(DromaraAnduinAutoConfiguration.class);

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(StringRedisTemplate.class)
    @ConditionalOnProperty(prefix = AnduinConstant.PROPERTY_PREFIX__ANDUIN_CACHE, name = "type", havingValue = "redis")
    static class RedisStateCacheConfiguration {

        @Bean
        public AuthStateCache authStateCache(StringRedisTemplate stringRedisTemplate, AnduinProperties anduinProperties) {
            RedisStateCache cache = new RedisStateCache(stringRedisTemplate, anduinProperties.getCache().getPrefix(), anduinProperties.getCache().getTimeout());
            log.debug("[Dromara] |- Using anduin REDIS AuthStateCache.");
            return cache;
        }
    }

    @Bean
    @ConditionalOnMissingBean(AuthStateCache.class)
    public AuthStateCache authStateCache() {
        AuthDefaultStateCache cache = new AuthDefaultStateCache();
        log.debug("[Dromara] |- Using anduin DEFAULT AuthStateCache.");
        return cache;
    }

    @Bean
    public AnduinRequestFactory authRequestFactory(AnduinProperties anduinProperties, AuthStateCache authStateCache) {
        AnduinRequestFactory factory = new AnduinRequestFactory(anduinProperties, authStateCache);
        log.debug("[Dromara] |- Bean [Auth Request Factory] Configure.");
        return factory;
    }
}
