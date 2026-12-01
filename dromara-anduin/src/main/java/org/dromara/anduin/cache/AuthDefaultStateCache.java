package org.dromara.anduin.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.dromara.anduin.definition.AuthStateCache;

import java.time.Duration;

/**
 * 默认的state缓存实现
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.10.0
 */
public class AuthDefaultStateCache implements AuthStateCache {

    private static final long DEFAULT_TIMEOUT = 5;

    private final Cache<String, String> cache;
    /**
     * 默认缓存过期时间：5分钟
     * 鉴于授权过程中，根据个人的操作习惯，或者授权平台的不同（google等），每个授权流程的耗时也有差异，不过单个授权流程一般不会太长
     */
    public long timeout;

    private volatile static AuthDefaultStateCache instance = null;

    /**
     * 为了方便单元测试类 <code>org.dromara.anduin.cache.AuthDefaultCacheIsolationTest</code> 使用。此处特别将 private 修改为 public。
     */
    public AuthDefaultStateCache() {
        this.cache = Caffeine.newBuilder()
                .maximumSize(10_000)
                .expireAfterWrite(Duration.ofMinutes(getTimeout()))
                .build();
    }

    public static AuthDefaultStateCache getInstance() {
        if (instance == null) {
            synchronized (AuthDefaultStateCache.class) {
                if (instance == null) {
                    instance = new AuthDefaultStateCache();
                }
            }
        }
        return instance;
    }

    private long getTimeout() {
        return timeout <= 0 ? DEFAULT_TIMEOUT : timeout;
    }

    public void setTimeout(long timeout) {
        this.timeout = timeout;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void set(String key, String value) {
        cache.put(key, value);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String get(String key) {
        return cache.getIfPresent(key);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void expire(String key) {
        cache.invalidate(key);
    }
}
