package okhttp3.internal.http;

import androidx.core.app.NotificationCompat;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.ex8;
import defpackage.fx8;
import defpackage.h19;
import defpackage.jd7;
import defpackage.kx8;
import defpackage.l57;
import defpackage.mu8;
import defpackage.n35;
import defpackage.ou8;
import defpackage.r35;
import defpackage.tu8;
import defpackage.vm4;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&¨\u0006("}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor;", "Lr35;", "Ljd7;", "client", "<init>", "(Ljd7;)V", "Ljava/io/IOException;", "e", "Lokhttp3/internal/connection/RealCall;", NotificationCompat.CATEGORY_CALL, "Lou8;", "userRequest", "", "requestSendStarted", "recover", "(Ljava/io/IOException;Lokhttp3/internal/connection/RealCall;Lou8;Z)Z", "requestIsOneShot", "(Ljava/io/IOException;Lou8;)Z", "isRecoverable", "(Ljava/io/IOException;Z)Z", "Lfx8;", "userResponse", "Lokhttp3/internal/connection/Exchange;", "exchange", "followUpRequest", "(Lfx8;Lokhttp3/internal/connection/Exchange;)Lou8;", "", TJAdUnitConstants.String.METHOD, "buildRedirectRequest", "(Lfx8;Ljava/lang/String;)Lou8;", "", "defaultDelay", "retryAfter", "(Lfx8;I)I", "Ln35;", "chain", "intercept", "(Ln35;)Lfx8;", "Ljd7;", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RetryAndFollowUpInterceptor implements r35 {
    private static final int MAX_FOLLOW_UPS = 20;

    @NotNull
    private final jd7 client;

    public RetryAndFollowUpInterceptor(@NotNull jd7 jd7Var) {
        jd7Var.getClass();
        this.client = jd7Var;
    }

    private final ou8 buildRedirectRequest(fx8 userResponse, String method) {
        String strP;
        vm4 vm4VarK;
        if (!this.client.f3396h || (strP = fx8.p(userResponse, com.alibaba.sdk.android.oss.common.utils.HttpHeaders.LOCATION)) == null || (vm4VarK = userResponse.g0().a.k(strP)) == null || (!Intrinsics.b(vm4VarK.a, userResponse.g0().a.a) && !this.client.f3397i)) {
            return null;
        }
        mu8 mu8VarB = userResponse.g0().b();
        if (HttpMethod.permitsRequestBody(method)) {
            int iM = userResponse.m();
            HttpMethod httpMethod = HttpMethod.INSTANCE;
            boolean z = httpMethod.redirectsWithBody(method) || iM == 308 || iM == 307;
            if (!httpMethod.redirectsToGet(method) || iM == 308 || iM == 307) {
                mu8VarB.f(z ? userResponse.g0().d : null, method);
            } else {
                mu8VarB.f(null, "GET");
            }
            if (!z) {
                mu8VarB.c.g("Transfer-Encoding");
                mu8VarB.c.g(com.alibaba.sdk.android.oss.common.utils.HttpHeaders.CONTENT_LENGTH);
                mu8VarB.c.g("Content-Type");
            }
        }
        if (!Util.canReuseConnectionFor(userResponse.g0().a, vm4VarK)) {
            mu8VarB.c.g("Authorization");
        }
        mu8VarB.a = vm4VarK;
        return mu8VarB.b();
    }

    private final ou8 followUpRequest(fx8 userResponse, Exchange exchange) throws IOException {
        tu8 tu8Var;
        fx8 fx8VarZ;
        RealConnection connection;
        h19 route = (exchange == null || (connection = exchange.getConnection()) == null) ? null : connection.getRoute();
        int iM = userResponse.m();
        String str = userResponse.g0().b;
        if (iM != 307 && iM != 308) {
            if (iM == 401) {
                this.client.g.getClass();
                return null;
            }
            if (iM == 421) {
                tu8 tu8Var2 = userResponse.g0().d;
                if ((tu8Var2 == null || !tu8Var2.isOneShot()) && exchange != null && exchange.isCoalescedConnection$okhttp()) {
                    exchange.getConnection().noCoalescedConnections$okhttp();
                    return userResponse.g0();
                }
            } else if (iM == 503) {
                fx8 fx8VarZ2 = userResponse.Z();
                if ((fx8VarZ2 == null || fx8VarZ2.m() != 503) && retryAfter(userResponse, Integer.MAX_VALUE) == 0) {
                    return userResponse.g0();
                }
            } else {
                if (iM == 407) {
                    route.getClass();
                    if (route.b.type() == Proxy.Type.HTTP) {
                        return this.client.o.authenticate(route, userResponse);
                    }
                    l57.v("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    return null;
                }
                if (iM != 408) {
                    switch (iM) {
                    }
                } else if (this.client.f && (((tu8Var = userResponse.g0().d) == null || !tu8Var.isOneShot()) && (((fx8VarZ = userResponse.Z()) == null || fx8VarZ.m() != 408) && retryAfter(userResponse, 0) <= 0))) {
                    return userResponse.g0();
                }
            }
            return null;
        }
        return buildRedirectRequest(userResponse, str);
    }

    private final boolean isRecoverable(IOException e, boolean requestSendStarted) {
        if (e instanceof ProtocolException) {
            return false;
        }
        if (e instanceof InterruptedIOException) {
            return (e instanceof SocketTimeoutException) && !requestSendStarted;
        }
        return (((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean recover(IOException e, RealCall call, ou8 userRequest, boolean requestSendStarted) {
        if (this.client.f) {
            return !(requestSendStarted && requestIsOneShot(e, userRequest)) && isRecoverable(e, requestSendStarted) && call.retryAfterFailure();
        }
        return false;
    }

    private final boolean requestIsOneShot(IOException e, ou8 userRequest) {
        tu8 tu8Var = userRequest.d;
        return (tu8Var != null && tu8Var.isOneShot()) || (e instanceof FileNotFoundException);
    }

    private final int retryAfter(fx8 userResponse, int defaultDelay) {
        String strP = fx8.p(userResponse, CommonGatewayClient.HEADER_RETRY_AFTER);
        if (strP == null) {
            return defaultDelay;
        }
        if (!new Regex("\\d+").matches(strP)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strP);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // defpackage.r35
    @NotNull
    public fx8 intercept(@NotNull n35 chain) throws IOException {
        fx8 fx8VarProceed;
        chain.getClass();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        ou8 request = realInterceptorChain.getRequest();
        RealCall call = realInterceptorChain.getCall();
        List listC0 = EmptyList.INSTANCE;
        int i2 = 0;
        fx8 fx8Var = null;
        while (true) {
            boolean z = true;
            while (true) {
                call.enterNetworkInterceptorExchange(request, z);
                try {
                    if (call.getCanceled()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        fx8VarProceed = realInterceptorChain.proceed(request);
                    } catch (IOException e) {
                        if (!recover(e, call, request, !(e instanceof ConnectionShutdownException))) {
                            throw Util.withSuppressed(e, listC0);
                        }
                        listC0 = CollectionsKt.c0(listC0, e);
                        call.exitNetworkInterceptorExchange$okhttp(true);
                        z = false;
                    } catch (RouteException e2) {
                        if (!recover(e2.getLastConnectException(), call, request, false)) {
                            throw Util.withSuppressed(e2.getFirstConnectException(), listC0);
                        }
                        listC0 = CollectionsKt.c0(listC0, e2.getFirstConnectException());
                        call.exitNetworkInterceptorExchange$okhttp(true);
                        z = false;
                    }
                    call.exitNetworkInterceptorExchange$okhttp(true);
                    z = false;
                } catch (Throwable th) {
                    call.exitNetworkInterceptorExchange$okhttp(true);
                    throw th;
                }
            }
            if (fx8Var != null) {
                ex8 ex8VarY = fx8VarProceed.Y();
                ex8 ex8VarY2 = fx8Var.Y();
                ex8VarY2.b(null);
                ex8VarY.l(ex8VarY2.c());
                fx8VarProceed = ex8VarY.c();
            }
            fx8Var = fx8VarProceed;
            Exchange interceptorScopedExchange = call.getInterceptorScopedExchange();
            ou8 ou8VarFollowUpRequest = followUpRequest(fx8Var, interceptorScopedExchange);
            if (ou8VarFollowUpRequest == null) {
                if (interceptorScopedExchange != null && interceptorScopedExchange.getIsDuplex()) {
                    call.timeoutEarlyExit();
                }
                call.exitNetworkInterceptorExchange$okhttp(false);
                return fx8Var;
            }
            tu8 tu8Var = ou8VarFollowUpRequest.d;
            if (tu8Var != null && tu8Var.isOneShot()) {
                call.exitNetworkInterceptorExchange$okhttp(false);
                return fx8Var;
            }
            kx8 kx8VarD = fx8Var.d();
            if (kx8VarD != null) {
                Util.closeQuietly(kx8VarD);
            }
            i2++;
            if (i2 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i2);
            }
            call.exitNetworkInterceptorExchange$okhttp(true);
            request = ou8VarFollowUpRequest;
        }
    }
}
