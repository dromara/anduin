package org.dromara.anduin.autoconfigure.properties;

/**
 * <p>Description: 缓存类型枚举定义 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/12/24 21:14
 */
public enum AnduinCacheType {
    /**
     * Anduin 内置 Cache。(Caffeine)
     */
    DEFAULT,
    /**
     * Anduin 内置 Redis Cache。
     */
    REDIS,
    /**
     * 自定义 Cache
     */
    CUSTOM;
}
