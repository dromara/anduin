package org.dromara.anduin.http;

import java.util.HashMap;
import java.util.Map;

public class HttpHeader {
    Map<String, String> headers;

    public HttpHeader() {
        this.headers = new HashMap<>(10);
    }

    public HttpHeader(Map<String, String> headers) {
        this.headers = headers;
    }

    public HttpHeader add(String key, String value) {
        this.headers.put(key, value);
        return this;
    }

    public HttpHeader addAll(Map<String, String> headers) {
        this.headers.putAll(headers);
        return this;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }
}
