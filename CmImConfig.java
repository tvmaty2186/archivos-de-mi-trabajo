package com.crazymaple.im.config;

import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.do3;
import defpackage.dv9;
import defpackage.qub;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\"\u001a\u00020#2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'H\u0002J\u001a\u0010(\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010*\u001a\u00020+H\u0007J\u0012\u0010,\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0012\u0010.\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010/\u001a\u000200H\u0007J\b\u00101\u001a\u000200H\u0007J\b\u00102\u001a\u000200H\u0007J\u0018\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004H\u0002J\u0012\u00106\u001a\u0002002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u00107\u001a\u00020\u0004H\u0007J\b\u00108\u001a\u00020\u0004H\u0007J\b\u00109\u001a\u00020\u0004H\u0007J\u0012\u0010:\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010;\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010<\u001a\u00020\u0004H\u0007J\u0012\u0010=\u001a\u00020#2\b\u0010>\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010?\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010@\u001a\u00020#2\b\u0010A\u001a\u0004\u0018\u00010\u001fH\u0007J\u0012\u0010B\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010C\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R,\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00048\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/crazymaple/im/config/CmImConfig;", "", "()V", "ENV_DEBUG", "", "ENV_GRAY", "ENV_RELEASE", "accessToken", "apiVersion", "appId", "base64UrlChars", "", "channelId", "clientTraceId", "clientVersion", "defaultOpenApiBaseUrl", "deviceId", "value", "environment", "getEnvironment$annotations", "getEnvironment", "()Ljava/lang/String;", "setEnvironment", "(Ljava/lang/String;)V", "fcmToken", Keys.WebAuth.QUERY_LANGUAGE, "openApiBaseUrl", "platform", "pushApiBearerToken", "pushApiHmacSecret", "requestSigner", "Lcom/crazymaple/im/config/CmImRequestSigner;", "tokenUrl", "uid", "applyEnvironment", "", "applyEnvironmentUrls", "base64Url", "bytes", "", "buildPushApiBearerToken", "hmacSecret", "expUnix", "", "connectDataJson", "defaultTokenUrl", "escapeJson", "hasFcmToken", "", "hasPushApiBearerToken", "hasPushApiHmacSecret", "hmacSha256", "secret", "data", "isPlaceholder", "newClientTraceId", "newPushApiBearerToken", "newTraceparent", "normalizeEnvironment", "resolveDefaultOpenApiBaseUrl", "resolvePushApiBearerToken", "setBusinessBearerToken", "curAccessToken", "setPushApiHmacSecret", "setRequestSigner", "signer", "stripBearerPrefix", "userChannel", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImConfig {

    @NotNull
    public static final String ENV_DEBUG = "debug";

    @NotNull
    public static final String ENV_GRAY = "gray";

    @NotNull
    public static final String ENV_RELEASE = "release";

    @NotNull
    public static final CmImConfig INSTANCE;

    @NotNull
    public static String accessToken = null;

    @NotNull
    public static String apiVersion = null;

    @NotNull
    public static volatile String appId = null;

    @NotNull
    private static final char[] base64UrlChars;

    @NotNull
    public static String channelId = null;

    @NotNull
    public static String clientTraceId = null;

    @NotNull
    public static String clientVersion = null;

    @NotNull
    public static String defaultOpenApiBaseUrl = null;

    @NotNull
    public static String deviceId = null;

    @NotNull
    private static String environment = null;

    @NotNull
    public static final String fcmToken = "<fcm_token>";

    @NotNull
    public static String lang;

    @NotNull
    public static String openApiBaseUrl;

    @NotNull
    public static String platform;

    @NotNull
    public static String pushApiBearerToken;

    @NotNull
    public static String pushApiHmacSecret;

    @Nullable
    public static CmImRequestSigner requestSigner;

    @NotNull
    public static String tokenUrl;

    @NotNull
    public static volatile String uid;

    static {
        CmImConfig cmImConfig = new CmImConfig();
        INSTANCE = cmImConfig;
        environment = ENV_DEBUG;
        tokenUrl = cmImConfig.defaultTokenUrl(ENV_DEBUG);
        String strResolveDefaultOpenApiBaseUrl = cmImConfig.resolveDefaultOpenApiBaseUrl(ENV_DEBUG);
        defaultOpenApiBaseUrl = strResolveDefaultOpenApiBaseUrl;
        openApiBaseUrl = strResolveDefaultOpenApiBaseUrl;
        appId = "cm1009";
        uid = "";
        deviceId = "";
        platform = "Android";
        channelId = "";
        apiVersion = "1.0.0";
        clientVersion = "";
        lang = "en";
        clientTraceId = "";
        accessToken = "<biz_token>";
        pushApiHmacSecret = "a2e1rpFCh4U2xGgBVvCuKcrAD2eGXTc4";
        pushApiBearerToken = "<push_api_bearer_token>";
        base64UrlChars = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
    }

    private CmImConfig() {
    }

    public static final void applyEnvironment(@Nullable String environment2) {
        if (environment2 == null) {
            environment2 = ENV_DEBUG;
        }
        setEnvironment(environment2);
    }

    private final void applyEnvironmentUrls(String environment2) {
        tokenUrl = defaultTokenUrl(environment2);
        String strResolveDefaultOpenApiBaseUrl = resolveDefaultOpenApiBaseUrl(environment2);
        defaultOpenApiBaseUrl = strResolveDefaultOpenApiBaseUrl;
        openApiBaseUrl = strResolveDefaultOpenApiBaseUrl;
    }

    private final String base64Url(byte[] bytes) {
        StringBuilder sb = new StringBuilder(((bytes.length * 4) + 2) / 3);
        for (int i2 = 0; i2 < bytes.length; i2 += 3) {
            byte b = bytes[i2];
            int i3 = b & 255;
            int i4 = i2 + 1;
            int i5 = i4 < bytes.length ? bytes[i4] & 255 : 0;
            int i6 = i2 + 2;
            int i7 = i6 < bytes.length ? bytes[i6] & 255 : 0;
            char[] cArr = base64UrlChars;
            sb.append(cArr[i3 >>> 2]);
            sb.append(cArr[((b & 3) << 4) | (i5 >>> 4)]);
            if (i4 < bytes.length) {
                sb.append(cArr[((i5 & 15) << 2) | (i7 >>> 6)]);
            }
            if (i6 < bytes.length) {
                sb.append(cArr[i7 & 63]);
            }
        }
        return sb.toString();
    }

    @NotNull
    public static final String buildPushApiBearerToken(@Nullable String hmacSecret, long expUnix) throws Exception {
        StringBuilder sb = new StringBuilder("{\"app_id\":\"");
        CmImConfig cmImConfig = INSTANCE;
        qub.y(sb, cmImConfig.escapeJson(appId), "\",\"exp\":", expUnix);
        sb.append('}');
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes(charset);
        bytes.getClass();
        sb2.append(cmImConfig.base64Url(bytes));
        sb2.append('.');
        charset.getClass();
        byte[] bytes2 = string.getBytes(charset);
        bytes2.getClass();
        sb2.append(cmImConfig.base64Url(bytes2));
        String string2 = sb2.toString();
        if (hmacSecret == null) {
            hmacSecret = "";
        }
        byte[] bArrHmacSha256 = cmImConfig.hmacSha256(hmacSecret, string2);
        StringBuilder sbM = do3.m(string2, '.');
        sbM.append(cmImConfig.base64Url(bArrHmacSha256));
        return sbM.toString();
    }

    @NotNull
    public static final String connectDataJson(@Nullable String accessToken2) {
        return dv9.l(new StringBuilder("{\"token\":\""), INSTANCE.escapeJson(accessToken2), "\"}");
    }

    private final String defaultTokenUrl(String environment2) {
        return dv9.l(new StringBuilder(), resolveDefaultOpenApiBaseUrl(environment2), "/v1/auth/getToken");
    }

    private final String escapeJson(String value) {
        return value == null ? "" : d.u(d.u(value, "\\", "\\\\", false), "\"", "\\\"", false);
    }

    @NotNull
    public static final String getEnvironment() {
        return environment;
    }

    public static final boolean hasFcmToken() {
        return !INSTANCE.isPlaceholder(fcmToken);
    }

    public static final boolean hasPushApiBearerToken() {
        return !INSTANCE.isPlaceholder(pushApiBearerToken);
    }

    public static final boolean hasPushApiHmacSecret() {
        return !INSTANCE.isPlaceholder(pushApiHmacSecret);
    }

    private final byte[] hmacSha256(String secret, String data) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = secret.getBytes(charset);
        bytes.getClass();
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        charset.getClass();
        byte[] bytes2 = data.getBytes(charset);
        bytes2.getClass();
        byte[] bArrDoFinal = mac.doFinal(bytes2);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    private final boolean isPlaceholder(String value) {
        if (value == null || value.length() == 0) {
            return true;
        }
        return d.y(value, "<", false) && d.o(value, ">", false);
    }

    @NotNull
    public static final String newClientTraceId() {
        int iNextInt = new Random().nextInt(9000) + 1000;
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        sb.append(iNextInt);
        return sb.toString();
    }

    @NotNull
    public static final String newPushApiBearerToken() throws Exception {
        return buildPushApiBearerToken(pushApiHmacSecret, (System.currentTimeMillis() / 1000) + 3600);
    }

    @NotNull
    public static final String newTraceparent() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        String strU = d.u(string, "-", "", false);
        String string2 = UUID.randomUUID().toString();
        string2.getClass();
        return "00-" + strU + '-' + d.u(string2, "-", "", false).substring(0, 16) + "-01";
    }

    private final String normalizeEnvironment(String environment2) {
        String lowerCase;
        String string;
        if (environment2 == null || (string = StringsKt.x0(environment2).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (Intrinsics.b(lowerCase, ENV_GRAY)) {
            return ENV_GRAY;
        }
        return Intrinsics.b(lowerCase, "release") ? "release" : ENV_DEBUG;
    }

    private final String resolveDefaultOpenApiBaseUrl(String environment2) {
        String strNormalizeEnvironment = normalizeEnvironment(environment2);
        if (Intrinsics.b(strNormalizeEnvironment, ENV_GRAY)) {
            return "https://gray-im-openapi.crazymaplestudios.com";
        }
        return Intrinsics.b(strNormalizeEnvironment, "release") ? "https://im-openapi.crazymaplestudios.com" : "http://test-cm-im-openapi.stardustworld.cn";
    }

    @NotNull
    public static final String resolvePushApiBearerToken() throws Exception {
        return hasPushApiBearerToken() ? INSTANCE.stripBearerPrefix(pushApiBearerToken) : newPushApiBearerToken();
    }

    public static final void setBusinessBearerToken(@Nullable String curAccessToken) {
        if (curAccessToken == null) {
            curAccessToken = "";
        }
        accessToken = curAccessToken;
    }

    public static final void setEnvironment(@NotNull String str) {
        str.getClass();
        CmImConfig cmImConfig = INSTANCE;
        String strNormalizeEnvironment = cmImConfig.normalizeEnvironment(str);
        environment = strNormalizeEnvironment;
        cmImConfig.applyEnvironmentUrls(strNormalizeEnvironment);
    }

    public static final void setPushApiHmacSecret(@Nullable String secret) {
        if (secret == null) {
            secret = "";
        }
        pushApiHmacSecret = secret;
    }

    public static final void setRequestSigner(@Nullable CmImRequestSigner signer) {
        requestSigner = signer;
    }

    private final String stripBearerPrefix(String value) {
        if (value == null) {
            return "";
        }
        int length = value.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.c(value.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        String string = value.subSequence(i2, length + 1).toString();
        if (!d.s(string, 0, "Bearer ", 0, 7, true)) {
            return string;
        }
        String strSubstring = string.substring(7);
        int length2 = strSubstring.length() - 1;
        int i3 = 0;
        boolean z3 = false;
        while (i3 <= length2) {
            boolean z4 = Intrinsics.c(strSubstring.charAt(!z3 ? i3 : length2), 32) <= 0;
            if (z3) {
                if (!z4) {
                    break;
                }
                length2--;
            } else if (z4) {
                i3++;
            } else {
                z3 = true;
            }
        }
        return strSubstring.subSequence(i3, length2 + 1).toString();
    }

    @NotNull
    public static final String userChannel() {
        return "cmim:user:" + appId + ':' + uid;
    }

    public static /* synthetic */ void getEnvironment$annotations() {
    }
}
