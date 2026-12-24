package org.dromara.anduin.autoconfigure.cache;

import org.dromara.anduin.definition.AuthStateCache;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Duration;

/**
 * <p>Description: 基于 Redis 的 State Cache 默认实现 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/12/24 21:31
 */
public class RedisStateCache implements AuthStateCache {

    private final StringRedisTemplate stringRedisTemplate;
    private final String prefix;
    private final Duration timeout;

    public RedisStateCache(StringRedisTemplate stringRedisTemplate, String prefix, Duration timeout) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.prefix = prefix;
        this.timeout = timeout;
    }

    private String createKey(String key) {
        return prefix + key;
    }

    @Override
    public void set(String key, String value, Duration timeout) {
        stringRedisTemplate.opsForValue().set(createKey(key), value, timeout);
    }

    @Override
    public void set(String key, String value) {
        this.set(key, value, timeout);
    }

    @Override
    public String get(String key) {
        return stringRedisTemplate.opsForValue().get(createKey(key));
    }

    @Override
    public void expire(String key) {
        stringRedisTemplate.delete(createKey(key));
    }

    @Override
    public boolean containsKey(String key) {
        return stringRedisTemplate.hasKey(createKey(key));
    }
}
