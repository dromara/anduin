package org.dromara.anduin.domain;

import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.Strings;
import org.dromara.anduin.config.AuthExtendSource;
import org.dromara.anduin.definition.AuthSource;
import org.dromara.anduin.enums.AuthDefaultSource;
import org.dromara.anduin.utils.JsonUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class AuthUserInfoTest {

    @Test
    public void serialize() {

        AuthUserInfo user = AuthUserInfo.builder()
                .nickname("test")
                .build();
        String json = JsonUtils.toJson(user);

        Assertions.assertNotNull(json, "serialize AuthUserInfo to json fail");

        Map<String, Object> map = JsonUtils.toMap(json);
        Assertions.assertTrue(MapUtils.isNotEmpty(map) && map.containsKey("nickname") && Strings.CI.equals(String.valueOf(map.get("nickname")), "test"));
    }

    @Test
    public void deserialize() {
        AuthUserInfo user = AuthUserInfo.builder()
                .nickname("test")
                .build();
        String json = JsonUtils.toJson(user);

        AuthUserInfo deserializeUser = JsonUtils.toObject(json, AuthUserInfo.class);
        Assertions.assertEquals("test", deserializeUser.getNickname());
    }

    @Test
    public void source() {
        AuthSource source = AuthDefaultSource.HUAWEI;
        AuthUserInfo user = AuthUserInfo.builder()
                .source(source.toString())
                .build();
        Assertions.assertEquals("HUAWEI", user.getSource());

        source = AuthExtendSource.OTHER;
        user = AuthUserInfo.builder()
                .source(source.toString())
                .build();
        Assertions.assertEquals("OTHER", user.getSource());

        source = AuthDefaultSource.HUAWEI;
        Assertions.assertEquals(source, AuthDefaultSource.HUAWEI);

        source = AuthExtendSource.OTHER;
        Assertions.assertEquals(source, AuthExtendSource.OTHER);
    }

}
