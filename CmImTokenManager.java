package com.crazymaple.im.core;

import android.content.Context;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.client.CmImApiClient;
import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.im.token.CmImReconnectIntervalStore;
import com.crazymaple.im.token.CmImTokenStore;
import com.crazymaple.im.token.CmImTokens;
import com.crazymaple.im.tracking.f;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.ij6;
import defpackage.jg8;
import defpackage.wb0;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001:\u00011Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00152\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0004\b\u001e\u0010\u001dJ#\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0004\b\"\u0010\u001dJ#\u0010#\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0004\b#\u0010\u001dJ\u0015\u0010$\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b%\u0010!J\u0015\u0010&\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b&\u0010!J\u001f\u0010(\u001a\u00020\u00152\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000f¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0015¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0015¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020\u0015¢\u0006\u0004\b-\u0010+J\u0011\u00100\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/crazymaple/im/core/CmImTokenManager;", "", "Lcom/crazymaple/im/core/CmImTokenApi;", "api", "Lkotlin/Function1;", "Lcom/crazymaple/im/core/CmImTokenStorage;", "storageFactory", "Lcom/crazymaple/im/core/CmImAutoRefreshScheduler;", "autoRefreshScheduler", "Lcom/crazymaple/im/core/CmImTokenClock;", "clock", "Lcom/crazymaple/im/token/CmImReconnectIntervalStore;", "reconnectIntervalStoreFactory", "Lcom/crazymaple/im/core/CmImGetTokenRetryScheduler;", "getTokenRetryScheduler", "Lkotlin/Function0;", "", "initialGetTokenRetryDelayMillis", "<init>", "(Lcom/crazymaple/im/core/CmImTokenApi;Lkotlin/jvm/functions/Function1;Lcom/crazymaple/im/core/CmImAutoRefreshScheduler;Lcom/crazymaple/im/core/CmImTokenClock;Lkotlin/jvm/functions/Function1;Lcom/crazymaple/im/core/CmImGetTokenRetryScheduler;Lkotlin/jvm/functions/Function0;)V", "Lcom/crazymaple/im/token/CmImTokens;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setTokenUpdateListener", "(Lkotlin/jvm/functions/Function1;)V", "context", "Lcom/crazymaple/im/callback/ResultCallback;", "callback", "requestUserToken", "(Ljava/lang/Object;Lcom/crazymaple/im/callback/ResultCallback;)V", "refreshToken", "ensureAccessToken", "logForegroundTokenState", "(Ljava/lang/Object;)V", "ensureInitialConnectTokens", "ensureReconnectTokens", "clear", "invalidateCachedTokens", "onAppForeground", "onStateChanged", "onAppBackground", "(Lkotlin/jvm/functions/Function0;)V", "onAppForegroundStarted", "()V", "onNetworkAvailable", "stopAutoRefresh", "estimatedServerNowMillis$module_im_release", "()Ljava/lang/Long;", "estimatedServerNowMillis", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImTokenManager {
    public final CmImTokenApi a;
    public final Function1 b;
    public final CmImAutoRefreshScheduler c;
    public final CmImTokenClock d;
    public final Function1 e;
    public final CmImGetTokenRetryScheduler f;
    public final Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wb0 f775i;
    public GetTokenRequest j;
    public boolean k;
    public long l;
    public final Object m;
    public CmImAutoRefreshTask n;
    public final Object o;
    public final LinkedHashMap p;
    public final LinkedHashMap q;
    public volatile UserTokenReceipt r;
    public volatile UserTokenCache s;
    public volatile Function1 t;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/crazymaple/im/core/CmImTokenManager$Companion;", "", "", "AUTO_REFRESH_LEAD_SECONDS", "J", "DEFAULT_MAX_GET_TOKEN_RETRY_INTERVAL_MILLIS", "", "GET_TOKEN_CANCELLED_ERROR_MESSAGE", "Ljava/lang/String;", "GET_TOKEN_RETRY_MAX_BUFFER_MILLIS", "MAX_GET_TOKEN_RETRY_DELAY_MILLIS", "MIN_GET_TOKEN_RETRY_DELAY_MILLIS", "NANOS_PER_MILLISECOND", "NANOS_PER_SECOND", "TAG", "TIME_FORMAT_PATTERN", "TOKEN_REQUEST_CANCELLED_ERROR_MESSAGE", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new Companion(null);
    }

    public CmImTokenManager(@NotNull CmImTokenApi cmImTokenApi, @NotNull Function1<Object, ? extends CmImTokenStorage> function1, @NotNull CmImAutoRefreshScheduler cmImAutoRefreshScheduler, @NotNull CmImTokenClock cmImTokenClock, @NotNull Function1<Object, CmImReconnectIntervalStore> function2, @NotNull CmImGetTokenRetryScheduler cmImGetTokenRetryScheduler, @NotNull Function0<Long> function0) {
        cmImTokenApi.getClass();
        function1.getClass();
        cmImAutoRefreshScheduler.getClass();
        cmImTokenClock.getClass();
        function2.getClass();
        cmImGetTokenRetryScheduler.getClass();
        function0.getClass();
        this.a = cmImTokenApi;
        this.b = function1;
        this.c = cmImAutoRefreshScheduler;
        this.d = cmImTokenClock;
        this.e = function2;
        this.f = cmImGetTokenRetryScheduler;
        this.g = function0;
        this.f774h = new Object();
        this.f775i = new wb0();
        this.k = true;
        this.m = new Object();
        this.o = new Object();
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
    }

    public static TokenReceipt E(CmImTokens cmImTokens) {
        if (cmImTokens.getReceivedServerUnix() <= 0 || cmImTokens.getReceivedMonotonicNanos() <= 0) {
            return null;
        }
        return new TokenReceipt(cmImTokens.getReceivedServerUnix(), cmImTokens.getReceivedMonotonicNanos(), cmImTokens.getReceivedServerTimeAtReceiptMs());
    }

    public static final void access$handleGetTokenSuccess(CmImTokenManager cmImTokenManager, GetTokenRequest getTokenRequest, CmImTokens cmImTokens) {
        IOException iOException;
        boolean z;
        boolean z2;
        cmImTokenManager.getClass();
        if (!cmImTokens.hasAccessToken()) {
            iOException = new IOException("missing access token");
        } else if (!cmImTokens.hasSessionToken()) {
            iOException = new IOException("missing session token");
        } else if (StringsKt.V(cmImTokens.endpoint)) {
            iOException = new IOException("missing websocket endpoint");
        } else {
            long jI = cmImTokenManager.i(cmImTokens);
            if (cmImTokens.accessExpUnix <= jI) {
                iOException = new IOException("received expired access token");
            } else {
                iOException = cmImTokens.sessionExpUnix <= jI ? new IOException("received expired session token") : null;
            }
        }
        if (iOException != null) {
            ClientLogger.d("CMS_IM_LOG", "token timeout rejected error=" + iOException.getMessage() + ", accessExpUnix=" + cmImTokens.accessExpUnix);
            cmImTokenManager.l(getTokenRequest, iOException);
            return;
        }
        synchronized (cmImTokenManager.f774h) {
            try {
                z = false;
                if (cmImTokenManager.m(getTokenRequest)) {
                    cmImTokenManager.t(getTokenRequest.getContext(), cmImTokens, getTokenRequest.getUserKey());
                    if (cmImTokenManager.m(getTokenRequest)) {
                        z2 = true;
                        if (cmImTokenManager.k) {
                            cmImTokenManager.b(getTokenRequest.getContext(), cmImTokens);
                            z = true;
                        } else {
                            getTokenRequest.setPaused(true);
                            z2 = false;
                            z = true;
                        }
                    } else {
                        cmImTokenManager.g(getTokenRequest.getContext(), cmImTokens, getTokenRequest.getUserKey());
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            cmImTokenManager.e(getTokenRequest);
            return;
        }
        if (!z2) {
            ClientLogger.d("CMS_IM_LOG", "requestUserToken success cached while app is background");
            return;
        }
        AtomicBoolean atomicBoolean = f.a;
        f.d(cmImTokens.trackingReportEnabled);
        long monotonicNanos = cmImTokenManager.d.getMonotonicNanos() - getTokenRequest.getStartedNanos();
        if (monotonicNanos < 0) {
            monotonicNanos = 0;
        }
        f.f("get_token", f.b(monotonicNanos / 1000000, "cost_ms"));
        r(cmImTokenManager.C(getTokenRequest), cmImTokens);
    }

    public static final void access$handleRefreshTokenSuccess(CmImTokenManager cmImTokenManager, Object obj, CmImTokens cmImTokens, RefreshTokenRequest refreshTokenRequest, long j) {
        boolean z;
        cmImTokenManager.getClass();
        IOException iOException = (!cmImTokens.hasAccessToken() || cmImTokens.accessExpUnix > cmImTokenManager.i(cmImTokens)) ? null : new IOException("received expired access token");
        if (iOException != null) {
            w("token_refresh", iOException);
            s(iOException, cmImTokenManager.D(refreshTokenRequest.getCallbackKey()));
            return;
        }
        synchronized (cmImTokenManager.f774h) {
            try {
                z = true;
                if (refreshTokenRequest.getGeneration() == cmImTokenManager.l && Intrinsics.b(refreshTokenRequest.getUserKey(), h())) {
                    cmImTokenManager.t(obj, cmImTokens, refreshTokenRequest.getUserKey());
                    if (!(refreshTokenRequest.getGeneration() == cmImTokenManager.l && Intrinsics.b(refreshTokenRequest.getUserKey(), h()))) {
                        cmImTokenManager.g(obj, cmImTokens, refreshTokenRequest.getUserKey());
                        z = false;
                    } else if (cmImTokenManager.k) {
                        cmImTokenManager.b(obj, cmImTokens);
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            s(new IOException("token request cancelled"), cmImTokenManager.D(refreshTokenRequest.getCallbackKey()));
            return;
        }
        AtomicBoolean atomicBoolean = f.a;
        f.d(cmImTokens.trackingReportEnabled);
        long monotonicNanos = cmImTokenManager.d.getMonotonicNanos() - j;
        if (monotonicNanos < 0) {
            monotonicNanos = 0;
        }
        f.f("token_refresh", f.b(monotonicNanos / 1000000, "refresh_ms"));
        Iterator it = cmImTokenManager.D(refreshTokenRequest.getCallbackKey()).iterator();
        while (it.hasNext()) {
            try {
                ((ResultCallback) it.next()).onSuccess(cmImTokens);
            } catch (Exception e) {
                ClientLogger.d("CMS_IM_LOG", "refreshToken success callback fail error=" + e.getMessage());
            }
        }
    }

    public static final boolean access$isCurrentGetTokenRequest(CmImTokenManager cmImTokenManager, GetTokenRequest getTokenRequest) {
        boolean zM;
        synchronized (cmImTokenManager.f774h) {
            zM = cmImTokenManager.m(getTokenRequest);
        }
        return zM;
    }

    public static final /* synthetic */ void access$reportTokenError(CmImTokenManager cmImTokenManager, String str, Throwable th) {
        cmImTokenManager.getClass();
        w(str, th);
    }

    public static final void access$runAutoRefreshIfForeground(CmImTokenManager cmImTokenManager, Object obj) {
        synchronized (cmImTokenManager.f774h) {
            if (cmImTokenManager.k) {
                ClientLogger.d("CMS_IM_LOG", "autoRefresh scheduled auto refresh start");
                cmImTokenManager.u(obj);
                Unit unit = Unit.a;
            }
        }
    }

    public static final CmImTokens access$withRefreshFallback(CmImTokenManager cmImTokenManager, CmImTokens cmImTokens, String str) {
        cmImTokenManager.getClass();
        String str2 = cmImTokens.accessToken;
        String str3 = cmImTokens.sessionToken;
        long j = cmImTokens.accessExpUnix;
        long j2 = cmImTokens.sessionExpUnix;
        String str4 = cmImTokens.endpoint;
        return new CmImTokens(str2, str3, j, j2, StringsKt.V(str4) ? str : str4, cmImTokens.trackingReportEnabled, cmImTokens.maxReconnectIntervalMs).markReceived$module_im_release(cmImTokens.getReceivedServerUnix(), cmImTokens.getReceivedMonotonicNanos(), cmImTokens.getReceivedServerTimeAtReceiptMs());
    }

    public static String h() {
        return CmImConfig.appId + ':' + CmImConfig.uid;
    }

    public static String k(long j) {
        if (j <= 0) {
            return "";
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(new Date(j * 1000));
        str.getClass();
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onAppBackground$default(CmImTokenManager cmImTokenManager, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function0 = null;
        }
        cmImTokenManager.onAppBackground(function0);
    }

    public static void q(Throwable th, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((ResultCallback) it.next()).onFail(th);
            } catch (Exception e) {
                ClientLogger.d("CMS_IM_LOG", "getToken failure callback fail error=" + e.getMessage());
            }
        }
    }

    public static void r(List list, CmImTokens cmImTokens) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((ResultCallback) it.next()).onSuccess(cmImTokens);
            } catch (Exception e) {
                ClientLogger.d("CMS_IM_LOG", "getToken success callback fail error=" + e.getMessage());
            }
        }
    }

    public static void s(Throwable th, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((ResultCallback) it.next()).onFail(th);
            } catch (Exception e) {
                ClientLogger.d("CMS_IM_LOG", "refreshToken failure callback fail error=" + e.getMessage());
            }
        }
    }

    public static void w(String str, Throwable th) {
        String str2;
        Regex regex = new Regex("HTTP\\s+(\\d+)", RegexOption.IGNORE_CASE);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        Integer intOrNull = null;
        MatchResult matchResultFind$default = Regex.find$default(regex, message, 0, 2, null);
        if (matchResultFind$default != null && (str2 = (String) matchResultFind$default.c().get(1)) != null) {
            intOrNull = StringsKt.toIntOrNull(str2);
        }
        AtomicBoolean atomicBoolean = f.a;
        f.a(intOrNull, str, th.getMessage());
    }

    public final void A(final GetTokenRequest getTokenRequest) {
        boolean zM;
        synchronized (this.f774h) {
            zM = m(getTokenRequest);
        }
        if (!zM) {
            e(getTokenRequest);
            return;
        }
        boolean zIsAvailable = AndroidNetworkAvailability.INSTANCE.isAvailable();
        Object obj = this.f774h;
        boolean z = true;
        if (zIsAvailable) {
            synchronized (obj) {
                if (this.j != getTokenRequest || getTokenRequest.isRequestInFlight()) {
                    z = false;
                } else {
                    getTokenRequest.setRequestInFlight(true);
                    getTokenRequest.setPaused(false);
                    getTokenRequest.setNetworkUnavailableChecks(0);
                }
            }
            if (z) {
                try {
                    this.a.requestUserToken(new ResultCallback<CmImTokens>() { // from class: com.crazymaple.im.core.CmImTokenManager$startGetTokenRequest$1
                        @Override // com.crazymaple.im.callback.ResultCallback
                        public void onFail(@NotNull Throwable error) {
                            error.getClass();
                            CmImTokenManager cmImTokenManager = this.a;
                            GetTokenRequest getTokenRequest2 = getTokenRequest;
                            if (cmImTokenManager.j(getTokenRequest2)) {
                                cmImTokenManager.l(getTokenRequest2, error);
                            }
                        }

                        @Override // com.crazymaple.im.callback.ResultCallback
                        public void onSuccess(@NotNull CmImTokens result) {
                            result.getClass();
                            CmImTokenManager cmImTokenManager = this.a;
                            GetTokenRequest getTokenRequest2 = getTokenRequest;
                            if (cmImTokenManager.j(getTokenRequest2)) {
                                try {
                                    CmImTokenManager.access$handleGetTokenSuccess(cmImTokenManager, getTokenRequest2, result);
                                } catch (Throwable th) {
                                    cmImTokenManager.l(getTokenRequest2, th);
                                }
                            }
                        }
                    });
                    return;
                } catch (Throwable th) {
                    if (j(getTokenRequest)) {
                        l(getTokenRequest, th);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        synchronized (obj) {
            if (this.j == getTokenRequest && !getTokenRequest.isRequestInFlight()) {
                int networkUnavailableChecks = getTokenRequest.getNetworkUnavailableChecks();
                getTokenRequest.setNetworkUnavailableChecks(getTokenRequest.getNetworkUnavailableChecks() + 1);
                wb0 wb0Var = this.f775i;
                long initialDelayMillis = getTokenRequest.getInitialDelayMillis();
                long maxIntervalMillis = getTokenRequest.getMaxIntervalMillis();
                long initialDelayMillis2 = getTokenRequest.getInitialDelayMillis();
                if (maxIntervalMillis < initialDelayMillis2) {
                    maxIntervalMillis = initialDelayMillis2;
                }
                wb0Var.getClass();
                long jB = wb0.b(networkUnavailableChecks, initialDelayMillis, maxIntervalMillis);
                ClientLogger.d("CMS_IM_LOG", "requestUserToken skipped because active internet network is unavailable, checkStep=" + networkUnavailableChecks + ", delayMillis=" + jB);
                z(getTokenRequest, jB);
            }
        }
    }

    public final void B(final RefreshTokenRequest refreshTokenRequest) {
        boolean zIsAvailable = AndroidNetworkAvailability.INSTANCE.isAvailable();
        Object obj = this.o;
        boolean z = true;
        if (!zIsAvailable) {
            synchronized (obj) {
                if (this.q.get(refreshTokenRequest.getCallbackKey()) == refreshTokenRequest && !refreshTokenRequest.isRequestInFlight()) {
                    int networkUnavailableChecks = refreshTokenRequest.getNetworkUnavailableChecks();
                    refreshTokenRequest.setNetworkUnavailableChecks(refreshTokenRequest.getNetworkUnavailableChecks() + 1);
                    this.f775i.getClass();
                    long jB = wb0.b(networkUnavailableChecks, 1000L, 30000L);
                    CmImGetTokenRetryTask cmImGetTokenRetryTaskSchedule = this.f.schedule(jB, new Function0<Unit>() { // from class: com.crazymaple.im.core.CmImTokenManager$scheduleRefreshTokenNetworkCheck$retryTask$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m350invoke() {
                            Object obj2 = this.this$0.o;
                            CmImTokenManager cmImTokenManager = this.this$0;
                            RefreshTokenRequest refreshTokenRequest2 = refreshTokenRequest;
                            synchronized (obj2) {
                                if (cmImTokenManager.q.get(refreshTokenRequest2.getCallbackKey()) != refreshTokenRequest2) {
                                    return;
                                }
                                refreshTokenRequest2.setRetryTask(null);
                                Unit unit = Unit.a;
                                this.this$0.B(refreshTokenRequest);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m350invoke();
                            return Unit.a;
                        }
                    });
                    synchronized (this.o) {
                        try {
                            if (this.q.get(refreshTokenRequest.getCallbackKey()) == refreshTokenRequest) {
                                refreshTokenRequest.setRetryTask(cmImGetTokenRetryTaskSchedule);
                            } else {
                                cmImGetTokenRetryTaskSchedule.cancel();
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ClientLogger.d("CMS_IM_LOG", "refreshToken skipped because active internet network is unavailable, checkStep=" + networkUnavailableChecks + ", delayMillis=" + jB);
                    return;
                }
                return;
            }
        }
        synchronized (obj) {
            if (this.q.get(refreshTokenRequest.getCallbackKey()) != refreshTokenRequest || refreshTokenRequest.isRequestInFlight()) {
                z = false;
            } else {
                refreshTokenRequest.setRequestInFlight(true);
                refreshTokenRequest.setNetworkUnavailableChecks(0);
            }
        }
        if (z) {
            CmImTokens calculationTokens = refreshTokenRequest.getCalculationTokens();
            if (calculationTokens != null) {
                long jI = i(calculationTokens);
                long j = calculationTokens.accessExpUnix - jI;
                long j2 = calculationTokens.sessionExpUnix - jI;
                long jC = c(calculationTokens);
                StringBuilder sbR = ij6.r(jI, "refreshToken api call calculation estimatedServerNowUnix=", ", estimatedServerNowTime=");
                sbR.append(k(jI));
                sbR.append(", leadSeconds=60, accessExpUnix=");
                sbR.append(calculationTokens.accessExpUnix);
                sbR.append(", accessExpTime=");
                sbR.append(k(calculationTokens.accessExpUnix));
                sbR.append(", accessRemainingSeconds=");
                sbR.append(j);
                sbR.append(", sessionExpUnix=");
                sbR.append(calculationTokens.sessionExpUnix);
                sbR.append(", sessionExpTime=");
                sbR.append(k(calculationTokens.sessionExpUnix));
                sbR.append(", sessionRemainingSeconds=");
                sbR.append(j2);
                sbR.append(", autoRefreshDelaySeconds=");
                sbR.append(jC);
                ClientLogger.d("CMS_IM_LOG", sbR.toString());
            }
            this.a.refreshToken(refreshTokenRequest.getSessionToken(), new ResultCallback<CmImTokens>() { // from class: com.crazymaple.im.core.CmImTokenManager$startRefreshTokenRequest$2
                @Override // com.crazymaple.im.callback.ResultCallback
                public void onFail(@NotNull Throwable error) {
                    error.getClass();
                    ClientLogger.d("CMS_IM_LOG", "refreshToken fail error=" + error.getMessage());
                    CmImTokenManager cmImTokenManager = this.a;
                    CmImTokenManager.access$reportTokenError(cmImTokenManager, "token_refresh", error);
                    CmImTokenManager.s(error, cmImTokenManager.D(refreshTokenRequest.getCallbackKey()));
                }

                @Override // com.crazymaple.im.callback.ResultCallback
                public void onSuccess(@NotNull CmImTokens result) {
                    result.getClass();
                    RefreshTokenRequest refreshTokenRequest2 = refreshTokenRequest;
                    String endpointFallback = refreshTokenRequest2.getEndpointFallback();
                    CmImTokenManager cmImTokenManager = this.a;
                    CmImTokenManager.access$handleRefreshTokenSuccess(cmImTokenManager, refreshTokenRequest2.getContext(), CmImTokenManager.access$withRefreshFallback(cmImTokenManager, result, endpointFallback), refreshTokenRequest2, refreshTokenRequest2.getStartedNanos());
                }
            });
        }
    }

    public final List C(GetTokenRequest getTokenRequest) {
        List listQ0;
        synchronized (this.f774h) {
            try {
                if (this.j != getTokenRequest) {
                    listQ0 = EmptyList.INSTANCE;
                } else {
                    CmImGetTokenRetryTask retryTask = getTokenRequest.getRetryTask();
                    if (retryTask != null) {
                        retryTask.cancel();
                    }
                    this.j = null;
                    listQ0 = CollectionsKt.q0(getTokenRequest.getCallbacks());
                    getTokenRequest.getCallbacks().clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listQ0;
    }

    public final List D(String str) {
        List list;
        CmImGetTokenRetryTask retryTask;
        synchronized (this.o) {
            try {
                RefreshTokenRequest refreshTokenRequest = (RefreshTokenRequest) this.q.remove(str);
                if (refreshTokenRequest != null && (retryTask = refreshTokenRequest.getRetryTask()) != null) {
                    retryTask.cancel();
                }
                list = (List) this.p.remove(str);
                if (list == null) {
                    list = EmptyList.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    public final boolean a(Object obj, CmImTokens cmImTokens) {
        boolean z;
        synchronized (this.f774h) {
            if (this.k) {
                CmImConfig.setBusinessBearerToken(cmImTokens.accessToken);
                y(obj, cmImTokens);
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void b(Object obj, CmImTokens cmImTokens) {
        if (this.k) {
            CmImConfig.setBusinessBearerToken(cmImTokens.accessToken);
            y(obj, cmImTokens);
            Function1 function1 = this.t;
            if (function1 != null) {
                function1.invoke(cmImTokens);
            }
        }
    }

    public final long c(CmImTokens cmImTokens) {
        long jI = (cmImTokens.accessExpUnix - i(cmImTokens)) - 60;
        if (jI < 0) {
            return 0L;
        }
        return jI;
    }

    public final void clear(@NotNull Object context) {
        List list;
        context.getClass();
        String strH = h();
        IOException iOException = new IOException("getToken request cancelled");
        synchronized (this.f774h) {
            try {
                this.l++;
                GetTokenRequest getTokenRequest = this.j;
                if (getTokenRequest == null) {
                    list = EmptyList.INSTANCE;
                } else {
                    CmImGetTokenRetryTask retryTask = getTokenRequest.getRetryTask();
                    if (retryTask != null) {
                        retryTask.cancel();
                    }
                    this.j = null;
                    List listQ0 = CollectionsKt.q0(getTokenRequest.getCallbacks());
                    getTokenRequest.getCallbacks().clear();
                    list = listQ0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        q(iOException, list);
        d(new IOException("token request cancelled"));
        stopAutoRefresh();
        f(strH);
        CmImConfig.setBusinessBearerToken("");
        ((CmImTokenStorage) this.b.invoke(context)).clear(strH);
        AtomicBoolean atomicBoolean = f.a;
        f.d(false);
    }

    public final void d(IOException iOException) {
        ArrayList arrayListP;
        synchronized (this.o) {
            try {
                Iterator it = this.q.values().iterator();
                while (it.hasNext()) {
                    CmImGetTokenRetryTask retryTask = ((RefreshTokenRequest) it.next()).getRetryTask();
                    if (retryTask != null) {
                        retryTask.cancel();
                    }
                }
                this.q.clear();
                arrayListP = dd1.p(this.p.values());
                this.p.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        s(iOException, arrayListP);
    }

    public final void e(GetTokenRequest getTokenRequest) {
        q(new IOException("getToken request cancelled"), C(getTokenRequest));
    }

    public final void ensureAccessToken(@NotNull Object context, @NotNull ResultCallback<CmImTokens> callback) {
        context.getClass();
        callback.getClass();
        ensureReconnectTokens(context, callback);
    }

    public final void ensureInitialConnectTokens(@NotNull Object context, @NotNull ResultCallback<CmImTokens> callback) {
        context.getClass();
        callback.getClass();
        CmImTokens cmImTokensO = o(context);
        if (cmImTokensO == null) {
            requestUserToken(context, callback);
            return;
        }
        boolean zN = n(cmImTokensO.sessionExpUnix, cmImTokensO.hasSessionToken(), cmImTokensO);
        boolean zN2 = n(cmImTokensO.accessExpUnix, cmImTokensO.hasAccessToken(), cmImTokensO);
        p("ensureInitialConnectTokens", cmImTokensO, zN2, zN);
        if (zN || zN2) {
            requestUserToken(context, callback);
        } else if (a(context, cmImTokensO)) {
            callback.onSuccess(cmImTokensO);
        } else {
            callback.onFail(new IOException("app is background"));
        }
    }

    public final void ensureReconnectTokens(@NotNull Object context, @NotNull ResultCallback<CmImTokens> callback) {
        context.getClass();
        callback.getClass();
        CmImTokens cmImTokensO = o(context);
        if (x(context, cmImTokensO, callback)) {
            return;
        }
        if (cmImTokensO == null) {
            requestUserToken(context, callback);
            return;
        }
        boolean zN = n(cmImTokensO.sessionExpUnix, cmImTokensO.hasSessionToken(), cmImTokensO);
        boolean zN2 = n(cmImTokensO.accessExpUnix, cmImTokensO.hasAccessToken(), cmImTokensO);
        p("ensureReconnectTokens", cmImTokensO, zN2, zN);
        if (zN) {
            requestUserToken(context, callback);
            return;
        }
        if (zN2) {
            v(context, cmImTokensO.sessionToken, cmImTokensO.endpoint, callback, cmImTokensO);
            return;
        }
        if (!cmImTokensO.hasAccessToken()) {
            requestUserToken(context, callback);
        } else if (a(context, cmImTokensO)) {
            callback.onSuccess(cmImTokensO);
        } else {
            callback.onFail(new IOException("app is background"));
        }
    }

    @Nullable
    public final Long estimatedServerNowMillis$module_im_release() {
        String strH = h();
        UserTokenReceipt userTokenReceipt = this.r;
        if (userTokenReceipt == null || !Intrinsics.b(userTokenReceipt.getUserKey(), strH)) {
            return null;
        }
        TokenReceipt receipt = userTokenReceipt.getReceipt();
        if (receipt.getServerTimeAtReceiptMs() <= 0) {
            return null;
        }
        long monotonicNanos = this.d.getMonotonicNanos() - receipt.getMonotonicNanos();
        if (monotonicNanos < 0 || !strH.equals(h())) {
            return null;
        }
        return Long.valueOf((monotonicNanos / 1000000) + receipt.getServerTimeAtReceiptMs());
    }

    public final void f(String str) {
        UserTokenCache userTokenCache = this.s;
        if (Intrinsics.b(userTokenCache != null ? userTokenCache.getUserKey() : null, str)) {
            this.s = null;
        }
        UserTokenReceipt userTokenReceipt = this.r;
        if (Intrinsics.b(userTokenReceipt != null ? userTokenReceipt.getUserKey() : null, str)) {
            this.r = null;
        }
    }

    public final void g(Object obj, CmImTokens cmImTokens, String str) {
        UserTokenCache userTokenCache = this.s;
        if ((userTokenCache != null ? userTokenCache.getTokens() : null) == cmImTokens && Intrinsics.b(userTokenCache.getUserKey(), str)) {
            this.s = null;
            this.r = null;
            ((CmImTokenStorage) this.b.invoke(obj)).clear(str);
        }
    }

    public final long i(CmImTokens cmImTokens) {
        UserTokenReceipt userTokenReceipt = this.r;
        TokenReceipt receipt = null;
        if (userTokenReceipt != null) {
            if (!Intrinsics.b(userTokenReceipt.getUserKey(), h())) {
                userTokenReceipt = null;
            }
            if (userTokenReceipt != null) {
                receipt = userTokenReceipt.getReceipt();
            }
        }
        TokenReceipt tokenReceiptE = E(cmImTokens);
        if (tokenReceiptE != null) {
            receipt = tokenReceiptE;
        } else if (receipt == null) {
            return this.d.getNowUnixSeconds();
        }
        long monotonicNanos = this.d.getMonotonicNanos() - receipt.getMonotonicNanos();
        if (monotonicNanos < 0) {
            monotonicNanos = 0;
        }
        return receipt.getServerUnix() + (monotonicNanos / C.NANOS_PER_SECOND);
    }

    public final void invalidateCachedTokens(@NotNull Object context) {
        context.getClass();
        String strH = h();
        synchronized (this.f774h) {
            this.l++;
            Unit unit = Unit.a;
        }
        d(new IOException("token request cancelled"));
        stopAutoRefresh();
        f(strH);
        CmImConfig.setBusinessBearerToken("");
        ((CmImTokenStorage) this.b.invoke(context)).clear(strH);
        AtomicBoolean atomicBoolean = f.a;
        f.d(false);
    }

    public final boolean j(GetTokenRequest getTokenRequest) {
        boolean z;
        synchronized (this.f774h) {
            z = false;
            if (this.j == getTokenRequest && getTokenRequest.isRequestInFlight()) {
                getTokenRequest.setRequestInFlight(false);
                z = true;
            }
        }
        return z;
    }

    public final void l(GetTokenRequest getTokenRequest, Throwable th) {
        boolean zM;
        boolean z;
        long jB;
        synchronized (this.f774h) {
            zM = m(getTokenRequest);
        }
        if (!zM) {
            e(getTokenRequest);
            return;
        }
        w("get_token", th);
        if (getTokenRequest.getMaxIntervalMillis() <= 0) {
            q(th, C(getTokenRequest));
            return;
        }
        synchronized (this.f774h) {
            if (this.j != getTokenRequest) {
                return;
            }
            int retryStep = getTokenRequest.getRetryStep();
            getTokenRequest.setRetryStep(getTokenRequest.getRetryStep() + 1);
            if (!this.k) {
                getTokenRequest.setPaused(true);
            }
            synchronized (this.f774h) {
                z = this.k;
            }
            if (!z) {
                ClientLogger.d("CMS_IM_LOG", "requestUserToken retry paused in background step=" + getTokenRequest.getRetryStep());
                return;
            }
            long initialDelayMillis = getTokenRequest.getMaxIntervalMillis() < getTokenRequest.getInitialDelayMillis() ? getTokenRequest.getInitialDelayMillis() + 1000 : getTokenRequest.getMaxIntervalMillis();
            if (retryStep == 0) {
                jB = getTokenRequest.getInitialDelayMillis();
            } else {
                wb0 wb0Var = this.f775i;
                long initialDelayMillis2 = getTokenRequest.getInitialDelayMillis();
                wb0Var.getClass();
                jB = wb0.b(retryStep, initialDelayMillis2, initialDelayMillis);
            }
            z(getTokenRequest, jB);
        }
    }

    public final void logForegroundTokenState(@NotNull Object context) {
        context.getClass();
        CmImTokens cmImTokensO = o(context);
        if (cmImTokensO == null) {
            ClientLogger.d("CMS_IM_LOG", "onAppForeground token expiry no cached token");
        } else {
            p("onAppForeground", cmImTokensO, n(cmImTokensO.accessExpUnix, cmImTokensO.hasAccessToken(), cmImTokensO), n(cmImTokensO.sessionExpUnix, cmImTokensO.hasSessionToken(), cmImTokensO));
        }
    }

    public final boolean m(GetTokenRequest getTokenRequest) {
        return this.j == getTokenRequest && Intrinsics.b(getTokenRequest.getUserKey(), h());
    }

    public final boolean n(long j, boolean z, CmImTokens cmImTokens) {
        return !z || j <= 0 || j - i(cmImTokens) <= 60;
    }

    public final CmImTokens o(Object obj) {
        String strH = h();
        UserTokenCache userTokenCache = this.s;
        if (Intrinsics.b(userTokenCache != null ? userTokenCache.getUserKey() : null, strH) && strH.equals(h())) {
            CmImTokens tokens = userTokenCache.getTokens();
            if (tokens.hasAccessToken() || tokens.hasSessionToken()) {
                AtomicBoolean atomicBoolean = f.a;
                f.d(userTokenCache.getTokens().trackingReportEnabled);
                return userTokenCache.getTokens();
            }
        }
        CmImTokens cmImTokensLoad = ((CmImTokenStorage) this.b.invoke(obj)).load(strH);
        if (cmImTokensLoad == null || !strH.equals(h())) {
            return null;
        }
        if (!cmImTokensLoad.hasAccessToken() && !cmImTokensLoad.hasSessionToken()) {
            return cmImTokensLoad;
        }
        this.s = new UserTokenCache(strH, cmImTokensLoad);
        AtomicBoolean atomicBoolean2 = f.a;
        f.d(cmImTokensLoad.trackingReportEnabled);
        return cmImTokensLoad;
    }

    public final void onAppBackground(@Nullable Function0<Unit> onStateChanged) {
        synchronized (this.f774h) {
            try {
                this.k = false;
                if (onStateChanged != null) {
                    onStateChanged.invoke();
                }
                GetTokenRequest getTokenRequest = this.j;
                if (getTokenRequest != null) {
                    CmImGetTokenRetryTask retryTask = getTokenRequest.getRetryTask();
                    if (retryTask != null) {
                        retryTask.cancel();
                    }
                    getTokenRequest.setRetryTask(null);
                    getTokenRequest.setPaused(true);
                    Unit unit = Unit.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        stopAutoRefresh();
    }

    public final void onAppForeground(@NotNull Object context) {
        context.getClass();
        onAppForegroundStarted();
        CmImTokens cmImTokensO = o(context);
        if (x(context, cmImTokensO, new CmImTokenManager$internalAutoRefreshCallback$1("foregroundGetToken")) || cmImTokensO == null || !cmImTokensO.hasAccessToken()) {
            return;
        }
        if (c(cmImTokensO) <= 0) {
            u(context);
        } else {
            y(context, cmImTokensO);
        }
    }

    public final void onAppForegroundStarted() {
        synchronized (this.f774h) {
            this.k = true;
            Unit unit = Unit.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    public final void onNetworkAvailable() {
        boolean z;
        GetTokenRequest getTokenRequest;
        Iterable iterable;
        synchronized (this.f774h) {
            try {
                z = this.k;
                getTokenRequest = this.j;
                if (getTokenRequest == null) {
                    getTokenRequest = null;
                } else {
                    if (!z || getTokenRequest.isRequestInFlight()) {
                        getTokenRequest = null;
                    }
                    if (getTokenRequest != null) {
                        CmImGetTokenRetryTask retryTask = getTokenRequest.getRetryTask();
                        if (retryTask != null) {
                            retryTask.cancel();
                        }
                        getTokenRequest.setRetryTask(null);
                        getTokenRequest.setPaused(false);
                        getTokenRequest.setNetworkUnavailableChecks(0);
                    } else {
                        getTokenRequest = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.o) {
            try {
                if (z) {
                    Collection collectionValues = this.q.values();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : collectionValues) {
                        if (!((RefreshTokenRequest) obj).isRequestInFlight()) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        RefreshTokenRequest refreshTokenRequest = (RefreshTokenRequest) obj2;
                        CmImGetTokenRetryTask retryTask2 = refreshTokenRequest.getRetryTask();
                        if (retryTask2 != null) {
                            retryTask2.cancel();
                        }
                        refreshTokenRequest.setRetryTask(null);
                        refreshTokenRequest.setNetworkUnavailableChecks(0);
                    }
                    iterable = arrayList;
                } else {
                    iterable = EmptyList.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (getTokenRequest != null) {
            A(getTokenRequest);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            B((RefreshTokenRequest) it.next());
        }
    }

    public final void p(String str, CmImTokens cmImTokens, boolean z, boolean z2) {
        long jI = i(cmImTokens);
        long j = cmImTokens.accessExpUnix - jI;
        long j2 = cmImTokens.sessionExpUnix - jI;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" token expiry nowUnix=");
        sb.append(jI);
        sb.append(", graceSeconds=60, hasAccessToken=");
        sb.append(cmImTokens.hasAccessToken());
        sb.append(", accessExpUnix=");
        sb.append(cmImTokens.accessExpUnix);
        ij6.y(sb, j, ", accessRemainingSeconds=", ", accessExpired=");
        sb.append(j <= 0);
        sb.append(", accessExpiring=");
        sb.append(z);
        sb.append(", hasSessionToken=");
        sb.append(cmImTokens.hasSessionToken());
        sb.append(", sessionExpUnix=");
        sb.append(cmImTokens.sessionExpUnix);
        ij6.y(sb, j2, ", sessionRemainingSeconds=", ", sessionExpired=");
        sb.append(j2 <= 0);
        sb.append(", sessionExpiring=");
        sb.append(z2);
        ClientLogger.d("CMS_IM_LOG", sb.toString());
    }

    public final void refreshToken(@NotNull Object context, @NotNull ResultCallback<CmImTokens> callback) {
        context.getClass();
        callback.getClass();
        CmImTokens cmImTokensO = o(context);
        if (cmImTokensO != null) {
            p("refreshToken", cmImTokensO, n(cmImTokensO.accessExpUnix, cmImTokensO.hasAccessToken(), cmImTokensO), n(cmImTokensO.sessionExpUnix, cmImTokensO.hasSessionToken(), cmImTokensO));
        }
        if (cmImTokensO != null && cmImTokensO.hasSessionToken()) {
            v(context, cmImTokensO.sessionToken, cmImTokensO.endpoint, callback, cmImTokensO);
            return;
        }
        IOException iOException = new IOException("no session_token. Request token first.");
        ClientLogger.d("CMS_IM_LOG", "refreshToken fail error=" + iOException.getMessage());
        w("token_refresh", iOException);
        callback.onFail(iOException);
    }

    public final void requestUserToken(@NotNull Object context, @NotNull ResultCallback<CmImTokens> callback) {
        Object obj;
        Long lLoad;
        context.getClass();
        callback.getClass();
        String strH = h();
        List listQ0 = EmptyList.INSTANCE;
        Object obj2 = this.f774h;
        synchronized (obj2) {
            try {
                GetTokenRequest getTokenRequest = this.j;
                boolean z = true;
                if (Intrinsics.b(getTokenRequest != null ? getTokenRequest.getUserKey() : null, strH)) {
                    getTokenRequest.getCallbacks().add(callback);
                    if (this.k && getTokenRequest.isPaused() && !getTokenRequest.isRequestInFlight()) {
                        CmImGetTokenRetryTask retryTask = getTokenRequest.getRetryTask();
                        if (retryTask != null) {
                            retryTask.cancel();
                        }
                        getTokenRequest.setRetryTask(null);
                        getTokenRequest.setPaused(false);
                        obj = obj2;
                    } else {
                        obj = obj2;
                        getTokenRequest = null;
                    }
                } else {
                    if (getTokenRequest != null) {
                        CmImGetTokenRetryTask retryTask2 = getTokenRequest.getRetryTask();
                        if (retryTask2 != null) {
                            retryTask2.cancel();
                        }
                        listQ0 = CollectionsKt.q0(getTokenRequest.getCallbacks());
                        getTokenRequest.getCallbacks().clear();
                    }
                    List list = listQ0;
                    this.l++;
                    ArrayList arrayListK = cd1.k(callback);
                    long monotonicNanos = this.d.getMonotonicNanos();
                    long jE = jg8.e(((Number) this.g.invoke()).longValue(), 1000L, 3000L);
                    CmImReconnectIntervalStore cmImReconnectIntervalStore = (CmImReconnectIntervalStore) this.e.invoke(context);
                    obj = obj2;
                    try {
                        GetTokenRequest getTokenRequest2 = new GetTokenRequest(context, strH, arrayListK, monotonicNanos, jE, (cmImReconnectIntervalStore == null || (lLoad = cmImReconnectIntervalStore.load(strH)) == null) ? 30000L : lLoad.longValue(), 0, 0, null, false, false, 1984, null);
                        this.j = getTokenRequest2;
                        getTokenRequest = getTokenRequest2;
                        listQ0 = list;
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                q(new IOException("getToken request cancelled"), listQ0);
                if (z) {
                    ClientLogger.d("CMS_IM_LOG", "requestUserToken joined in-flight request userKey=".concat(strH));
                }
                if (getTokenRequest != null) {
                    A(getTokenRequest);
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    public final void setTokenUpdateListener(@Nullable Function1<? super CmImTokens, Unit> listener) {
        this.t = listener;
    }

    public final void stopAutoRefresh() {
        synchronized (this.m) {
            CmImAutoRefreshTask cmImAutoRefreshTask = this.n;
            if (cmImAutoRefreshTask != null) {
                cmImAutoRefreshTask.cancel();
            }
            this.n = null;
            Unit unit = Unit.a;
        }
    }

    public final void t(Object obj, CmImTokens cmImTokens, String str) {
        CmImTokens cmImTokens2;
        TokenReceipt tokenReceiptE = E(cmImTokens);
        if (tokenReceiptE == null) {
            TokenReceipt tokenReceipt = new TokenReceipt(this.d.getNowUnixSeconds(), this.d.getMonotonicNanos(), 0L);
            cmImTokens2 = cmImTokens;
            cmImTokens2.markReceived$module_im_release(tokenReceipt.getServerUnix(), tokenReceipt.getMonotonicNanos(), tokenReceipt.getServerTimeAtReceiptMs());
            tokenReceiptE = tokenReceipt;
        } else {
            cmImTokens2 = cmImTokens;
        }
        this.r = new UserTokenReceipt(str, tokenReceiptE);
        this.s = new UserTokenCache(str, cmImTokens2);
        ((CmImTokenStorage) this.b.invoke(obj)).save(str, cmImTokens2);
        CmImReconnectIntervalStore cmImReconnectIntervalStore = (CmImReconnectIntervalStore) this.e.invoke(obj);
        if (cmImReconnectIntervalStore != null) {
            cmImReconnectIntervalStore.save(str, cmImTokens2.maxReconnectIntervalMs);
        }
    }

    public final void u(Object obj) {
        CmImTokens cmImTokensO = o(obj);
        if (cmImTokensO == null) {
            return;
        }
        if (n(cmImTokensO.sessionExpUnix, cmImTokensO.hasSessionToken(), cmImTokensO)) {
            requestUserToken(obj, new CmImTokenManager$internalAutoRefreshCallback$1("requestUserToken"));
        } else {
            refreshToken(obj, new CmImTokenManager$internalAutoRefreshCallback$1("refreshToken"));
        }
    }

    public final void v(Object obj, String str, String str2, ResultCallback resultCallback, CmImTokens cmImTokens) {
        RefreshTokenRequest refreshTokenRequest;
        boolean z;
        synchronized (this.f774h) {
            String strH = h();
            refreshTokenRequest = new RefreshTokenRequest(strH, this.l, this.l + ':' + strH + ':' + str, obj, str, str2, cmImTokens, this.d.getMonotonicNanos(), 0, null, false, 1792, null);
        }
        synchronized (this.o) {
            try {
                List list = (List) this.p.get(refreshTokenRequest.getCallbackKey());
                z = false;
                if (list != null) {
                    list.add(resultCallback);
                } else {
                    this.p.put(refreshTokenRequest.getCallbackKey(), cd1.k(resultCallback));
                    this.q.put(refreshTokenRequest.getCallbackKey(), refreshTokenRequest);
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            B(refreshTokenRequest);
        } else {
            ClientLogger.d("CMS_IM_LOG", "refreshToken joined in-flight request");
        }
    }

    public final boolean x(Object obj, CmImTokens cmImTokens, ResultCallback resultCallback) {
        boolean z;
        GetTokenRequest getTokenRequest = null;
        if (cmImTokens == null || n(cmImTokens.sessionExpUnix, cmImTokens.hasSessionToken(), cmImTokens) || n(cmImTokens.accessExpUnix, cmImTokens.hasAccessToken(), cmImTokens) || !cmImTokens.hasAccessToken()) {
            cmImTokens = null;
        }
        List listQ0 = EmptyList.INSTANCE;
        synchronized (this.f774h) {
            try {
                GetTokenRequest getTokenRequest2 = this.j;
                if (getTokenRequest2 == null || !Intrinsics.b(getTokenRequest2.getUserKey(), h())) {
                    z = false;
                } else {
                    getTokenRequest2.getCallbacks().add(resultCallback);
                    CmImGetTokenRetryTask retryTask = getTokenRequest2.getRetryTask();
                    if (retryTask != null) {
                        retryTask.cancel();
                    }
                    getTokenRequest2.setRetryTask(null);
                    if (cmImTokens != null && this.k) {
                        this.j = null;
                        listQ0 = CollectionsKt.q0(getTokenRequest2.getCallbacks());
                        getTokenRequest2.getCallbacks().clear();
                        b(obj, cmImTokens);
                    } else if (!this.k || getTokenRequest2.isRequestInFlight()) {
                        getTokenRequest2.setPaused(true);
                    } else {
                        getTokenRequest2.setPaused(false);
                        getTokenRequest = getTokenRequest2;
                    }
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return false;
        }
        if (!listQ0.isEmpty() && cmImTokens != null) {
            r(listQ0, cmImTokens);
            return true;
        }
        if (getTokenRequest != null) {
            A(getTokenRequest);
        }
        return true;
    }

    public final void y(final Object obj, CmImTokens cmImTokens) {
        boolean z;
        if (cmImTokens.hasAccessToken()) {
            long jC = c(cmImTokens);
            synchronized (this.f774h) {
                try {
                    if (this.k) {
                        synchronized (this.m) {
                            CmImAutoRefreshTask cmImAutoRefreshTask = this.n;
                            if (cmImAutoRefreshTask != null) {
                                cmImAutoRefreshTask.cancel();
                            }
                            this.n = null;
                            this.n = this.c.schedule(jC, obj, new Function0<Unit>() { // from class: com.crazymaple.im.core.CmImTokenManager$scheduleAutoRefresh$scheduled$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m348invoke() {
                                    CmImTokenManager.access$runAutoRefreshIfForeground(this.this$0, obj);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m348invoke();
                                    return Unit.a;
                                }
                            });
                            Unit unit = Unit.a;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                ClientLogger.d("CMS_IM_LOG", "autoRefresh schedule skipped while app is background");
                return;
            }
            StringBuilder sbR = ij6.r(jC, "autoRefresh scheduled delaySeconds=", ", accessExpUnix=");
            sbR.append(cmImTokens.accessExpUnix);
            ClientLogger.d("CMS_IM_LOG", sbR.toString());
        }
    }

    public final void z(final GetTokenRequest getTokenRequest, long j) {
        CmImGetTokenRetryTask cmImGetTokenRetryTaskSchedule = this.f.schedule(j, new Function0<Unit>() { // from class: com.crazymaple.im.core.CmImTokenManager$scheduleGetTokenRetry$retryTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m349invoke() {
                Object obj = this.this$0.f774h;
                CmImTokenManager cmImTokenManager = this.this$0;
                GetTokenRequest getTokenRequest2 = getTokenRequest;
                synchronized (obj) {
                    try {
                        if (cmImTokenManager.j != getTokenRequest2) {
                            return;
                        }
                        getTokenRequest2.setRetryTask(null);
                        boolean z = false;
                        if (cmImTokenManager.k) {
                            getTokenRequest2.setPaused(false);
                            z = true;
                        } else {
                            getTokenRequest2.setPaused(true);
                        }
                        if (z) {
                            boolean zAccess$isCurrentGetTokenRequest = CmImTokenManager.access$isCurrentGetTokenRequest(this.this$0, getTokenRequest);
                            CmImTokenManager cmImTokenManager2 = this.this$0;
                            if (zAccess$isCurrentGetTokenRequest) {
                                cmImTokenManager2.A(getTokenRequest);
                            } else {
                                cmImTokenManager2.e(getTokenRequest);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m349invoke();
                return Unit.a;
            }
        });
        synchronized (this.f774h) {
            try {
                GetTokenRequest getTokenRequest2 = this.j;
                if (getTokenRequest2 == getTokenRequest && this.k) {
                    getTokenRequest.setRetryTask(cmImGetTokenRetryTaskSchedule);
                } else {
                    if (getTokenRequest2 == getTokenRequest) {
                        getTokenRequest.setPaused(true);
                    }
                    cmImGetTokenRetryTaskSchedule.cancel();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        ClientLogger.d("CMS_IM_LOG", "requestUserToken retry scheduled step=" + getTokenRequest.getRetryStep() + ", delayMillis=" + j + ", maxIntervalMillis=" + getTokenRequest.getMaxIntervalMillis());
    }

    public CmImTokenManager() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public /* synthetic */ CmImTokenManager(CmImTokenApi cmImTokenApi, Function1 function1, CmImAutoRefreshScheduler cmImAutoRefreshScheduler, CmImTokenClock cmImTokenClock, Function1 function2, CmImGetTokenRetryScheduler cmImGetTokenRetryScheduler, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new CmImApiClientTokenApi(new CmImApiClient()) : cmImTokenApi, (i2 & 2) != 0 ? new Function1<Object, SharedPreferencesTokenStorage>() { // from class: com.crazymaple.im.core.CmImTokenManager.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final SharedPreferencesTokenStorage invoke(@NotNull Object obj) {
                obj.getClass();
                return new SharedPreferencesTokenStorage(new CmImTokenStore(obj));
            }
        } : function1, (i2 & 4) != 0 ? new ExecutorCmImAutoRefreshScheduler(null, 1, null) : cmImAutoRefreshScheduler, (i2 & 8) != 0 ? SystemCmImTokenClock.INSTANCE : cmImTokenClock, (i2 & 16) != 0 ? new Function1<Object, CmImReconnectIntervalStore>() { // from class: com.crazymaple.im.core.CmImTokenManager.2
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final CmImReconnectIntervalStore invoke(@NotNull Object obj) {
                obj.getClass();
                Context context = obj instanceof Context ? (Context) obj : null;
                if (context != null) {
                    return new CmImReconnectIntervalStore(context);
                }
                return null;
            }
        } : function2, (i2 & 32) != 0 ? new ExecutorCmImGetTokenRetryScheduler(null, 1, null) : cmImGetTokenRetryScheduler, (i2 & 64) != 0 ? new Function0<Long>() { // from class: com.crazymaple.im.core.CmImTokenManager.3
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                return Long.valueOf(Random.Default.nextLong(1000L, 3001L));
            }
        } : function0);
    }
}
