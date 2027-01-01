package okhttp3.internal.http;

import defpackage.ex8;
import defpackage.fx8;
import defpackage.hn8;
import defpackage.kx8;
import defpackage.n35;
import defpackage.nd3;
import defpackage.ou8;
import defpackage.r35;
import defpackage.sa2;
import defpackage.tu8;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lr35;", "", "forWebSocket", "<init>", "(Z)V", "", "code", "shouldIgnoreAndWaitForRealResponse", "(I)Z", "Ln35;", "chain", "Lfx8;", "intercept", "(Ln35;)Lfx8;", "Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CallServerInterceptor implements r35 {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0 A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00de A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7 A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0123 A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014f A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x015a A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0160 A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0182 A[Catch: IOException -> 0x00b5, TryCatch #2 {IOException -> 0x00b5, blocks: (B:39:0x00a7, B:41:0x00b0, B:44:0x00b8, B:46:0x00de, B:48:0x00e7, B:49:0x00ea, B:50:0x010a, B:54:0x0115, B:56:0x0132, B:58:0x0145, B:65:0x015a, B:67:0x0160, B:71:0x016d, B:73:0x0182, B:74:0x018a, B:75:0x0194, B:60:0x014f, B:55:0x0123), top: B:86:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.r35
    @NotNull
    public fx8 intercept(@NotNull n35 chain) throws Throwable {
        ex8 responseHeaders;
        fx8 fx8VarC;
        int iM;
        fx8 fx8VarC2;
        ou8 ou8VarG0;
        kx8 kx8VarD;
        long jContentLength;
        boolean z;
        chain.getClass();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange exchange = realInterceptorChain.getExchange();
        exchange.getClass();
        ou8 request = realInterceptorChain.getRequest();
        tu8 tu8Var = request.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        try {
            exchange.writeRequestHeaders(request);
            if (!HttpMethod.permitsRequestBody(request.b) || tu8Var == null) {
                exchange.noRequestBody();
                responseHeaders = null;
            } else {
                if ("100-continue".equalsIgnoreCase(request.c.c("Expect"))) {
                    exchange.flushRequest();
                    responseHeaders = exchange.readResponseHeaders(true);
                    try {
                        exchange.responseHeadersStart();
                        z = false;
                    } catch (IOException e) {
                        e = e;
                        if ((e instanceof ConnectionShutdownException) || !exchange.getHasFailure()) {
                            throw e;
                        }
                        if (responseHeaders == null) {
                            try {
                                responseHeaders = exchange.readResponseHeaders(false);
                                responseHeaders.getClass();
                                if (z2) {
                                    exchange.responseHeadersStart();
                                    z2 = false;
                                }
                            } catch (IOException e2) {
                                if (e == null) {
                                    throw e2;
                                }
                                nd3.a(e, e2);
                                throw e;
                            }
                        }
                        responseHeaders.p(request);
                        responseHeaders.g(exchange.getConnection().getHandshake());
                        responseHeaders.q(jCurrentTimeMillis);
                        responseHeaders.n(System.currentTimeMillis());
                        fx8VarC = responseHeaders.c();
                        iM = fx8VarC.m();
                        if (shouldIgnoreAndWaitForRealResponse(iM)) {
                            ex8 responseHeaders2 = exchange.readResponseHeaders(false);
                            responseHeaders2.getClass();
                            if (z2) {
                                exchange.responseHeadersStart();
                            }
                            responseHeaders2.p(request);
                            responseHeaders2.g(exchange.getConnection().getHandshake());
                            responseHeaders2.q(jCurrentTimeMillis);
                            responseHeaders2.n(System.currentTimeMillis());
                            fx8VarC = responseHeaders2.c();
                            iM = fx8VarC.m();
                        }
                        exchange.responseHeadersEnd(fx8VarC);
                        if (this.forWebSocket) {
                            ex8 ex8VarY = fx8VarC.Y();
                            ex8VarY.b(exchange.openResponseBody(fx8VarC));
                            fx8VarC2 = ex8VarY.c();
                        } else {
                            ex8 ex8VarY2 = fx8VarC.Y();
                            ex8VarY2.b(exchange.openResponseBody(fx8VarC));
                            fx8VarC2 = ex8VarY2.c();
                        }
                        ou8VarG0 = fx8VarC2.g0();
                        ou8VarG0.getClass();
                        if ("close".equalsIgnoreCase(ou8VarG0.c.c("Connection"))) {
                            exchange.noNewExchangesOnConnection();
                        } else {
                            exchange.noNewExchangesOnConnection();
                        }
                        if (iM != 204) {
                            kx8VarD = fx8VarC2.d();
                            if (kx8VarD != null) {
                                jContentLength = kx8VarD.getContentLength();
                            } else {
                                jContentLength = -1;
                            }
                            if (jContentLength > 0) {
                                StringBuilder sb = new StringBuilder("HTTP ");
                                sb.append(iM);
                                sb.append(" had non-zero Content-Length: ");
                                kx8 kx8VarD2 = fx8VarC2.d();
                                sb.append(kx8VarD2 != null ? Long.valueOf(kx8VarD2.getContentLength()) : null);
                                throw new ProtocolException(sb.toString());
                            }
                        } else {
                            kx8VarD = fx8VarC2.d();
                            if (kx8VarD != null) {
                                jContentLength = kx8VarD.getContentLength();
                            } else {
                                jContentLength = -1;
                            }
                            if (jContentLength > 0) {
                                StringBuilder sb2 = new StringBuilder("HTTP ");
                                sb2.append(iM);
                                sb2.append(" had non-zero Content-Length: ");
                                kx8 kx8VarD3 = fx8VarC2.d();
                                sb2.append(kx8VarD3 != null ? Long.valueOf(kx8VarD3.getContentLength()) : null);
                                throw new ProtocolException(sb2.toString());
                            }
                        }
                        return fx8VarC2;
                    }
                } else {
                    z = true;
                    responseHeaders = null;
                }
                try {
                    if (responseHeaders != null) {
                        exchange.noRequestBody();
                        if (!exchange.getConnection().isMultiplexed$okhttp()) {
                            exchange.noNewExchangesOnConnection();
                        }
                    } else if (tu8Var.isDuplex()) {
                        exchange.flushRequest();
                        tu8Var.writeTo(sa2.c(exchange.createRequestBody(request, true)));
                    } else {
                        hn8 hn8VarC = sa2.c(exchange.createRequestBody(request, false));
                        tu8Var.writeTo(hn8VarC);
                        hn8VarC.close();
                    }
                    z2 = z;
                } catch (IOException e3) {
                    e = e3;
                    z2 = z;
                    if (e instanceof ConnectionShutdownException) {
                        throw e;
                    }
                    throw e;
                }
            }
            if (tu8Var == null || !tu8Var.isDuplex()) {
                exchange.finishRequest();
            }
            e = null;
        } catch (IOException e4) {
            e = e4;
            responseHeaders = null;
        }
        if (responseHeaders == null) {
            responseHeaders = exchange.readResponseHeaders(false);
            responseHeaders.getClass();
            if (z2) {
                exchange.responseHeadersStart();
                z2 = false;
            }
        }
        responseHeaders.p(request);
        responseHeaders.g(exchange.getConnection().getHandshake());
        responseHeaders.q(jCurrentTimeMillis);
        responseHeaders.n(System.currentTimeMillis());
        fx8VarC = responseHeaders.c();
        iM = fx8VarC.m();
        if (shouldIgnoreAndWaitForRealResponse(iM)) {
            ex8 responseHeaders3 = exchange.readResponseHeaders(false);
            responseHeaders3.getClass();
            if (z2) {
                exchange.responseHeadersStart();
            }
            responseHeaders3.p(request);
            responseHeaders3.g(exchange.getConnection().getHandshake());
            responseHeaders3.q(jCurrentTimeMillis);
            responseHeaders3.n(System.currentTimeMillis());
            fx8VarC = responseHeaders3.c();
            iM = fx8VarC.m();
        }
        exchange.responseHeadersEnd(fx8VarC);
        if (this.forWebSocket || iM != 101) {
            ex8 ex8VarY3 = fx8VarC.Y();
            ex8VarY3.b(exchange.openResponseBody(fx8VarC));
            fx8VarC2 = ex8VarY3.c();
        } else {
            ex8 ex8VarY4 = fx8VarC.Y();
            ex8VarY4.b(Util.EMPTY_RESPONSE);
            fx8VarC2 = ex8VarY4.c();
        }
        ou8VarG0 = fx8VarC2.g0();
        ou8VarG0.getClass();
        if ("close".equalsIgnoreCase(ou8VarG0.c.c("Connection")) || "close".equalsIgnoreCase(fx8.p(fx8VarC2, "Connection"))) {
            exchange.noNewExchangesOnConnection();
        }
        if (iM != 204 || iM == 205) {
            kx8VarD = fx8VarC2.d();
            if (kx8VarD != null) {
                jContentLength = kx8VarD.getContentLength();
            } else {
                jContentLength = -1;
            }
            if (jContentLength > 0) {
                StringBuilder sb3 = new StringBuilder("HTTP ");
                sb3.append(iM);
                sb3.append(" had non-zero Content-Length: ");
                kx8 kx8VarD4 = fx8VarC2.d();
                sb3.append(kx8VarD4 != null ? Long.valueOf(kx8VarD4.getContentLength()) : null);
                throw new ProtocolException(sb3.toString());
            }
        }
        return fx8VarC2;
    }
}
