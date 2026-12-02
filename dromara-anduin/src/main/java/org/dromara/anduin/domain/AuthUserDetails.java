package org.dromara.anduin.domain;

import org.dromara.anduin.enums.AuthUserGender;
import tools.jackson.databind.JsonNode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 授权成功后的用户信息，根据授权平台的不同，获取的数据完整性也不同
 *
 * @author yadong.zhang (yadong.zhang0415(a)gmail.com)
 * @since 1.8
 */
public class AuthUserDetails implements Serializable {

    @Serial
    private static final long serialVersionUID = -2874839945348913098L;
    /**
     * 用户第三方系统的唯一id。在调用方集成该组件时，可以用uuid + source唯一确定一个用户
     *
     * @since 1.3.3
     */
    private String uuid;
    /**
     * 用户名
     */
    private String username;
    /**
     * 用户昵称
     */
    private String nickname;
    /**
     * 用户头像
     */
    private String avatar;
    /**
     * 用户网址
     */
    private String blog;
    /**
     * 所在公司
     */
    private String company;
    /**
     * 位置
     */
    private String location;
    /**
     * 用户邮箱
     */
    private String email;
    /**
     * 用户备注（各平台中的用户个人介绍）
     */
    private String remark;
    /**
     * 性别
     */
    private AuthUserGender gender;
    /**
     * 用户来源
     */
    private String source;
    /**
     * 用户授权的token信息
     */
    private AuthToken token;
    /**
     * 第三方平台返回的原始用户信息
     */
    private JsonNode rawUserDetails;

    /**
     * 微信公众号 - 网页授权的登录时可用
     * <p>
     * 微信针对网页授权登录，增加了一个快照页的逻辑，快照页获取到的微信用户的 uid oid 和头像昵称都是虚拟的信息
     */
    private boolean snapshotUser;

    public AuthUserDetails() {
    }

    public String getUuid() {
        return uuid;
    }

    private void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getUsername() {
        return username;
    }

    private void setUsername(String username) {
        this.username = username;
    }

    public String getNickname() {
        return nickname;
    }

    private void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatar() {
        return avatar;
    }

    private void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getBlog() {
        return blog;
    }

    private void setBlog(String blog) {
        this.blog = blog;
    }

    public String getCompany() {
        return company;
    }

    private void setCompany(String company) {
        this.company = company;
    }

    public String getLocation() {
        return location;
    }

    private void setLocation(String location) {
        this.location = location;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRemark() {
        return remark;
    }

    private void setRemark(String remark) {
        this.remark = remark;
    }

    public AuthUserGender getGender() {
        return gender;
    }

    private void setGender(AuthUserGender gender) {
        this.gender = gender;
    }

    public String getSource() {
        return source;
    }

    private void setSource(String source) {
        this.source = source;
    }

    public AuthToken getToken() {
        return token;
    }

    private void setToken(AuthToken token) {
        this.token = token;
    }

    public JsonNode getRawUserDetails() {
        return rawUserDetails;
    }

    private void setRawUserDetails(JsonNode rawUserDetails) {
        this.rawUserDetails = rawUserDetails;
    }

    public boolean isSnapshotUser() {
        return snapshotUser;
    }

    private void setSnapshotUser(boolean snapshotUser) {
        this.snapshotUser = snapshotUser;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String uuid;
        private String username;
        private String nickname;
        private String avatar;
        private String blog;
        private String company;
        private String location;
        private String email;
        private String remark;
        private AuthUserGender gender;
        private String source;
        private AuthToken token;
        private JsonNode rawUserDetails;
        private boolean snapshotUser;

        protected Builder() {

        }

        public Builder uuid(String uuid) {
            this.uuid = uuid;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder nickname(String nickname) {
            this.nickname = nickname;
            return this;
        }

        public Builder avatar(String avatar) {
            this.avatar = avatar;
            return this;
        }

        public Builder blog(String blog) {
            this.blog = blog;
            return this;
        }

        public Builder company(String company) {
            this.company = company;
            return this;
        }

        public Builder location(String location) {
            this.location = location;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        public Builder gender(AuthUserGender gender) {
            this.gender = gender;
            return this;
        }

        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public Builder token(AuthToken token) {
            this.token = token;
            return this;
        }

        public Builder rawUserDetails(JsonNode rawUserDetails) {
            this.rawUserDetails = rawUserDetails;
            return this;
        }

        public Builder snapshotUser(boolean snapshotUser) {
            this.snapshotUser = snapshotUser;
            return this;
        }

        public AuthUserDetails build() {
            AuthUserDetails domain = new AuthUserDetails();
            domain.setUuid(this.uuid);
            domain.setUsername(this.username);
            domain.setNickname(this.nickname);
            domain.setAvatar(this.avatar);
            domain.setBlog(this.blog);
            domain.setCompany(this.company);
            domain.setLocation(this.location);
            domain.setEmail(this.email);
            domain.setRemark(this.remark);
            domain.setGender(this.gender);
            domain.setSource(this.source);
            domain.setToken(this.token);
            domain.setRawUserDetails(this.rawUserDetails);
            domain.setSnapshotUser(snapshotUser);
            return domain;
        }
    }
}
