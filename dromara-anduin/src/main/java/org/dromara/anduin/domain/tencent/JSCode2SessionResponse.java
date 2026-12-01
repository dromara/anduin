package org.dromara.anduin.domain.tencent;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import org.dromara.anduin.constant.Keys;
import org.dromara.anduin.request.AuthQQMiniProgramRequest;

import java.io.Serializable;

/**
 * <p>Description: {@link AuthQQMiniProgramRequest} 和 {@link JSCode2SessionResponse} 中的共用实体 </p>
 *
 * @author : gengwei.zheng
 * @date : 2026/11/28 17:23
 */
public class JSCode2SessionResponse implements Serializable {

    @JsonProperty(Keys.RESPONSE_FIELDS.ERRCODE)
    private int errorCode;
    @JsonProperty(Keys.RESPONSE_FIELDS.ERRMSG)
    private String errorMsg;
    @JsonProperty("session_key")
    private String sessionKey;
    private String openid;
    @JsonProperty(Keys.USERINFO.UNIONID)
    private String unionId;

    public JSCode2SessionResponse() {
    }

    public JSCode2SessionResponse(int errorCode, String errorMsg, String sessionKey, String openid, String unionId) {
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
        this.sessionKey = sessionKey;
        this.openid = openid;
        this.unionId = unionId;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getUnionId() {
        return unionId;
    }

    public void setUnionId(String unionId) {
        this.unionId = unionId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JSCode2SessionResponse that = (JSCode2SessionResponse) o;
        return Objects.equal(sessionKey, that.sessionKey) && Objects.equal(openid, that.openid) && Objects.equal(unionId, that.unionId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sessionKey, openid, unionId);
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
                .add("errorCode", errorCode)
                .add("errorMsg", errorMsg)
                .add("sessionKey", sessionKey)
                .add("openid", openid)
                .add("unionId", unionId)
                .toString();
    }
}
