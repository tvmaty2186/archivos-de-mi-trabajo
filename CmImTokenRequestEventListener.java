package com.crazymaple.im.client;

import androidx.core.app.NotificationCompat;
import defpackage.fy0;
import defpackage.nc3;
import defpackage.ou8;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010 \u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J9\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0019J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0019¨\u00060"}, d2 = {"Lcom/crazymaple/im/client/CmImTokenRequestEventListener;", "Lnc3;", "Lcom/crazymaple/im/client/CmImTokenRequestTiming;", "timing", "<init>", "(Lcom/crazymaple/im/client/CmImTokenRequestTiming;)V", "Lfy0;", NotificationCompat.CATEGORY_CALL, "", "domainName", "", "dnsStart", "(Lfy0;Ljava/lang/String;)V", "", "Ljava/net/InetAddress;", "inetAddressList", "dnsEnd", "(Lfy0;Ljava/lang/String;Ljava/util/List;)V", "Ljava/net/InetSocketAddress;", "inetSocketAddress", "Ljava/net/Proxy;", "proxy", "connectStart", "(Lfy0;Ljava/net/InetSocketAddress;Ljava/net/Proxy;)V", "secureConnectStart", "(Lfy0;)V", "Lokhttp3/d;", "handshake", "secureConnectEnd", "(Lfy0;Lokhttp3/d;)V", "Lokhttp3/Protocol;", "protocol", "connectEnd", "(Lfy0;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;)V", "Ljava/io/IOException;", "ioe", "connectFailed", "(Lfy0;Ljava/net/InetSocketAddress;Ljava/net/Proxy;Lokhttp3/Protocol;Ljava/io/IOException;)V", "requestHeadersStart", "Lou8;", "request", "requestHeadersEnd", "(Lfy0;Lou8;)V", "", "byteCount", "requestBodyEnd", "(Lfy0;J)V", "responseHeadersStart", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImTokenRequestEventListener extends nc3 {
    public final CmImTokenRequestTiming a;

    public CmImTokenRequestEventListener(@NotNull CmImTokenRequestTiming cmImTokenRequestTiming) {
        cmImTokenRequestTiming.getClass();
        this.a = cmImTokenRequestTiming;
    }

    @Override // defpackage.nc3
    public void connectEnd(@NotNull fy0 call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol) {
        call.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.a.markConnectEnded(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void connectFailed(@NotNull fy0 call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException ioe) {
        call.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        ioe.getClass();
        this.a.markConnectEnded(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void connectStart(@NotNull fy0 call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        call.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
        this.a.markConnectStarted(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void dnsEnd(@NotNull fy0 call, @NotNull String domainName, @NotNull List<? extends InetAddress> inetAddressList) {
        call.getClass();
        domainName.getClass();
        inetAddressList.getClass();
        this.a.markDnsEnded(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void dnsStart(@NotNull fy0 call, @NotNull String domainName) {
        call.getClass();
        domainName.getClass();
        this.a.markDnsStarted(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void requestBodyEnd(@NotNull fy0 call, long byteCount) {
        call.getClass();
        this.a.markRequestBodyEnded(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void requestHeadersEnd(@NotNull fy0 call, @NotNull ou8 request) {
        call.getClass();
        request.getClass();
        this.a.markRequestHeadersEnded(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void requestHeadersStart(@NotNull fy0 call) {
        call.getClass();
        this.a.markRequestHeadersStarted(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void responseHeadersStart(@NotNull fy0 call) {
        call.getClass();
        this.a.markResponseHeadersStarted(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void secureConnectEnd(@NotNull fy0 call, @Nullable okhttp3.d handshake) {
        call.getClass();
        this.a.markSecureConnectEnded(System.nanoTime());
    }

    @Override // defpackage.nc3
    public void secureConnectStart(@NotNull fy0 call) {
        call.getClass();
        this.a.markSecureConnectStarted(System.nanoTime());
    }
}
