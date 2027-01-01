package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Protocol;
import okhttp3.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc3 {

    @NotNull
    public static final lc3 Companion = new lc3();

    @NotNull
    public static final nc3 NONE = new jc3();

    public void cacheConditionalHit(@NotNull fy0 fy0Var, @NotNull fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    public void cacheHit(@NotNull fy0 fy0Var, @NotNull fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    public void cacheMiss(@NotNull fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void callEnd(@NotNull fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void callFailed(@NotNull fy0 fy0Var, @NotNull IOException iOException) {
        fy0Var.getClass();
        iOException.getClass();
    }

    public void callStart(@NotNull fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void canceled(@NotNull fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void connectEnd(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        fy0Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
    }

    public void connectFailed(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        fy0Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
    }

    public void connectStart(fy0 fy0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        fy0Var.getClass();
        inetSocketAddress.getClass();
        proxy.getClass();
    }

    public void connectionAcquired(@NotNull fy0 fy0Var, @NotNull bn1 bn1Var) {
        fy0Var.getClass();
        bn1Var.getClass();
    }

    public void connectionReleased(@NotNull fy0 fy0Var, @NotNull bn1 bn1Var) {
        fy0Var.getClass();
        bn1Var.getClass();
    }

    public void dnsEnd(fy0 fy0Var, String str, List list) {
        fy0Var.getClass();
        str.getClass();
    }

    public void dnsStart(fy0 fy0Var, String str) {
        fy0Var.getClass();
        str.getClass();
    }

    public void proxySelectEnd(@NotNull fy0 fy0Var, @NotNull vm4 vm4Var, @NotNull List<Proxy> list) {
        fy0Var.getClass();
        vm4Var.getClass();
        list.getClass();
    }

    public void proxySelectStart(@NotNull fy0 fy0Var, @NotNull vm4 vm4Var) {
        fy0Var.getClass();
        vm4Var.getClass();
    }

    public void requestBodyEnd(fy0 fy0Var, long j) {
        fy0Var.getClass();
    }

    public void requestBodyStart(@NotNull fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void requestFailed(@NotNull fy0 fy0Var, @NotNull IOException iOException) {
        fy0Var.getClass();
        iOException.getClass();
    }

    public void requestHeadersEnd(fy0 fy0Var, ou8 ou8Var) {
        fy0Var.getClass();
        ou8Var.getClass();
    }

    public void requestHeadersStart(fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void responseBodyEnd(@NotNull fy0 fy0Var, long j) {
        fy0Var.getClass();
    }

    public void responseBodyStart(@NotNull fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void responseFailed(@NotNull fy0 fy0Var, @NotNull IOException iOException) {
        fy0Var.getClass();
        iOException.getClass();
    }

    public void responseHeadersEnd(@NotNull fy0 fy0Var, @NotNull fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    public void responseHeadersStart(fy0 fy0Var) {
        fy0Var.getClass();
    }

    public void satisfactionFailure(@NotNull fy0 fy0Var, @NotNull fx8 fx8Var) {
        fy0Var.getClass();
        fx8Var.getClass();
    }

    public void secureConnectEnd(fy0 fy0Var, d dVar) {
        fy0Var.getClass();
    }

    public void secureConnectStart(fy0 fy0Var) {
        fy0Var.getClass();
    }
}
