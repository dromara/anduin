package org.dromara.anduin.autoconfigure.properties;

import java.net.Proxy;

/**
 * <p>Description: Http 请求代理实体 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/12/24 17:24
 */
public class AnduinHttpProxy {
    /**
     * 请求代理类型。默认值：http
     */
    private Proxy.Type type = Proxy.Type.HTTP;

    /**
     * 代理主机名称。
     */
    private String hostname;

    /**
     * 代理主机端口
     */
    private int port;

    public Proxy.Type getType() {
        return type;
    }

    public void setType(Proxy.Type type) {
        this.type = type;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }
}
