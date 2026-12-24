<p align="center">

</p>
<p align="center">
	<strong>Social Login, so easy.</strong>
</p>
<p align="center">
	<a target="_blank" href="https://search.maven.org/search?q=dromara-anduin">
		<img src="https://img.shields.io/github/v/release/dromara/anduin?style=flat-square" ></img>
	</a>
	<a target="_blank" href="https://www.oracle.com/technetwork/java/javase/downloads/index.html">
		<img src="https://img.shields.io/badge/JDK-17+-green.svg" ></img>
	</a>
</p>

-------------------------------------------------------------------------------

`Dromara Anduin`, as you see, It is just a Java library of third-party authorized login, It's smaller and easier to use.
Anduin is the best third-party login tool written in JAVA.

Anduin is an open-source project maintained by the Dromara community, based on `yadong.zhang/JustAuth v1.16.7`, and
released under the MIT License.

## Features

1. **Multiple platform**: Has integrated more than a dozen third-party platforms.
   ([plan](https://gitee.com/dromara/anduin/issues))
2. **Minimalist**: The minimalist design is very simple to use.

## 1. Quick start

### JDK Minimum version >= 17

### Add maven dependency

- Add Anduin dependency

These artifacts are available from Maven Central:

```xml
<dependency>
    <groupId>org.dromara.anduin</groupId>
    <artifactId>dromara-anduin</artifactId>
    <version>{latest-version}</version>
</dependency>
```

## 2. Using Anduin API

### Simple

```java
//1. Create authorization request
AuthRequest authRequest = new AuthGiteeRequest(AuthConfig.builder()
                .clientId("clientId")
                .clientSecret("clientSecret")
                .redirectUri("redirectUri")
                .build());

//2. Generate authorization page url
//   AuthStateUtils.createState()//create state
//   authRequest.authorize(AuthStateUtils.createState())
authRequest.

authorize("your state");

//3. Get token and userinfo
AuthCallback callback = AuthCallback.builder()
        .code("code")
        .state("state")
        .build();
authRequest.

login(callback);
```

### Builder 1. Use unchanging `AuthConfig`

```java
// Create authorization request
AuthRequest authRequest = AuthRequestBuilder.builder()
                .source("github")
                .authConfig(AuthConfig.builder()
                        .clientId("clientId")
                        .clientSecret("clientSecret")
                        .redirectUri("redirectUri")
                        .build())
                .build();
```

#### Builder 2. Use dynamic `AuthConfig`

```java
// Create authorization request
AuthRequest authRequest = AuthRequestBuilder.builder()
                .source("gitee")
                .authConfig((source) -> {
                    // Use source to dynamically get AuthConfig
                    // Here you can flexibly take the configuration from sql or take the configuration from the configuration file
                    return AuthConfig.builder()
                            .clientId("clientId")
                            .clientSecret("clientSecret")
                            .redirectUri("redirectUri")
                            .build();
                })
                .build();
```

### Builder 3. Support custom platform

```java
AuthRequest authRequest = AuthRequestBuilder.builder()
        // Key point: configure the custom implementation of AuthSource
        .extendSource(AuthExtendSource.values())
        // Enum name in AuthExtendSource
        .source("other")
        // ... Do other things
        .build();
```

## 3. Unified AuthClient Facade

`AuthClient` requires no Spring dependency. Configure it once and reuse it for authorization and callbacks. Spring
applications can register it as a bean themselves.

```java
import java.util.Map;

Map<String, AuthConfig> configs = Map.of("gitee", AuthConfig.builder()
        .clientId("clientId")
        .clientSecret("clientSecret")
        .redirectUri("https://example.com/oauth/callback")
        .build());

AuthClient client = new AuthClient(configs);
// For clustered deployments, supply a shared AuthStateCache implementation:
// AuthClient client = new AuthClient(configs, sharedStateCache);

// Authorization endpoint: redirect the browser to this URL
String url = client.authorize("gitee", AuthStateUtils.createState());

// Callback endpoint: use the actual code and state returned by the provider
AuthResponse<AuthUser> response = client.login("gitee", code, state);
if(!response.

ok()){
        throw new

IllegalStateException(response.getMsg());
        }
AuthUser authUserInfo = response.getData();
// Look up the local account binding using authUserInfo.getSource() and authUserInfo.getUuid(),
// validate the local account, then create an application session or issue a token.
```

- For provider-specific callbacks, bind all fields to `AuthCallback` and call `client.login(source, callback)`. Preserve
  fields such as Twitter's `oauth_token` / `oauth_verifier` and Apple's `user`. The code/state overload is only for
  ordinary authorization-code callbacks.
- Use `client.getAuthRequest(source)` for underlying refresh, revoke, and other operations. Each operation creates a
  fresh request rather than caching request objects.
- The default state cache is the SDK's in-process cache. Clustered deployments must supply a shared cache through the
  two-argument constructor, used by both authorization and callbacks. The facade does not disable or override existing
  state-validation settings.
- The facade supports SDK built-in platforms only; custom platforms require a request implementation and the underlying
  `AuthRequestBuilder` extension API. Platform names are case-insensitive and follow `AuthRequestBuilder`; no RuoYi
  aliases are added. Configuration keys differing only in case are rejected.
- Building a client snapshots the map structure, not the mutable `AuthConfig` values. Do not mutate configuration
  objects concurrently; create a new client when changing configuration.
- Third-party authentication does not complete local application login. Account bindings, account status checks, and
  sessions remain application responsibilities. Existing Builder and direct `AuthRequest` usage remain unchanged.

## 4. Using Spring Boot Starter

Provides `dromara-anduin-spring-boot-starter` for convenient integration.

### 4.1 Basic Configuration

- Add the dependency

```xml
<dependency>
  <groupId>org.dromara.anduin</groupId>
  <artifactId>dromara-anduin-spring-boot-starter</artifactId>
  <version>${latest-version}</version>
</dependency>
```

- Add configuration. Add the configuration information in `application.yml`.

Note:

- The configuration under the `dromara.anduin.configs` node should be selected according to the actual project situation; unnecessary items can be deleted.
- If using QQ login and you need to obtain `unionId`, you must provide the `union-id` configuration and set it to `true`.
- If using Alipay login, `alipay-public-key` is required.
- If using Stack Overflow login, `stack-overflow-key` is required.
- If using WeChat Enterprise login, `agent-id` is required.
- If using CODING login, `coding-group-name` is required.

```yaml
dromara:
  anduin:
    configs:
      QQ:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/qq/callback
        union-id: false
      WEIBO:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/weibo/callback
      GITEE:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/gitee/callback
      DINGTALK:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/dingtalk/callback
      BAIDU:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/baidu/callback
      CSDN:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/csdn/callback
      CODING:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/coding/callback
        domain-prefix: xx
      OSCHINA:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/oschina/callback
      ALIPAY:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/alipay/callback
        alipay-public-key: MIIB**************DAQAB
      WECHAT_OPEN:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/wechat_open/callback
      WECHAT_MP:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/wechat_mp/callback
      WECHAT_ENTERPRISE:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/wechat_enterprise/callback
        agent-id: 1000002
      TAOBAO:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/taobao/callback
      GOOGLE:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/google/callback
      FACEBOOK:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/facebook/callback
      DOUYIN:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/douyin/callback
      LINKEDIN:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/linkedin/callback
      MICROSOFT:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/microsoft/callback
      MI:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/mi/callback
      TOUTIAO:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/toutiao/callback
      TEAMBITION:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/teambition/callback
      RENREN:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/renren/callback
      PINTEREST:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/pinterest/callback
      STACK_OVERFLOW:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/stack_overflow/callback
        stack-overflow-key: asd*********asd
      HUAWEI:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/huawei/callback
      KUJIALE:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/kujiale/callback
      GITLAB:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/gitlab/callback
      MEITUAN:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/meituan/callback
      ELEME:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/eleme/callback
      TWITTER:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/twitter/callback
      XMLY:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/xmly/callback
        # Device unique identifier ID
        device-id: xxxxxxxxxxxxxx
        # Client OS type: 1-iOS, 2-Android, 3-Web
        client-os-type: 3
        # Client package name; required if clientOsType is 1 or 2. For Android clients, it is the package name; for iOS clients, it is the Bundle ID
        #pack-id: xxxx
      FEISHU:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/feishu/callback
      JD:
        client-id: 10**********6
        client-secret: 1f7d08**********5b7**********29e
        redirect-uri: http://oauth.xkcoding.com/demo/oauth/jd/callback
```

### 4.2 Using AuthRequestFactory

```java
@RestController
@RequestMapping("/oauth")
public class TestController {
    private final AuthRequestFactory factory;
    
    public TestController(AuthRequestFactory factory) {
        this.factory = factory;
    }
    
    @RequestMapping("/{type}/callback")
    public AuthResponse login(@PathVariable String type, AuthCallback callback) {
        AuthRequest authRequest = factory.get(type);
        AuthResponse response = authRequest.login(callback);
        log.info("【response】= {}", JSONUtil.toJsonStr(response));
        return response;
    }

}
```

### 43 Cache Configuration

The starter includes two built-in cache implementations: one is the default implementation based on Caffeine, and the other is a Redis-based cache implementation. Of course, you can customize your own cache implementation.

#### 4.3.1 Default Cache Implementation

The following content is a configuration example. The default cache requires no manual configuration. As long as `dromara.anduin.configs:` is configured as shown above, it will be injected automatically.

```yaml
dromara:
  anduin:
    cache:
      type: default 
```

#### 4.3.2 Redis Cache Implementation

1. Add Redis-related dependencies

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
```

2. Configure the following content in the configuration file

```yaml
dromara:
  anduin:
    cache:
      type: redis
      # Cache prefix; currently effective only for Redis cache. Default: DROMARA:ANDUIN:STATE::
      prefix: ''
      # Timeout duration; currently effective only for Redis cache. Default: 3 minutes
      timeout: 1h
spring:
  data:
    redis:
      # Redis has 16 databases by default; configure the specific database to use here
      # database: 0
      host: localhost
      password:
      port: 6379
      # Connection timeout (Duration format)
      timeout: 3000ms
      lettuce:
        pool:
          enabled: true
          # Maximum active connections (dynamically adjusted based on load). Formula: max-active = (average QPS × average latency (seconds)) / number of available instances + buffer value
          max-active: 64
          # Maximum idle connections (recommended: 50-75% of max-active). Enough to cover traffic troughs and avoid frequent connection creation
          max-idle: 32
          # Minimum idle connections (keep warm connections). Keep warm connections to handle traffic spikes
          min-idle: 8
          # Short wait to avoid thread blocking; fail fast on timeout
          max-wait: 5000ms
          # Idle connection check interval
          time-between-eviction-runs: 30s
        shutdown-timeout: 200ms
```

## Capabilities, Dependencies, And Deployment

- [Full built-in capability table and integration guide](docs/integration.md): authorize/login/refresh/revoke
  implementations for every built-in key, inherited method tracing, special configuration, and source support versus
  offline tests versus real-provider verification.
- Commons Lang, Commons Collections, Guava, Jackson 3, and Caffeine are transitive core dependencies. Alipay SDK and
  Apple's JJWT/Bouncy Castle dependencies are provider-specific and must be declared explicitly by consumers; the guide
  includes Maven XML and current versions.
- The default shared in-process state cache expires entries **5 minutes after write**; it is not shared across nodes.
  Clustered deployments must inject an `AuthStateCache` implementation through the two-argument constructor. The guide
  includes framework-neutral Redis pseudocode, TTL and logging constraints, and the existing non-atomic state-validation
  semantics.
- Review current AFDIAN mapping, QQ mini-program Builder entry, and Apple configuration-lifecycle limitations before
  use. An implemented method is not proof of successful real-provider integration.

## Contributions

1. Fork this project to your repository
2. Clone the project after fork.
3. Modify the code (either to fix issue, or to add new features)
4. Commit and push code to a remote repository
5. Create a new PR (pull request), and select `dev` branch
6. Waiting for author to merge

I look forward to your joining us.

## Change Logs

[CHANGELOGS](https://gitee.com/dromara/anduin/blob/master/CHANGELOGS.md)

## References

- [The OAuth 2.0 Authorization Framework](https://tools.ietf.org/html/rfc6749)
- [OAuth 2.0](https://oauth.net/2/)
