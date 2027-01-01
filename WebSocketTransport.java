package com.crazymaple.im.client;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.abc;
import defpackage.aw0;
import defpackage.en1;
import defpackage.fx8;
import defpackage.id7;
import defpackage.jd7;
import defpackage.mu8;
import defpackage.mw2;
import defpackage.mx2;
import defpackage.ou8;
import defpackage.upb;
import defpackage.vpb;
import defpackage.zh4;
import defpackage.zpb;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.ws.RealWebSocket;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\fJ\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/crazymaple/im/client/WebSocketTransport;", "", "", "endpoint", "Lcom/crazymaple/im/client/Options;", "opts", "Lcom/crazymaple/im/client/WebSocketTransportListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;Lcom/crazymaple/im/client/WebSocketTransportListener;)V", "", "connect", "()V", "", "data", "", "send", "([B)Z", "", "code", "reason", "close", "(ILjava/lang/String;)V", "cancel", "shutdown", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WebSocketTransport {
    public static final /* synthetic */ int g = 0;
    public final String a;
    public final Options b;
    public final WebSocketTransportListener c;
    public RealWebSocket d;
    public jd7 e;
    public boolean f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/im/client/WebSocketTransport$Companion;", "", "", "NORMAL_CLOSURE_STATUS", "I", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new Companion(null);
    }

    public WebSocketTransport(@NotNull String str, @NotNull Options options, @NotNull WebSocketTransportListener webSocketTransportListener) {
        str.getClass();
        options.getClass();
        webSocketTransportListener.getClass();
        this.a = str;
        this.b = options;
        this.c = webSocketTransportListener;
    }

    public final void cancel() {
        try {
            RealWebSocket realWebSocket = this.d;
            if (realWebSocket != null) {
                realWebSocket.cancel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void close(int code, @Nullable String reason) {
        try {
            RealWebSocket realWebSocket = this.d;
            if (realWebSocket != null) {
                realWebSocket.close(code, reason);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void connect() throws IllegalAccessException, InvocationTargetException {
        en1 en1Var;
        mw2 mw2Var;
        ArrayList arrayList = new ArrayList(20);
        Options options = this.b;
        Map<String, String> headers = options.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                key.getClass();
                value.getClass();
                abc.p(key);
                abc.s(value, key);
                arrayList.add(key);
                arrayList.add(StringsKt.x0(value).toString());
            }
        }
        mu8 mu8Var = new mu8();
        mu8Var.h(this.a);
        Object[] objArr = 0;
        mu8Var.c = new zh4((String[]) arrayList.toArray(new String[0])).i();
        mu8Var.a("Sec-WebSocket-Protocol", "centrifuge-protobuf");
        ou8 ou8VarB = mu8Var.b();
        RealWebSocket realWebSocket = this.d;
        if (realWebSocket != null) {
            realWebSocket.cancel();
        }
        jd7 jd7Var = this.e;
        if (jd7Var == null || !this.f) {
            jd7Var = null;
        }
        jd7 l = options.getL();
        id7 id7VarB = l != null ? l.b() : new id7();
        if (l == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            id7VarB.a(15L, timeUnit);
            id7VarB.d(15L, timeUnit);
            id7VarB.x = Util.checkDuration("timeout", 25L, timeUnit);
        }
        final Dns p = options.getP();
        if (p != null) {
            mx2 mx2Var = new mx2() { // from class: com.crazymaple.im.client.WebSocketTransport$connect$2$1
                @Override // defpackage.mx2
                @NotNull
                public List<InetAddress> lookup(@NotNull String hostname) {
                    hostname.getClass();
                    return p.resolve(hostname);
                }
            };
            if (mx2Var != id7VarB.l) {
                id7VarB.C = null;
            }
            id7VarB.l = mx2Var;
        }
        SSLSocketFactory q = options.getQ();
        if (q != null) {
            X509TrustManager r = options.getR();
            if (r != null) {
                id7VarB.e(q, r);
            } else {
                id7.class.getMethod("setSslSocketFactoryOrNull$okhttp", SSLSocketFactory.class).invoke(id7VarB, q);
            }
        }
        HostnameVerifier s = options.getS();
        if (s != null) {
            id7VarB.b(s);
        }
        Proxy m = options.getM();
        if (m != null) {
            id7VarB.c(m);
            String n = options.getN();
            String o = options.getO();
            if (n != null && o != null) {
                zpb zpbVar = new zpb(n, o, objArr == true ? 1 : 0);
                if (zpbVar != id7VarB.o) {
                    id7VarB.C = null;
                }
                id7VarB.o = zpbVar;
            }
        }
        jd7 jd7Var2 = new jd7(id7VarB);
        this.e = jd7Var2;
        this.f = l == null;
        this.d = jd7Var2.c(ou8VarB, new vpb() { // from class: com.crazymaple.im.client.WebSocketTransport.connect.5
            @Override // defpackage.vpb
            public void onClosed(@NotNull upb webSocket, int code, @NotNull String reason) {
                webSocket.getClass();
                reason.getClass();
                WebSocketTransport.this.c.onClosed(code, reason);
            }

            @Override // defpackage.vpb
            public void onClosing(@NotNull upb webSocket, int code, @NotNull String reason) {
                webSocket.getClass();
                reason.getClass();
                super.onClosing(webSocket, code, reason);
                webSocket.close(1000, null);
            }

            @Override // defpackage.vpb
            public void onFailure(@NotNull upb webSocket, @NotNull Throwable t, @Nullable fx8 response) {
                webSocket.getClass();
                t.getClass();
                WebSocketTransport.this.c.onFailure(t, response != null ? Integer.valueOf(response.d) : null);
            }

            @Override // defpackage.vpb
            public void onMessage(@NotNull upb webSocket, @NotNull ByteString bytes) {
                webSocket.getClass();
                bytes.getClass();
                WebSocketTransport.this.c.onMessage(bytes.toByteArray());
            }

            @Override // defpackage.vpb
            public void onOpen(@NotNull upb webSocket, @NotNull fx8 response) {
                webSocket.getClass();
                response.getClass();
                WebSocketTransport.this.c.onOpen();
            }
        });
        if (jd7Var != null && (mw2Var = jd7Var.a) != null) {
            ((ThreadPoolExecutor) mw2Var.a()).shutdown();
        }
        if (jd7Var == null || (en1Var = jd7Var.b) == null) {
            return;
        }
        en1Var.a.evictAll();
    }

    public final boolean send(@NotNull byte[] data) {
        data.getClass();
        try {
            RealWebSocket realWebSocket = this.d;
            if (realWebSocket != null) {
                aw0 aw0Var = ByteString.Companion;
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                aw0Var.getClass();
                if (realWebSocket.send(new ByteString(Arrays.copyOf(bArrCopyOf, bArrCopyOf.length)))) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final void shutdown() {
        jd7 jd7Var = this.e;
        if (jd7Var == null || !this.f) {
            return;
        }
        try {
            ((ThreadPoolExecutor) jd7Var.a.a()).shutdown();
            jd7Var.b.a.evictAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
