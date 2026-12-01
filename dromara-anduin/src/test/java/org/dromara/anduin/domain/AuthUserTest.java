package org.dromara.anduin.domain;

import org.dromara.anduin.config.AuthExtendSource;
import org.dromara.anduin.definition.AuthSource;
import org.dromara.anduin.enums.AuthDefaultSource;
import org.dromara.anduin.utils.JsonUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AuthUserTest {

    @Test
    public void serialize() {

        AuthUser user = AuthUser.builder()
                .nickname("test")
                .build();
        String json = JsonUtils.toJson(user);
        Assertions.assertEquals("{\"uuid\":null,\"username\":null,\"nickname\":\"test\",\"avatar\":null,\"blog\":null,\"company\":null,\"location\":null,\"email\":null,\"remark\":null,\"gender\":null,\"source\":null,\"token\":null,\"rawUserInfo\":null,\"snapshotUser\":false}", json);

    }

    @Test
    public void deserialize() {
        AuthUser user = AuthUser.builder()
                .nickname("test")
                .build();
        String json = JsonUtils.toJson(user);

        AuthUser deserializeUser = JsonUtils.toObject(json, AuthUser.class);
        Assertions.assertEquals("test", deserializeUser.getNickname());
    }

    @Test
    public void source() {
        AuthSource source = AuthDefaultSource.HUAWEI;
        AuthUser user = AuthUser.builder()
                .source(source.toString())
                .build();
        Assertions.assertEquals("HUAWEI", user.getSource());

        source = AuthExtendSource.OTHER;
        user = AuthUser.builder()
                .source(source.toString())
                .build();
        Assertions.assertEquals("OTHER", user.getSource());

        source = AuthDefaultSource.HUAWEI;
        Assertions.assertEquals(source, AuthDefaultSource.HUAWEI);

        source = AuthExtendSource.OTHER;
        Assertions.assertEquals(source, AuthExtendSource.OTHER);
    }

}
