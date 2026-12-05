package org.dromara.anduin.definition;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * State缓存接口，方便用户扩展
 * </p>
 *
 * @author yangkai.shen
 * @since 1.10.0
 */
public interface AuthStateCache {
    /**
     * 存入缓存
     *
     * @param key   缓存key
     * @param value 缓存内容
     */
    void set(String key, String value);

    /**
     * 获取缓存内容
     *
     * @param key 缓存key
     * @return 缓存内容
     */
    String get(String key);

    /**
     * 是否存在key，如果对应key的value值已过期，也返回false
     *
     * @param key 缓存key
     * @return true：存在key，并且value没过期；false：key不存在或者已过期
     */
    default boolean containsKey(String key) {
        String value = get(key);
        return StringUtils.isNotBlank(value);
    }

    /**
     * 设置过期
     *
     * @param key 缓存 Key
     */
    void expire(String key);
}
