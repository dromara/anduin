package org.dromara.anduin.http;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;

import java.util.List;
import java.util.Map;

public class AdapterHttpResponse {
    private boolean success;
    private int code;
    private Map<String, List<String>> headers;
    private String body;
    private String error;

    public AdapterHttpResponse() {
    }

    public AdapterHttpResponse(boolean success, int code, Map<String, List<String>> headers, String body, String error) {
        this.success = success;
        this.code = code;
        this.headers = headers;
        this.body = body;
        this.error = error;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public Map<String, List<String>> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, List<String>> headers) {
        this.headers = headers;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AdapterHttpResponse that = (AdapterHttpResponse) o;
        return success == that.success && code == that.code;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(success, code);
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
                .add("success", success)
                .add("code", code)
                .add("body", body)
                .add("error", error)
                .toString();
    }
}
