package com.cms.ad.sdk.net;

import android.annotation.SuppressLint;
import android.app.Application;
import android.util.Base64;
import android.util.Log;
import com.appsflyer.AdRevenueScheme;
import com.cms.ad.sdk.BuildConfig;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.device.DeviceManager;
import com.cms.ad.sdk.report.ReportResponse;
import com.cms.ad.sdk.serviceconfig.AdChannel;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.ReportConfig;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.facebook.AccessToken;
import com.facebook.AuthenticationTokenClaims;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.util.SBUtil;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cg6;
import defpackage.dv9;
import defpackage.ez6;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.id7;
import defpackage.iy0;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.jl5;
import defpackage.js1;
import defpackage.kd4;
import defpackage.ki1;
import defpackage.kx8;
import defpackage.l2c;
import defpackage.m55;
import defpackage.mu8;
import defpackage.n35;
import defpackage.nd3;
import defpackage.ou8;
import defpackage.r35;
import defpackage.ru8;
import defpackage.su8;
import defpackage.tu8;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.xz0;
import defpackage.xz8;
import defpackage.yz0;
import defpackage.zz0;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J4\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0006J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\u0006J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020'¢\u0006\u0004\b)\u0010\u0003J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0086@¢\u0006\u0004\b*\u0010+J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0086@¢\u0006\u0004\b,\u0010+J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u001d2\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0006R\u0017\u00103\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0018R\u0017\u00107\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u00101R\u0014\u0010F\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u00101R\u0014\u0010G\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u00101R\u0014\u0010H\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010IR\u0014\u0010K\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u00101R\u0014\u0010L\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u00101¨\u0006M"}, d2 = {"Lcom/cms/ad/sdk/net/NetManager;", "", "<init>", "()V", "", "getReportUrl", "()Ljava/lang/String;", "Lorg/json/JSONArray;", "jsonArray", "prepareReportBody", "(Lorg/json/JSONArray;)Ljava/lang/String;", "generateReportNonce", "timestamp", AuthenticationTokenClaims.JSON_KEY_NONCE, TtmlNode.TAG_BODY, "createReportSignature", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lou8;", "request", "", "isReportRequest", "(Lou8;)Z", "Ljd7;", "createOkHttpClient", "()Ljd7;", "", "maxRetries", "currentRetry", "isFormInit", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "realRequestGetConfig", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/IOException;", "e", "isRetryableError", "(Ljava/io/IOException;)Z", "getHost", "getConfigPath", "", "startAutoRequest", "stopAutoRequest", "getConfigWithRetry", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfigWithOutRetry", "Lcom/cms/ad/sdk/report/ReportResponse;", "reportPoint", "(Lorg/json/JSONArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "getTAG", "client", "Ljd7;", "getClient", "Lcg6;", "jsonType", "Lcg6;", "getJsonType", "()Lcg6;", "reportType", "Ljava/security/SecureRandom;", "secureRandom", "Ljava/security/SecureRandom;", "Lxh5;", "autoRequestJob", "Lxh5;", "", "checkCacheTime", "J", "REPORT_API_KEY", "REPORT_PATH", "OLD_REPORT_PATH", "REPORT_SUCCESS_CODE", "I", "REPORT_NONCE_LENGTH", "REPORT_NONCE_CHARACTERS", "UID_HEADER", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetManager {

    @NotNull
    public static final NetManager INSTANCE;

    @NotNull
    private static final String OLD_REPORT_PATH = "/sdk/point";

    @NotNull
    private static final String REPORT_API_KEY = "rs-android-xzQJ6OF6AN3kZUfp";

    @NotNull
    private static final String REPORT_NONCE_CHARACTERS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int REPORT_NONCE_LENGTH = 16;

    @NotNull
    private static final String REPORT_PATH = "/v2/dt/api/event/log";
    private static final int REPORT_SUCCESS_CODE = 10000;

    @NotNull
    private static final String TAG;

    @NotNull
    private static final String UID_HEADER = "uid";

    @Nullable
    private static xh5 autoRequestJob;
    private static long checkCacheTime;

    @NotNull
    private static final jd7 client;

    @NotNull
    private static final cg6 jsonType;

    @NotNull
    private static final cg6 reportType;

    @NotNull
    private static final SecureRandom secureRandom;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Const.RequestHostType.values().length];
            try {
                iArr[Const.RequestHostType.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Const.RequestHostType.RELEASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Const.RequestHostType.GRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.net.NetManager$getConfigWithOutRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.net.NetManager", f = "NetManager.kt", i = {}, l = {236}, m = "getConfigWithOutRetry", n = {}, nl = {237}, s = {}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetManager.this.getConfigWithOutRetry(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.net.NetManager$getConfigWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.net.NetManager", f = "NetManager.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE}, m = "getConfigWithRetry", n = {}, nl = {Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE}, s = {}, v = 2)
    public static final class C05881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C05881(Continuation<? super C05881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetManager.this.getConfigWithRetry(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.net.NetManager$startAutoRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.net.NetManager$startAutoRequest$2", f = "NetManager.kt", i = {0, 1}, l = {147, 151}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, nl = {148, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA}, s = {"L$0", "L$0"}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0023  */
        /* JADX WARN: Code duplicated, block: B:16:0x0029 A[Catch: all -> 0x001e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:9:0x001a, B:16:0x0029), top: B:27:0x001a }] */
        /* JADX WARN: Code duplicated, block: B:22:0x006e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007a -> B:14:0x0023). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                ws1 r0 = (defpackage.ws1) r0
                java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L20
                if (r2 == r4) goto L1a
                if (r2 != r3) goto L13
                goto L20
            L13:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r8)
                r8 = 0
                return r8
            L1a:
                kotlin.b.b(r9)     // Catch: java.lang.Throwable -> L1e
                goto L6e
            L1e:
                r9 = move-exception
                goto L36
            L20:
                kotlin.b.b(r9)
            L23:
                boolean r9 = defpackage.abc.C(r0)
                if (r9 == 0) goto L7d
                com.cms.ad.sdk.net.NetManager r9 = com.cms.ad.sdk.net.NetManager.INSTANCE     // Catch: java.lang.Throwable -> L1e
                r8.L$0 = r0     // Catch: java.lang.Throwable -> L1e
                r8.label = r4     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r9 = r9.getConfigWithOutRetry(r8)     // Catch: java.lang.Throwable -> L1e
                if (r9 != r1) goto L6e
                goto L7c
            L36:
                com.cms.ad.sdk.api.Logger$Companion r2 = com.cms.ad.sdk.api.Logger.INSTANCE
                com.cms.ad.sdk.net.NetManager r2 = com.cms.ad.sdk.net.NetManager.INSTANCE
                java.lang.String r2 = r2.getTAG()
                boolean r5 = com.cms.ad.sdk.core.AdSdkCoreKt.getDebugLog()
                if (r5 == 0) goto L6e
                java.lang.String r5 = "CmsAdSdk_"
                java.lang.String r2 = defpackage.jl5.h(r5, r2)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = " thread: "
                r5.<init>(r6)
                r6 = 32
                java.lang.String r7 = "startAutoRequest error: "
                java.lang.StringBuilder r6 = defpackage.yz0.k(r6, r7, r5)
                java.lang.String r9 = r9.getMessage()
                r6.append(r9)
                java.lang.String r9 = r6.toString()
                r5.append(r9)
                java.lang.String r9 = r5.toString()
                android.util.Log.e(r2, r9)
            L6e:
                long r5 = com.cms.ad.sdk.net.NetManager.access$getCheckCacheTime$p()
                r8.L$0 = r0
                r8.label = r3
                java.lang.Object r9 = defpackage.l8c.e(r5, r8)
                if (r9 != r1) goto L23
            L7c:
                return r1
            L7d:
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.net.NetManager.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        NetManager netManager = new NetManager();
        INSTANCE = netManager;
        TAG = "NetManager";
        client = netManager.createOkHttpClient();
        Pattern pattern = cg6.e;
        jsonType = xz8.E(ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        reportType = xz8.E("application/gzip");
        secureRandom = new SecureRandom();
        checkCacheTime = 3600000L;
    }

    private NetManager() {
    }

    @SuppressLint({"TrustAllX509TrustManager"})
    private final jd7 createOkHttpClient() {
        try {
            id7 id7Var = new id7();
            id7Var.c.add(new r35() { // from class: com.cms.ad.sdk.net.NetManager$createOkHttpClient$$inlined$-addInterceptor$1
                @Override // defpackage.r35
                @NotNull
                public final fx8 intercept(@NotNull n35 n35Var) {
                    UserInfo userInfo;
                    n35Var.getClass();
                    ou8 ou8VarRequest = n35Var.request();
                    CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
                    String userId = (cmsSdkConfig == null || (userInfo = cmsSdkConfig.getUserInfo()) == null) ? null : userInfo.getUserId();
                    if (NetManager.INSTANCE.isReportRequest(ou8VarRequest) || userId == null || userId.length() == 0) {
                        return n35Var.proceed(ou8VarRequest);
                    }
                    mu8 mu8VarB = ou8VarRequest.b();
                    mu8VarB.e("uid", userId);
                    return n35Var.proceed(mu8VarB.b());
                }
            });
            CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
            Const.RequestHostType requestHostType = cmsSdkConfig != null ? cmsSdkConfig.getRequestHostType() : null;
            int i2 = requestHostType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[requestHostType.ordinal()];
            if (i2 != -1) {
                if (i2 == 1) {
                    TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.cms.ad.sdk.net.NetManager$createOkHttpClient$trustAllCerts$1
                        @Override // javax.net.ssl.X509TrustManager
                        @SuppressLint({"TrustAllX509TrustManager"})
                        public void checkClientTrusted(X509Certificate[] chain, String authType) {
                            chain.getClass();
                            authType.getClass();
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        @SuppressLint({"TrustAllX509TrustManager"})
                        public void checkServerTrusted(X509Certificate[] chain, String authType) {
                            chain.getClass();
                            authType.getClass();
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public X509Certificate[] getAcceptedIssuers() {
                            return new X509Certificate[0];
                        }
                    }};
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, trustManagerArr, new SecureRandom());
                    SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                    socketFactory.getClass();
                    TrustManager trustManager = trustManagerArr[0];
                    trustManager.getClass();
                    id7Var.e(socketFactory, (X509TrustManager) trustManager);
                    id7Var.b(new ez6());
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TrustManager[] trustManagerArr2 = {new X509TrustManager() { // from class: com.cms.ad.sdk.net.NetManager$createOkHttpClient$trustAllCerts$1
                        @Override // javax.net.ssl.X509TrustManager
                        @SuppressLint({"TrustAllX509TrustManager"})
                        public void checkClientTrusted(X509Certificate[] chain, String authType) {
                            chain.getClass();
                            authType.getClass();
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        @SuppressLint({"TrustAllX509TrustManager"})
                        public void checkServerTrusted(X509Certificate[] chain, String authType) {
                            chain.getClass();
                            authType.getClass();
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public X509Certificate[] getAcceptedIssuers() {
                            return new X509Certificate[0];
                        }
                    }};
                    SSLContext sSLContext2 = SSLContext.getInstance("TLS");
                    sSLContext2.init(null, trustManagerArr2, new SecureRandom());
                    SSLSocketFactory socketFactory2 = sSLContext2.getSocketFactory();
                    socketFactory2.getClass();
                    TrustManager trustManager2 = trustManagerArr2[0];
                    trustManager2.getClass();
                    id7Var.e(socketFactory2, (X509TrustManager) trustManager2);
                    id7Var.b(new ez6());
                }
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            id7Var.a(20L, timeUnit);
            id7Var.d(20L, timeUnit);
            id7Var.f(20L, timeUnit);
            return new jd7(id7Var);
        } catch (Exception e) {
            kd4.k(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createOkHttpClient$lambda$1(String str, SSLSession sSLSession) {
        return true;
    }

    private final String createReportSignature(String timestamp, String nonce, String body) {
        StringBuilder sbO = dv9.o("api_key=rs-android-xzQJ6OF6AN3kZUfp&timestamp=", timestamp, "&nonce=", nonce, "&path=/v2/dt/api/event/log&body=");
        sbO.append(body);
        String strSha256Encrypt = SBUtil.sha256Encrypt(sbO.toString(), SBUtil.reportSignKey);
        strSha256Encrypt.getClass();
        return strSha256Encrypt;
    }

    private final String generateReportNonce() {
        StringBuilder sb = new StringBuilder(16);
        for (int i2 = 0; i2 < 16; i2++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(secureRandom.nextInt(62)));
        }
        return sb.toString();
    }

    private final String getReportUrl() {
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        Const.RequestHostType requestHostType = cmsSdkConfig != null ? cmsSdkConfig.getRequestHostType() : null;
        int i2 = requestHostType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[requestHostType.ordinal()];
        if (i2 == -1) {
            return BuildConfig.RELEASE_REPORT_URL;
        }
        if (i2 == 1) {
            return BuildConfig.DEBUG_REPORT_URL;
        }
        if (i2 == 2 || i2 == 3) {
            return BuildConfig.RELEASE_REPORT_URL;
        }
        l2c.g();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isReportRequest(ou8 request) {
        return request.a.b().equals(REPORT_PATH) || request.a.b().equals(OLD_REPORT_PATH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRetryableError(IOException e) {
        String lowerCase;
        if ((e instanceof SocketTimeoutException) || (e instanceof ConnectException) || (e instanceof SocketException) || (e instanceof UnknownHostException)) {
            return true;
        }
        String message = e.getMessage();
        if (message != null) {
            lowerCase = message.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = "";
        }
        return StringsKt.M(lowerCase, "failed to connect", false) || StringsKt.M(lowerCase, "connection refused", false) || StringsKt.M(lowerCase, "timeout", false) || StringsKt.M(lowerCase, "network unreachable", false);
    }

    private final String prepareReportBody(JSONArray jsonArray) throws IOException {
        Deflater deflater = new Deflater();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        try {
            String string = jsonArray.toString();
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            deflater.setInput(bytes);
            deflater.finish();
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr, 0, deflater.deflate(bArr));
            }
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            strEncodeToString.getClass();
            return strEncodeToString;
        } finally {
            deflater.end();
            byteArrayOutputStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object realRequestGetConfig(final int i2, final int i3, boolean z, Continuation<? super CoroutineResult<AdServiceConfig>> continuation) throws JSONException {
        AdChannel adChannel;
        String channelId;
        UserInfo userInfo;
        Const.UserType userType;
        UserInfo userInfo2;
        final boolean z2 = i3 != 0;
        AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
        adSdkCore.getAdInitLifecycle().startGetConfig(System.currentTimeMillis(), z2);
        Logger.Companion companion = Logger.INSTANCE;
        String str = TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " 开始请求config", jl5.h("CmsAdSdk_", str));
        }
        JSONObject jSONObject = new JSONObject();
        CmsSdkConfig cmsSdkConfig = adSdkCore.getCmsSdkConfig();
        jSONObject.put(MBridgeConstans.APP_ID, cmsSdkConfig != null ? cmsSdkConfig.getAppId() : null);
        JSONObject jSONObject2 = new JSONObject();
        CmsSdkConfig cmsSdkConfig2 = adSdkCore.getCmsSdkConfig();
        jSONObject2.put(AccessToken.USER_ID_KEY, (cmsSdkConfig2 == null || (userInfo2 = cmsSdkConfig2.getUserInfo()) == null) ? null : userInfo2.getUserId());
        CmsSdkConfig cmsSdkConfig3 = adSdkCore.getCmsSdkConfig();
        jSONObject2.put("user_type", (cmsSdkConfig3 == null || (userInfo = cmsSdkConfig3.getUserInfo()) == null || (userType = userInfo.getUserType()) == null) ? null : Boxing.boxInt(userType.getValue()));
        jSONObject.put("user_info", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("platform", "Android");
        jSONObject3.put("sdk_version", BuildConfig.SDK_VERSION);
        CmsSdkConfig cmsSdkConfig4 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_version", cmsSdkConfig4 != null ? cmsSdkConfig4.getAppVersion() : null);
        CmsSdkConfig cmsSdkConfig5 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("project_device_id", cmsSdkConfig5 != null ? cmsSdkConfig5.getAppDeviceId() : null);
        CmsSdkConfig cmsSdkConfig6 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_channel_id", cmsSdkConfig6 != null ? cmsSdkConfig6.getAppChannelId() : null);
        CmsSdkConfig cmsSdkConfig7 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_install_id", cmsSdkConfig7 != null ? cmsSdkConfig7.getInstallId() : null);
        CmsSdkConfig cmsSdkConfig8 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_activate_id", cmsSdkConfig8 != null ? cmsSdkConfig8.getActivateId() : null);
        CmsSdkConfig cmsSdkConfig9 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_ad_id", cmsSdkConfig9 != null ? cmsSdkConfig9.getAdId() : null);
        CmsSdkConfig cmsSdkConfig10 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_android_id", cmsSdkConfig10 != null ? cmsSdkConfig10.getAndroidId() : null);
        CmsSdkConfig cmsSdkConfig11 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("app_lang", cmsSdkConfig11 != null ? cmsSdkConfig11.getLang() : null);
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        jSONObject3.put("app_package_name", applicationContext != null ? applicationContext.getPackageName() : null);
        DeviceManager deviceManager = DeviceManager.INSTANCE;
        jSONObject3.put("sdk_device_id", deviceManager.getDeviceId());
        jSONObject3.put("device_os_version", deviceManager.getAndroidVersion());
        CmsSdkConfig cmsSdkConfig12 = adSdkCore.getCmsSdkConfig();
        jSONObject3.put("api_version", cmsSdkConfig12 != null ? cmsSdkConfig12.getApiVersion() : null);
        jSONObject3.put("device_model_name", deviceManager.getModel());
        jSONObject3.put("device_ua", deviceManager.getUA());
        jSONObject3.put("device_net_status", String.valueOf(deviceManager.getNetworkType().getValue()));
        jSONObject3.put("brand", deviceManager.getBrand());
        jSONObject3.put("manufacturer", deviceManager.getManufacturer());
        jSONObject3.put(Keys.Auth.LANGUAGE, deviceManager.getLanguageCode());
        jSONObject3.put(AdRevenueScheme.COUNTRY, deviceManager.getCountry());
        jSONObject.put("device", jSONObject3);
        AdServiceConfig adServiceConfig = adSdkCore.getAdServiceConfig();
        jSONObject.put("config_version", adServiceConfig != null ? adServiceConfig.getConfigVersion() : null);
        AdServiceConfig adServiceConfig2 = adSdkCore.getAdServiceConfig();
        jSONObject.put("sub_config_version", adServiceConfig2 != null ? adServiceConfig2.getSubConfigVersion() : null);
        if (!z) {
            JSONArray jSONArray = new JSONArray();
            AdServiceConfig adServiceConfig3 = adSdkCore.getAdServiceConfig();
            int i4 = (adServiceConfig3 == null || (adChannel = adServiceConfig3.getAdChannel()) == null || (channelId = adChannel.getChannelId()) == null) ? -1 : Integer.parseInt(channelId);
            if (i4 != -1) {
                jSONArray.put(i4);
                jSONObject.put("channels", jSONArray);
            }
        }
        String host = getHost();
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        su8 su8Var = tu8.Companion;
        String string = jSONObject.toString();
        string.getClass();
        NetManager netManager = INSTANCE;
        cg6 jsonType2 = netManager.getJsonType();
        su8Var.getClass();
        ru8 ru8VarB = su8.b(string, jsonType2);
        mu8 mu8Var = new mu8();
        StringBuilder sbN = js1.n(host);
        sbN.append(netManager.getConfigPath());
        mu8Var.h(sbN.toString());
        mu8Var.f(ru8VarB, "POST");
        ou8 ou8VarB = mu8Var.b();
        jd7 client2 = netManager.getClient();
        client2.getClass();
        new RealCall(client2, ou8VarB, false).enqueue(new iy0() { // from class: com.cms.ad.sdk.net.NetManager$realRequestGetConfig$3$1
            @Override // defpackage.iy0
            public void onFailure(fy0 call, IOException e) {
                call.getClass();
                e.getClass();
                NetManager netManager2 = NetManager.INSTANCE;
                if (!netManager2.isRetryableError(e) || i3 >= i2) {
                    if (z2) {
                        NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(i3 >= i2 ? AdError.INSTANCE.create(Const.ErrorType.CONFIG_RETRY_FAIL, e) : AdError.INSTANCE.create(Const.ErrorType.CONFIG_FAIL, e), z2));
                        return;
                    } else {
                        NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.CONFIG_FAIL, e), z2));
                        return;
                    }
                }
                AdSdkCore.INSTANCE.getAdInitLifecycle().endGetConfig(System.currentTimeMillis(), false, AdError.INSTANCE.create(Const.ErrorType.CONFIG_TIME_OUT, e), z2);
                long jCalculateBackoffDelay = NetManagerKt.calculateBackoffDelay(i3 + 1);
                Logger.Companion companion2 = Logger.INSTANCE;
                String tag = netManager2.getTAG();
                int i5 = i3;
                int i6 = i2;
                if (AdSdkCoreKt.getDebugLog()) {
                    String strH = jl5.h("CmsAdSdk_", tag);
                    StringBuilder sb = new StringBuilder(" thread: ");
                    StringBuilder sbK = yz0.k(' ', "Current retry: ", sb);
                    sbK.append(i5 + 1);
                    sbK.append(", Max retries: ");
                    sbK.append(i6);
                    sbK.append(", retryCount：");
                    sbK.append(jCalculateBackoffDelay);
                    sb.append(sbK.toString());
                    Log.e(strH, sb.toString());
                }
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new NetManager$realRequestGetConfig$3$1$onFailure$2(jCalculateBackoffDelay, i2, i3, atomicBoolean, zz0Var, null), 3);
            }

            @Override // defpackage.iy0
            public void onResponse(fy0 call, fx8 response) {
                call.getClass();
                response.getClass();
                try {
                    kx8 kx8Var = response.g;
                    String strString = kx8Var != null ? kx8Var.string() : null;
                    Logger.Companion companion2 = Logger.INSTANCE;
                    String tag = NetManager.INSTANCE.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        String str2 = "CmsAdSdk_" + tag;
                        StringBuilder sb = new StringBuilder(" thread: ");
                        sb.append(Thread.currentThread().getName());
                        sb.append(' ');
                        sb.append("请求config结果：" + strString);
                        Log.i(str2, sb.toString());
                    }
                    if (strString != null && strString.length() != 0) {
                        JSONObject jSONObject4 = new JSONObject(strString);
                        int iOptInt = jSONObject4.optInt("code");
                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("data");
                        String strOptString = jSONObject4.optString("tid");
                        if (iOptInt == 2001) {
                            AdServiceConfig adServiceConfig4 = AdSdkCore.INSTANCE.getAdServiceConfig();
                            boolean z3 = z2;
                            AtomicBoolean atomicBoolean2 = atomicBoolean;
                            if (adServiceConfig4 != null) {
                                NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean2, zz0Var, new CoroutineResult.Success(adServiceConfig4, z3, iOptInt));
                                return;
                            } else {
                                NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean2, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.CONFIG_DATA_EMPTY), z3));
                                return;
                            }
                        }
                        if (iOptInt == 2003) {
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("code", iOptInt);
                            AdServiceConfig.Companion companion3 = AdServiceConfig.INSTANCE;
                            String string2 = jSONObject5.toString();
                            string2.getClass();
                            AdServiceConfig adServiceConfigFromJson = companion3.fromJson(string2);
                            if (adServiceConfigFromJson != null) {
                                NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(adServiceConfigFromJson, z2, iOptInt));
                                return;
                            }
                            return;
                        }
                        if (jSONObjectOptJSONObject == null) {
                            NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.CONFIG_DATA_EMPTY), z2));
                            return;
                        }
                        jSONObjectOptJSONObject.put("tid", strOptString);
                        jSONObjectOptJSONObject.put("code", iOptInt);
                        String string3 = jSONObjectOptJSONObject.toString();
                        string3.getClass();
                        AdServiceConfig adServiceConfigFromJson2 = AdServiceConfig.INSTANCE.fromJson(string3);
                        if (adServiceConfigFromJson2 == null) {
                            NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.CONFIG_PARSE_DATA_EMPTY), z2));
                            return;
                        }
                        AdServiceConfig adServiceConfig5 = AdSdkCore.INSTANCE.getAdServiceConfig();
                        if (adServiceConfig5 != null) {
                            adServiceConfig5.updateGamDeliveryCpmFrom$cms_ad_sdk_release(adServiceConfigFromJson2);
                        }
                        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new NetManager$realRequestGetConfig$3$1$onResponse$4(adServiceConfigFromJson2, string3, z2, adServiceConfig5, i2, atomicBoolean, zz0Var, null), 3);
                        return;
                    }
                    NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.CONFIG_RESPONSE_DATA_EMPTY), z2));
                } catch (Exception e) {
                    NetManager.realRequestGetConfig$lambda$1$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.RESPONSE_THROW_ERROR, e), z2));
                }
            }
        });
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    public static /* synthetic */ Object realRequestGetConfig$default(NetManager netManager, int i2, int i3, boolean z, Continuation continuation, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
            i2 = adServiceConfig != null ? adServiceConfig.getConfigFailRetry() : 3;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z = false;
        }
        return netManager.realRequestGetConfig(i2, i3, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void realRequestGetConfig$lambda$1$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<AdServiceConfig> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reportPoint$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<ReportResponse> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    @NotNull
    public final jd7 getClient() {
        return client;
    }

    @NotNull
    public final String getConfigPath() {
        return "/sdk/config";
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object getConfigWithOutRetry(@NotNull Continuation<? super CoroutineResult<AdServiceConfig>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objRealRequestGetConfig$default = anonymousClass2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            b.b(objRealRequestGetConfig$default);
            anonymousClass2.label = 1;
            objRealRequestGetConfig$default = realRequestGetConfig$default(this, 0, 0, false, anonymousClass2, 6, null);
            if (objRealRequestGetConfig$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objRealRequestGetConfig$default);
        }
        CoroutineResult coroutineResult = (CoroutineResult) objRealRequestGetConfig$default;
        if (coroutineResult instanceof CoroutineResult.Success) {
            AdSdkCore.INSTANCE.getAdInitLifecycle().endGetConfig(System.currentTimeMillis(), true, null, ((CoroutineResult.Success) coroutineResult).getRetry());
            return coroutineResult;
        }
        if (coroutineResult instanceof CoroutineResult.Failure) {
            CoroutineResult.Failure failure = (CoroutineResult.Failure) coroutineResult;
            AdSdkCore.INSTANCE.getAdInitLifecycle().endGetConfig(System.currentTimeMillis(), false, failure.getAdError(), failure.getRetry());
        }
        return coroutineResult;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object getConfigWithRetry(@NotNull Continuation<? super CoroutineResult<AdServiceConfig>> continuation) {
        C05881 c05881;
        if (continuation instanceof C05881) {
            c05881 = (C05881) continuation;
            int i2 = c05881.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05881.label = i2 - Integer.MIN_VALUE;
            } else {
                c05881 = new C05881(continuation);
            }
        } else {
            c05881 = new C05881(continuation);
        }
        C05881 c05882 = c05881;
        Object objRealRequestGetConfig$default = c05882.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05882.label;
        if (i3 == 0) {
            b.b(objRealRequestGetConfig$default);
            c05882.label = 1;
            objRealRequestGetConfig$default = realRequestGetConfig$default(this, 0, 0, true, c05882, 3, null);
            if (objRealRequestGetConfig$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objRealRequestGetConfig$default);
        }
        CoroutineResult coroutineResult = (CoroutineResult) objRealRequestGetConfig$default;
        if (coroutineResult instanceof CoroutineResult.Success) {
            AdSdkCore.INSTANCE.getAdInitLifecycle().endGetConfig(System.currentTimeMillis(), true, null, ((CoroutineResult.Success) coroutineResult).getRetry());
            return coroutineResult;
        }
        if (coroutineResult instanceof CoroutineResult.Failure) {
            CoroutineResult.Failure failure = (CoroutineResult.Failure) coroutineResult;
            AdSdkCore.INSTANCE.getAdInitLifecycle().endGetConfig(System.currentTimeMillis(), false, failure.getAdError(), failure.getRetry());
        }
        return coroutineResult;
    }

    @NotNull
    public final String getHost() {
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        Const.RequestHostType requestHostType = cmsSdkConfig != null ? cmsSdkConfig.getRequestHostType() : null;
        if (requestHostType == null) {
            return "https://dhjwi7uieg3va.cloudfront.net";
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[requestHostType.ordinal()];
        if (i2 == 1) {
            return BuildConfig.DEBUG_SERVICE_URL;
        }
        if (i2 == 2) {
            return "https://dhjwi7uieg3va.cloudfront.net";
        }
        if (i2 == 3) {
            return BuildConfig.GRAY_SERVICE_URL;
        }
        l2c.g();
        return null;
    }

    @NotNull
    public final cg6 getJsonType() {
        return jsonType;
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    @Nullable
    public final Object reportPoint(@NotNull JSONArray jSONArray, @NotNull Continuation<? super CoroutineResult<ReportResponse>> continuation) throws JSONException, IOException {
        ou8 ou8VarB;
        ReportConfig reportConfig;
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        boolean z = (adServiceConfig == null || (reportConfig = adServiceConfig.getReportConfig()) == null || !reportConfig.getUseNewUrl()) ? false : true;
        final int i2 = z ? 10000 : 0;
        if (z) {
            String strPrepareReportBody = prepareReportBody(jSONArray);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strGenerateReportNonce = generateReportNonce();
            String strCreateReportSignature = createReportSignature(strValueOf, strGenerateReportNonce, strPrepareReportBody);
            mu8 mu8Var = new mu8();
            mu8Var.h(getReportUrl());
            mu8Var.e("X-API-Key", REPORT_API_KEY);
            mu8Var.e("X-Timestamp", strValueOf);
            mu8Var.e("X-Nonce", strGenerateReportNonce);
            mu8Var.e("Platform", "Android");
            mu8Var.e("X-Signature", strCreateReportSignature);
            su8 su8Var = tu8.Companion;
            cg6 cg6Var = reportType;
            su8Var.getClass();
            mu8Var.f(su8.b(strPrepareReportBody, cg6Var), "POST");
            ou8VarB = mu8Var.b();
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("point_list", jSONArray).put("platform", "Android");
            mu8 mu8Var2 = new mu8();
            mu8Var2.h(getHost() + OLD_REPORT_PATH);
            su8 su8Var2 = tu8.Companion;
            String string = jSONObjectPut.toString();
            string.getClass();
            cg6 cg6Var2 = jsonType;
            su8Var2.getClass();
            mu8Var2.f(su8.b(string, cg6Var2), "POST");
            ou8VarB = mu8Var2.b();
        }
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Logger.Companion companion = Logger.INSTANCE;
        NetManager netManager = INSTANCE;
        String tag = netManager.getTAG();
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", tag);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("start reportPoint useNewUrl=" + z + " url=" + ou8VarB.a);
            Log.i(strH, sb.toString());
        }
        jd7 client2 = netManager.getClient();
        client2.getClass();
        new RealCall(client2, ou8VarB, false).enqueue(new iy0() { // from class: com.cms.ad.sdk.net.NetManager$reportPoint$2$2
            @Override // defpackage.iy0
            public void onFailure(fy0 call, IOException e) {
                call.getClass();
                e.getClass();
                Logger.Companion companion2 = Logger.INSTANCE;
                String tag2 = NetManager.INSTANCE.getTAG();
                if (AdSdkCoreKt.getDebugLog()) {
                    String strH2 = jl5.h("CmsAdSdk_", tag2);
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK = yz0.k(' ', "reportPoint onFailure ", sb2);
                    sbK.append(nd3.b(e));
                    sb2.append(sbK.toString());
                    Log.i(strH2, sb2.toString());
                }
                NetManager.reportPoint$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.POINT_RESPONSE_ERROR, e), false, 2, null));
            }

            @Override // defpackage.iy0
            public void onResponse(fy0 call, fx8 response) {
                call.getClass();
                response.getClass();
                try {
                    kx8 kx8Var = response.g;
                    String strString = kx8Var != null ? kx8Var.string() : null;
                    if (strString != null && strString.length() != 0) {
                        JSONObject jSONObject = new JSONObject(strString);
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = NetManager.INSTANCE.getTAG();
                        if (AdSdkCoreKt.getDebugLog()) {
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("reportPoint onResponse " + jSONObject);
                            Log.i("CmsAdSdk_" + tag2, sb2.toString());
                        }
                        int iOptInt = jSONObject.optInt("code");
                        String strOptString = jSONObject.optString("message");
                        int i3 = i2;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        if (iOptInt == i3) {
                            xz0 xz0Var = zz0Var;
                            strOptString.getClass();
                            NetManager.reportPoint$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Success(new ReportResponse(iOptInt, strOptString), false, 0, 6, null));
                            return;
                        } else {
                            xz0 xz0Var2 = zz0Var;
                            AdError.Companion companion3 = AdError.INSTANCE;
                            strOptString.getClass();
                            NetManager.reportPoint$lambda$0$resumeOnce(atomicBoolean2, xz0Var2, new CoroutineResult.Failure(companion3.create(iOptInt, strOptString), false, 2, null));
                            return;
                        }
                    }
                    NetManager.reportPoint$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.POINT_DATA_EMPTY), false, 2, null));
                } catch (Exception e) {
                    NetManager.reportPoint$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.POINT_THROW_ERROR, e), false, 2, null));
                }
            }
        });
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    public final void startAutoRequest() {
        AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
        AdServiceConfig adServiceConfig = adSdkCore.getAdServiceConfig();
        if (!(adServiceConfig != null ? adServiceConfig.getPollingQuery() : true)) {
            stopAutoRequest();
            return;
        }
        AdServiceConfig adServiceConfig2 = adSdkCore.getAdServiceConfig();
        checkCacheTime = adServiceConfig2 != null ? adServiceConfig2.getPollingHeartbeat() : 3600000L;
        Logger.Companion companion = Logger.INSTANCE;
        String str = TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "config轮训开启 checkCacheTime：", sb);
            sbK.append(checkCacheTime);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        xh5 xh5Var = autoRequestJob;
        if (xh5Var == null || !xh5Var.isActive()) {
            autoRequestJob = ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass2(null), 3);
        }
    }

    public final void stopAutoRequest() {
        xh5 xh5Var = autoRequestJob;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        autoRequestJob = null;
    }
}
