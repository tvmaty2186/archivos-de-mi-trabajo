package com.crazymaple.im.client;

import android.os.SystemClock;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.im.token.CmImTokens;
import com.facebook.AccessToken;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cg6;
import defpackage.dv9;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.id7;
import defpackage.ij6;
import defpackage.iy0;
import defpackage.jd7;
import defpackage.kx8;
import defpackage.lx3;
import defpackage.mu8;
import defpackage.n35;
import defpackage.ou8;
import defpackage.qs0;
import defpackage.r35;
import defpackage.su8;
import defpackage.tu8;
import defpackage.um4;
import defpackage.vm4;
import defpackage.xz8;
import defpackage.zg0;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\b¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\b¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\b¢\u0006\u0004\b\u001e\u0010\u0016¨\u0006!"}, d2 = {"Lcom/crazymaple/im/client/CmImApiClient;", "", "Lkotlin/Function0;", "", "elapsedRealtimeNanos", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "()V", "Lcom/crazymaple/im/client/CmImApiClient$ApiCallback;", "Lcom/crazymaple/im/token/CmImTokens;", "callback", "", "requestUserToken", "(Lcom/crazymaple/im/client/CmImApiClient$ApiCallback;)V", "", "sessionToken", "refreshToken", "(Ljava/lang/String;Lcom/crazymaple/im/client/CmImApiClient$ApiCallback;)V", "businessBearerToken", "fcmToken", "", "registerDevice", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/client/CmImApiClient$ApiCallback;)V", "accessToken", "eventType", "msgId", "", "reportEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/client/CmImApiClient$ApiCallback;)V", "message", "pushUser", "Companion", "ApiCallback", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImApiClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final cg6 c;
    public static final Pattern d;
    public static final Pattern e;
    public final Function0 a;
    public final jd7 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/crazymaple/im/client/CmImApiClient$ApiCallback;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "onError", "", "error", "", "onSuccess", "value", "(Ljava/lang/Object;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface ApiCallback<T> {
        void onError(@Nullable Throwable error);

        void onSuccess(@Nullable T value);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/crazymaple/im/client/CmImApiClient$Companion;", "", "", CampaignEx.JSON_KEY_ST_TS, "", "", "tokenCommonParams", "(J)Ljava/util/Map;", TJAdUnitConstants.String.BEACON_PARAMS, "tokenRequestHeaders", "(Ljava/util/Map;)Ljava/util/Map;", "baseUrl", "Lvm4;", "tokenUrl", "(Ljava/lang/String;)Lvm4;", "message", "buildPushUserBody", "(Ljava/lang/String;)Ljava/lang/String;", "bearerToken", TtmlNode.TAG_BODY, "buildPushUserLog", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcg6;", "JSON", "Lcg6;", "Ljava/util/regex/Pattern;", "NUMBER_FIELD_PATTERN", "Ljava/util/regex/Pattern;", "STRING_FIELD_PATTERN", "TOKEN_LOG_TAG", "Ljava/lang/String;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final String access$escapeJson(Companion companion, String str) {
            companion.getClass();
            return str == null ? "" : kotlin.text.d.u(kotlin.text.d.u(str, "\\", "\\\\", false), "\"", "\\\"", false);
        }

        public static final long access$extractLongField(Companion companion, String str, String str2, long j) {
            String strGroup;
            companion.getClass();
            String strPattern = CmImApiClient.e.pattern();
            strPattern.getClass();
            Matcher matcher = Pattern.compile(String.format(strPattern, Arrays.copyOf(new Object[]{Pattern.quote(str2)}, 1))).matcher(str);
            return (!matcher.find() || (strGroup = matcher.group(1)) == null) ? j : Long.parseLong(strGroup);
        }

        public static final String access$extractStringField(Companion companion, String str, String str2, String str3) {
            String strGroup;
            companion.getClass();
            String strPattern = CmImApiClient.d.pattern();
            strPattern.getClass();
            Matcher matcher = Pattern.compile(String.format(strPattern, Arrays.copyOf(new Object[]{Pattern.quote(str2)}, 1))).matcher(str);
            return (!matcher.find() || (strGroup = matcher.group(1)) == null) ? str3 : strGroup;
        }

        @NotNull
        public final String buildPushUserBody(@Nullable String message) {
            StringBuilder sb = new StringBuilder("{\"uid\":\"");
            sb.append(CmImConfig.uid);
            sb.append("\",\"data\":{\"msg\":\"");
            return dv9.l(sb, message == null ? "" : kotlin.text.d.u(kotlin.text.d.u(message, "\\", "\\\\", false), "\"", "\\\"", false), "\"}}");
        }

        @NotNull
        public final String buildPushUserLog(@Nullable String bearerToken, @Nullable String body) {
            String str;
            StringBuilder sb = new StringBuilder("push user request url=");
            sb.append(CmImConfig.defaultOpenApiBaseUrl);
            sb.append("/v1/push/user, bearer=");
            if (bearerToken == null || bearerToken.length() <= 12) {
                str = "<empty>";
            } else {
                str = bearerToken.substring(0, 6) + "..." + bearerToken.substring(bearerToken.length() - 6);
            }
            return ij6.q(sb, str, ", body=", body);
        }

        @NotNull
        public final Map<String, String> tokenCommonParams(long ts) {
            Pair pair = new Pair("appId", CmImConfig.appId);
            Pair pair2 = new Pair("uid", CmImConfig.uid);
            Pair pair3 = new Pair("channelId", CmImConfig.channelId);
            Pair pair4 = new Pair(CampaignEx.JSON_KEY_ST_TS, String.valueOf(ts));
            Pair pair5 = new Pair("apiVersion", CmImConfig.apiVersion);
            Pair pair6 = new Pair("devId", CmImConfig.deviceId);
            Pair pair7 = new Pair("clientVer", CmImConfig.clientVersion);
            String strNewClientTraceId = CmImConfig.clientTraceId;
            if (strNewClientTraceId.length() == 0) {
                strNewClientTraceId = CmImConfig.newClientTraceId();
            }
            return kotlin.collections.b.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("clientTraceId", strNewClientTraceId));
        }

        @NotNull
        public final Map<String, String> tokenRequestHeaders(@NotNull Map<String, String> params) {
            params.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(params);
            linkedHashMap.put("sign", CmImSignInterceptor.INSTANCE.composeSign(params));
            return linkedHashMap;
        }

        @NotNull
        public final vm4 tokenUrl(@NotNull String baseUrl) {
            baseUrl.getClass();
            um4 um4Var = new um4();
            um4Var.e(null, baseUrl);
            return um4Var.b();
        }
    }

    static {
        cg6 cg6VarE = null;
        Pattern pattern = cg6.e;
        try {
            cg6VarE = xz8.E("application/json; charset=utf-8");
        } catch (IllegalArgumentException unused) {
        }
        c = cg6VarE;
        Pattern patternCompile = Pattern.compile("\"%s\"\\s*:\\s*\"([^\"]*)\"");
        patternCompile.getClass();
        d = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\"%s\"\\s*:\\s*([0-9]+)");
        patternCompile2.getClass();
        e = patternCompile2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CmImApiClient(@NotNull Function0<Long> function0) {
        function0.getClass();
        this.a = function0;
        id7 id7Var = new id7();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        id7Var.a(10L, timeUnit);
        id7Var.d(15L, timeUnit);
        id7Var.x = Util.checkDuration("timeout", 25L, timeUnit);
        id7Var.e = new zg0(22);
        r35 r35Var = new r35() { // from class: com.crazymaple.im.client.CmImApiClient$special$$inlined$-addInterceptor$1
            @Override // defpackage.r35
            @NotNull
            public final fx8 intercept(@NotNull n35 n35Var) {
                n35Var.getClass();
                CmImTokenRequestTiming cmImTokenRequestTiming = (CmImTokenRequestTiming) CmImTokenRequestTiming.class.cast(n35Var.request().e.get(CmImTokenRequestTiming.class));
                if (cmImTokenRequestTiming != null) {
                    cmImTokenRequestTiming.markDispatcherStarted(System.nanoTime());
                }
                return n35Var.proceed(n35Var.request());
            }
        };
        ArrayList arrayList = id7Var.c;
        arrayList.add(r35Var);
        arrayList.add(qs0.b);
        arrayList.add(new CmImSignInterceptor(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
        this.b = new jd7(id7Var);
    }

    public static final long access$estimateServerTimeAtReceiptMs(CmImApiClient cmImApiClient, String str, long j, long j2, long j3, long j4, long j5) {
        cmImApiClient.getClass();
        return CmImApiClientKt.calculateServerTimeAtReceiptMs(Companion.access$extractLongField(INSTANCE, str, "server_time_ms", 0L), j, j2, j3, j5 - j4);
    }

    public static final CmImTokens access$parseTokens(CmImApiClient cmImApiClient, String str, String str2) {
        cmImApiClient.getClass();
        Companion companion = INSTANCE;
        String strAccess$extractStringField = Companion.access$extractStringField(companion, str, "endpoint", Companion.access$extractStringField(companion, str2, "endpoint", ""));
        String strAccess$extractStringField2 = Companion.access$extractStringField(companion, str, AccessToken.ACCESS_TOKEN_KEY, "");
        String strAccess$extractStringField3 = Companion.access$extractStringField(companion, str, "session_token", "");
        long jAccess$extractLongField = Companion.access$extractLongField(companion, str, "access_exp_unix", 0L);
        long jAccess$extractLongField2 = Companion.access$extractLongField(companion, str, "session_exp_unix", 0L);
        Matcher matcher = Pattern.compile("\\\"" + Pattern.quote("tracking_report_enabled") + "\\\"\\s*:\\s*(true|false)").matcher(str);
        return new CmImTokens(strAccess$extractStringField2, strAccess$extractStringField3, jAccess$extractLongField, jAccess$extractLongField2, strAccess$extractStringField, matcher.find() ? Boolean.parseBoolean(matcher.group(1)) : false, Companion.access$extractLongField(companion, str, "max_reconnect_interval_ms", 0L));
    }

    public static final String access$responseBody(CmImApiClient cmImApiClient, fx8 fx8Var) {
        String strString;
        cmImApiClient.getClass();
        kx8 kx8Var = fx8Var.g;
        return (kx8Var == null || (strString = kx8Var.string()) == null) ? "" : strString;
    }

    public static final long access$serverNowUnix(CmImApiClient cmImApiClient, fx8 fx8Var, String str) {
        cmImApiClient.getClass();
        Companion companion = INSTANCE;
        long jAccess$extractLongField = Companion.access$extractLongField(companion, str, "server_time_ms", 0L);
        if (jAccess$extractLongField > 0) {
            return jAccess$extractLongField / 1000;
        }
        long jAccess$extractLongField2 = Companion.access$extractLongField(companion, str, "server_time", 0L);
        if (jAccess$extractLongField2 > 0) {
            return jAccess$extractLongField2;
        }
        String strC = fx8Var.f.c(HttpHeaders.DATE);
        if (strC == null) {
            strC = null;
        }
        if (strC == null) {
            strC = "";
        }
        if (!StringsKt.V(strC)) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
                Date date = simpleDateFormat.parse(strC);
                if (date != null) {
                    return date.getTime() / 1000;
                }
            } catch (Exception unused) {
            }
        }
        return System.currentTimeMillis() / 1000;
    }

    public static final String access$toLogText(CmImApiClient cmImApiClient, CmImTokenRequestTimingSnapshot cmImTokenRequestTimingSnapshot) {
        cmImApiClient.getClass();
        return "dispatcherQueueMs=" + cmImTokenRequestTimingSnapshot.getDispatcherQueueMs() + ", signMs=" + cmImTokenRequestTimingSnapshot.getSignMs() + ", dnsMs=" + cmImTokenRequestTimingSnapshot.getDnsMs() + ", connectMs=" + cmImTokenRequestTimingSnapshot.getConnectMs() + ", tlsMs=" + cmImTokenRequestTimingSnapshot.getTlsMs() + ", requestWriteMs=" + cmImTokenRequestTimingSnapshot.getRequestWriteMs() + ", networkWaitMs=" + cmImTokenRequestTimingSnapshot.getNetworkWaitMs() + ", responseCallbackMs=" + cmImTokenRequestTimingSnapshot.getResponseCallbackMs() + ", connectionReused=" + cmImTokenRequestTimingSnapshot.getConnectionReused();
    }

    @NotNull
    public static final String buildPushUserBody(@Nullable String str) {
        return INSTANCE.buildPushUserBody(str);
    }

    @NotNull
    public static final String buildPushUserLog(@Nullable String str, @Nullable String str2) {
        return INSTANCE.buildPushUserLog(str, str2);
    }

    @NotNull
    public static final Map<String, String> tokenCommonParams(long j) {
        return INSTANCE.tokenCommonParams(j);
    }

    @NotNull
    public static final Map<String, String> tokenRequestHeaders(@NotNull Map<String, String> map) {
        return INSTANCE.tokenRequestHeaders(map);
    }

    @NotNull
    public static final vm4 tokenUrl(@NotNull String str) {
        return INSTANCE.tokenUrl(str);
    }

    public final void a(ou8 ou8Var, final ApiCallback apiCallback) {
        final CmImTokenRequestTiming cmImTokenRequestTiming = new CmImTokenRequestTiming(System.nanoTime());
        mu8 mu8VarB = ou8Var.b();
        mu8VarB.g(CmImTokenRequestTiming.class, cmImTokenRequestTiming);
        ou8 ou8VarB = mu8VarB.b();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jLongValue = ((Number) this.a.invoke()).longValue();
        jd7 jd7Var = this.b;
        jd7Var.getClass();
        new RealCall(jd7Var, ou8VarB, false).enqueue(new iy0() { // from class: com.crazymaple.im.client.CmImApiClient$enqueueTokenRequest$1
            @Override // defpackage.iy0
            public void onFailure(@NotNull fy0 call, @NotNull IOException e2) {
                call.getClass();
                e2.getClass();
                CmImTokenRequestTimingSnapshot cmImTokenRequestTimingSnapshotSnapshot = cmImTokenRequestTiming.snapshot(System.nanoTime());
                CmImApiClient cmImApiClient = this;
                long jLongValue2 = ((Number) cmImApiClient.a.invoke()).longValue() - jLongValue;
                if (jLongValue2 < 0) {
                    jLongValue2 = 0;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = new StringBuilder("token request failed path=");
                sb.append(call.request().a.b());
                sb.append(", durationMs=");
                sb.append(jLongValue2 / 1000000);
                ij6.y(sb, jCurrentTimeMillis2, ", localDurationMs=", ", ");
                sb.append(CmImApiClient.access$toLogText(cmImApiClient, cmImTokenRequestTimingSnapshotSnapshot));
                sb.append(", serverTimeMs=unavailable, error=");
                sb.append(e2.getMessage());
                ClientLogger.d("CMS_IM_LOG", sb.toString());
                apiCallback.onError(e2);
            }

            @Override // defpackage.iy0
            public void onResponse(@NotNull fy0 call, @NotNull fx8 response) {
                CmImApiClient.ApiCallback apiCallback2 = apiCallback;
                call.getClass();
                response.getClass();
                int i2 = response.d;
                CmImApiClient cmImApiClient = this;
                long jLongValue2 = ((Number) cmImApiClient.a.invoke()).longValue();
                try {
                    CmImTokenRequestTimingSnapshot cmImTokenRequestTimingSnapshotSnapshot = cmImTokenRequestTiming.snapshot(System.nanoTime());
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    long j = jLongValue2 - jLongValue;
                    if (j < 0) {
                        j = 0;
                    }
                    String strAccess$responseBody = CmImApiClient.access$responseBody(cmImApiClient, response);
                    ClientLogger.d("CMS_IM_LOG", "token request response path=" + call.request().a.b() + ", durationMs=" + (j / 1000000) + ", localDurationMs=" + jCurrentTimeMillis2 + ", " + CmImApiClient.access$toLogText(cmImApiClient, cmImTokenRequestTimingSnapshotSnapshot) + ", serverTimeMs=" + CmImApiClient.Companion.access$extractLongField(CmImApiClient.INSTANCE, strAccess$responseBody, "server_time_ms", 0L) + ", httpCode=" + i2);
                    if (response.s()) {
                        apiCallback2.onSuccess(CmImApiClient.access$parseTokens(cmImApiClient, strAccess$responseBody, strAccess$responseBody).markReceived$module_im_release(CmImApiClient.access$serverNowUnix(cmImApiClient, response, strAccess$responseBody), jLongValue2, CmImApiClient.access$estimateServerTimeAtReceiptMs(cmImApiClient, strAccess$responseBody, cmImTokenRequestTimingSnapshotSnapshot.getNetworkWaitMs(), cmImTokenRequestTimingSnapshotSnapshot.getConnectMs(), cmImTokenRequestTimingSnapshotSnapshot.getDnsMs(), jLongValue, jLongValue2)));
                        return;
                    }
                    apiCallback2.onError(new IOException("HTTP " + i2 + ": " + strAccess$responseBody));
                } catch (Exception e2) {
                    apiCallback2.onError(e2);
                } finally {
                    response.close();
                }
            }
        });
    }

    public final void pushUser(@Nullable String businessBearerToken, @Nullable String message, @NotNull final ApiCallback<String> callback) {
        callback.getClass();
        String strBuildPushUserBody = INSTANCE.buildPushUserBody(message);
        mu8 mu8Var = new mu8();
        mu8Var.h(CmImConfig.defaultOpenApiBaseUrl + "/v1/push/user");
        tu8.Companion.getClass();
        mu8Var.f(su8.b(strBuildPushUserBody, c), "POST");
        mu8Var.e("Authorization", "Bearer " + businessBearerToken);
        mu8Var.e("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        ou8 ou8VarB = mu8Var.b();
        jd7 jd7Var = this.b;
        jd7Var.getClass();
        new RealCall(jd7Var, ou8VarB, false).enqueue(new iy0() { // from class: com.crazymaple.im.client.CmImApiClient$enqueueStringFieldRequest$1
            @Override // defpackage.iy0
            public void onFailure(@NotNull fy0 call, @NotNull IOException e2) {
                call.getClass();
                e2.getClass();
                callback.onError(e2);
            }

            @Override // defpackage.iy0
            public void onResponse(@NotNull fy0 call, @NotNull fx8 response) {
                CmImApiClient.ApiCallback apiCallback = callback;
                call.getClass();
                response.getClass();
                try {
                    String strAccess$responseBody = CmImApiClient.access$responseBody(this, response);
                    if (response.s()) {
                        String strAccess$extractStringField = CmImApiClient.Companion.access$extractStringField(CmImApiClient.INSTANCE, strAccess$responseBody, "msg_id", "");
                        if (strAccess$extractStringField.length() == 0) {
                            apiCallback.onError(new IOException("missing msg_id"));
                            return;
                        } else {
                            apiCallback.onSuccess(strAccess$extractStringField);
                            return;
                        }
                    }
                    apiCallback.onError(new IOException("HTTP " + response.d + ": " + strAccess$responseBody));
                } catch (Exception e2) {
                    apiCallback.onError(e2);
                } finally {
                    response.close();
                }
            }
        });
    }

    public final void refreshToken(@Nullable String sessionToken, @NotNull ApiCallback<CmImTokens> callback) {
        callback.getClass();
        mu8 mu8Var = new mu8();
        mu8Var.h(CmImConfig.defaultOpenApiBaseUrl + "/v1/auth/refresh");
        mu8Var.f(su8.d(tu8.Companion, new byte[0], null, 0, 6), "POST");
        mu8Var.e("Authorization", "Bearer " + sessionToken);
        mu8Var.e("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        a(mu8Var.b(), callback);
    }

    public final void registerDevice(@Nullable String businessBearerToken, @Nullable String fcmToken, @NotNull final ApiCallback<Boolean> callback) {
        callback.getClass();
        StringBuilder sb = new StringBuilder("{\"uid\":\"");
        Companion companion = INSTANCE;
        sb.append(Companion.access$escapeJson(companion, CmImConfig.uid));
        sb.append("\",\"device_id\":\"");
        sb.append(Companion.access$escapeJson(companion, CmImConfig.deviceId));
        sb.append("\",\"platform\":\"");
        sb.append(Companion.access$escapeJson(companion, CmImConfig.platform));
        sb.append("\",\"fcm_token\":\"");
        sb.append(Companion.access$escapeJson(companion, fcmToken));
        sb.append("\"}");
        String string = sb.toString();
        mu8 mu8Var = new mu8();
        mu8Var.h(CmImConfig.defaultOpenApiBaseUrl + "/v1/devices/register");
        su8 su8Var = tu8.Companion;
        cg6 cg6Var = c;
        su8Var.getClass();
        mu8Var.f(su8.b(string, cg6Var), "POST");
        mu8Var.e("Authorization", "Bearer " + businessBearerToken);
        mu8Var.e("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        ou8 ou8VarB = mu8Var.b();
        jd7 jd7Var = this.b;
        jd7Var.getClass();
        new RealCall(jd7Var, ou8VarB, false).enqueue(new iy0() { // from class: com.crazymaple.im.client.CmImApiClient$enqueueBooleanRequest$1
            @Override // defpackage.iy0
            public void onFailure(@NotNull fy0 call, @NotNull IOException e2) {
                call.getClass();
                e2.getClass();
                callback.onError(e2);
            }

            @Override // defpackage.iy0
            public void onResponse(@NotNull fy0 call, @NotNull fx8 response) {
                CmImApiClient.ApiCallback apiCallback = callback;
                call.getClass();
                response.getClass();
                try {
                    String strAccess$responseBody = CmImApiClient.access$responseBody(this, response);
                    if (response.s()) {
                        apiCallback.onSuccess(Boolean.TRUE);
                        return;
                    }
                    apiCallback.onError(new IOException("HTTP " + response.d + ": " + strAccess$responseBody));
                } catch (Exception e2) {
                    apiCallback.onError(e2);
                } finally {
                    response.close();
                }
            }
        });
    }

    public final void reportEvent(@Nullable String accessToken, @Nullable String eventType, @Nullable String msgId, @NotNull final ApiCallback<Integer> callback) {
        callback.getClass();
        StringBuilder sb = new StringBuilder("{\"events\":[{\"event_type\":\"");
        Companion companion = INSTANCE;
        sb.append(Companion.access$escapeJson(companion, eventType));
        sb.append("\",\"msg_id\":\"");
        sb.append(Companion.access$escapeJson(companion, msgId));
        sb.append("\",\"app_id\":\"");
        sb.append(Companion.access$escapeJson(companion, CmImConfig.appId));
        sb.append("\"}]}");
        String string = sb.toString();
        mu8 mu8Var = new mu8();
        mu8Var.h(CmImConfig.defaultOpenApiBaseUrl + "/v1/events");
        su8 su8Var = tu8.Companion;
        cg6 cg6Var = c;
        su8Var.getClass();
        mu8Var.f(su8.b(string, cg6Var), "POST");
        mu8Var.e("Authorization", "Bearer " + accessToken);
        mu8Var.e("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        ou8 ou8VarB = mu8Var.b();
        jd7 jd7Var = this.b;
        jd7Var.getClass();
        new RealCall(jd7Var, ou8VarB, false).enqueue(new iy0() { // from class: com.crazymaple.im.client.CmImApiClient$enqueueAcceptedRequest$1
            @Override // defpackage.iy0
            public void onFailure(@NotNull fy0 call, @NotNull IOException e2) {
                call.getClass();
                e2.getClass();
                callback.onError(e2);
            }

            @Override // defpackage.iy0
            public void onResponse(@NotNull fy0 call, @NotNull fx8 response) {
                CmImApiClient.ApiCallback apiCallback = callback;
                call.getClass();
                response.getClass();
                try {
                    String strAccess$responseBody = CmImApiClient.access$responseBody(this, response);
                    if (response.s()) {
                        apiCallback.onSuccess(Integer.valueOf((int) CmImApiClient.Companion.access$extractLongField(CmImApiClient.INSTANCE, strAccess$responseBody, "accepted", 0L)));
                        return;
                    }
                    apiCallback.onError(new IOException("HTTP " + response.d + ": " + strAccess$responseBody));
                } catch (Exception e2) {
                    apiCallback.onError(e2);
                } finally {
                    response.close();
                }
            }
        });
    }

    public final void requestUserToken(@NotNull ApiCallback<CmImTokens> callback) {
        callback.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Companion companion = INSTANCE;
        Map<String, String> map = companion.tokenCommonParams(jCurrentTimeMillis);
        Map<String, String> map2 = companion.tokenRequestHeaders(map);
        mu8 mu8Var = new mu8();
        vm4 vm4Var = companion.tokenUrl(CmImConfig.tokenUrl);
        vm4Var.getClass();
        mu8Var.a = vm4Var;
        mu8Var.f(new lx3(new ArrayList(), new ArrayList()), "POST");
        mu8Var.g(CmImSignParams.class, new CmImSignParams(map));
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            mu8Var.e(entry.getKey(), entry.getValue());
        }
        a(mu8Var.b(), callback);
    }

    public CmImApiClient() {
        this(new Function0<Long>() { // from class: com.crazymaple.im.client.CmImApiClient.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                return Long.valueOf(SystemClock.elapsedRealtimeNanos());
            }
        });
    }
}
