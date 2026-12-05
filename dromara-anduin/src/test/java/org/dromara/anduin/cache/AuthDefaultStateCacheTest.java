package org.dromara.anduin.cache;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

public class AuthDefaultStateCacheTest {

    @Test
    public void cache1() throws InterruptedException {
        AuthDefaultStateCache.getInstance().set("key", "value");
        Assertions.assertEquals("value", AuthDefaultStateCache.getInstance().get("key"));

        TimeUnit.MILLISECONDS.sleep(4);
        Assertions.assertEquals("value", AuthDefaultStateCache.getInstance().get("key"));
    }

    @Test
    public void cache2() throws InterruptedException {
        AuthDefaultStateCache.getInstance().set("key", "value");
        Assertions.assertEquals("value", AuthDefaultStateCache.getInstance().get("key"));

        // 没过期
        Assertions.assertEquals("value", AuthDefaultStateCache.getInstance().get("key"));

        AuthDefaultStateCache.getInstance().expire("key");
        // 过期
        Assertions.assertNull(AuthDefaultStateCache.getInstance().get("key"));
    }
}
