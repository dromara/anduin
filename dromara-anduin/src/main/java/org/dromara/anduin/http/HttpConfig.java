package org.dromara.anduin.http;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;

import java.net.Proxy;

public class HttpConfig {
    /**
     * 超时时长，单位毫秒
     */
    private int timeout = 3000;

    /**
     * 代理配置
     */
    private Proxy proxy;

    public HttpConfig() {
    }

    public HttpConfig(int timeout, Proxy proxy) {
        this.timeout = timeout;
        this.proxy = proxy;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public Proxy getProxy() {
        return proxy;
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        HttpConfig that = (HttpConfig) o;
        return timeout == that.timeout && Objects.equal(proxy, that.proxy);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(timeout, proxy);
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
                .add("timeout", timeout)
                .add("proxy", proxy)
                .toString();
    }
}
