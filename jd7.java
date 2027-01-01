package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.b;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jd7 implements Cloneable, ey0 {
    public static final List D = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);
    public static final List E = Util.immutableListOf(jn1.e, jn1.f);
    public final int A;
    public final long B;
    public final RouteDatabase C;
    public final mw2 a;
    public final en1 b;
    public final List c;
    public final List d;
    public final mc3 e;
    public final boolean f;
    public final xj6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3397i;
    public final wr1 j;
    public final kx0 k;
    public final mx2 l;
    public final Proxy m;
    public final ProxySelector n;
    public final y30 o;
    public final SocketFactory p;
    public final SSLSocketFactory q;
    public final X509TrustManager r;
    public final List s;
    public final List t;
    public final HostnameVerifier u;
    public final b v;
    public final CertificateChainCleaner w;
    public final int x;
    public final int y;
    public final int z;

    public jd7(id7 id7Var) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        id7Var.getClass();
        mw2 mw2Var = id7Var.a;
        b bVar = id7Var.v;
        this.a = mw2Var;
        this.b = id7Var.b;
        this.c = Util.toImmutableList(id7Var.c);
        this.d = Util.toImmutableList(id7Var.d);
        this.e = id7Var.e;
        this.f = id7Var.f;
        this.g = id7Var.g;
        this.f3396h = id7Var.f3012h;
        this.f3397i = id7Var.f3013i;
        this.j = id7Var.j;
        this.k = id7Var.k;
        this.l = id7Var.l;
        Proxy proxy = id7Var.m;
        this.m = proxy;
        if (proxy != null) {
            proxySelector = NullProxySelector.INSTANCE;
        } else {
            proxySelector = id7Var.n;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = NullProxySelector.INSTANCE;
            }
        }
        this.n = proxySelector;
        this.o = id7Var.o;
        this.p = id7Var.p;
        List list = id7Var.s;
        this.s = list;
        this.t = id7Var.t;
        this.u = id7Var.u;
        this.x = id7Var.x;
        this.y = id7Var.y;
        this.z = id7Var.z;
        this.A = id7Var.A;
        this.B = id7Var.B;
        RouteDatabase routeDatabase = id7Var.C;
        this.C = routeDatabase == null ? new RouteDatabase() : routeDatabase;
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.q = null;
                    this.w = null;
                    this.r = null;
                    this.v = b.c;
                    break;
                }
                if (((jn1) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = id7Var.q;
                    if (sSLSocketFactory == null) {
                        Platform.Companion companion = Platform.INSTANCE;
                        X509TrustManager x509TrustManagerPlatformTrustManager = companion.get().platformTrustManager();
                        this.r = x509TrustManagerPlatformTrustManager;
                        Platform platform = companion.get();
                        x509TrustManagerPlatformTrustManager.getClass();
                        this.q = platform.newSslSocketFactory(x509TrustManagerPlatformTrustManager);
                        CertificateChainCleaner certificateChainCleaner = CertificateChainCleaner.INSTANCE.get(x509TrustManagerPlatformTrustManager);
                        this.w = certificateChainCleaner;
                        certificateChainCleaner.getClass();
                        bVar.getClass();
                        this.v = Intrinsics.b(bVar.b, certificateChainCleaner) ? bVar : new b(bVar.a, certificateChainCleaner);
                        break;
                    }
                    this.q = sSLSocketFactory;
                    CertificateChainCleaner certificateChainCleaner2 = id7Var.w;
                    certificateChainCleaner2.getClass();
                    this.w = certificateChainCleaner2;
                    X509TrustManager x509TrustManager = id7Var.r;
                    x509TrustManager.getClass();
                    this.r = x509TrustManager;
                    bVar.getClass();
                    this.v = Intrinsics.b(bVar.b, certificateChainCleaner2) ? bVar : new b(bVar.a, certificateChainCleaner2);
                    break;
                }
            }
        } else {
            this.q = null;
            this.w = null;
            this.r = null;
            this.v = b.c;
            break;
        }
        X509TrustManager x509TrustManager2 = this.r;
        CertificateChainCleaner certificateChainCleaner3 = this.w;
        SSLSocketFactory sSLSocketFactory2 = this.q;
        List list3 = this.d;
        List list4 = this.c;
        list4.getClass();
        if (list4.contains(null)) {
            l57.q(list4, "Null interceptor: ");
            throw null;
        }
        list3.getClass();
        if (list3.contains(null)) {
            l57.q(list3, "Null network interceptor: ");
            throw null;
        }
        List list5 = this.s;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                if (((jn1) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        j2b.h("sslSocketFactory == null");
                        throw null;
                    }
                    if (certificateChainCleaner3 == null) {
                        j2b.h("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager2 != null) {
                        return;
                    }
                    j2b.h("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            j2b.h("Check failed.");
            throw null;
        }
        if (certificateChainCleaner3 != null) {
            j2b.h("Check failed.");
            throw null;
        }
        if (x509TrustManager2 != null) {
            j2b.h("Check failed.");
            throw null;
        }
        if (Intrinsics.b(this.v, b.c)) {
            return;
        }
        j2b.h("Check failed.");
        throw null;
    }

    @Override // defpackage.ey0
    public final fy0 a(ou8 ou8Var) {
        ou8Var.getClass();
        return new RealCall(this, ou8Var, false);
    }

    public final id7 b() {
        id7 id7Var = new id7();
        id7Var.a = this.a;
        id7Var.b = this.b;
        hd1.s(this.c, id7Var.c);
        hd1.s(this.d, id7Var.d);
        id7Var.e = this.e;
        id7Var.f = this.f;
        id7Var.g = this.g;
        id7Var.f3012h = this.f3396h;
        id7Var.f3013i = this.f3397i;
        id7Var.j = this.j;
        id7Var.k = this.k;
        id7Var.l = this.l;
        id7Var.m = this.m;
        id7Var.n = this.n;
        id7Var.o = this.o;
        id7Var.p = this.p;
        id7Var.q = this.q;
        id7Var.r = this.r;
        id7Var.s = this.s;
        id7Var.t = this.t;
        id7Var.u = this.u;
        id7Var.v = this.v;
        id7Var.w = this.w;
        id7Var.x = this.x;
        id7Var.y = this.y;
        id7Var.z = this.z;
        id7Var.A = this.A;
        id7Var.B = this.B;
        id7Var.C = this.C;
        return id7Var;
    }

    public final RealWebSocket c(ou8 ou8Var, vpb vpbVar) {
        RealWebSocket realWebSocket = new RealWebSocket(TaskRunner.INSTANCE, ou8Var, vpbVar, new Random(), 0L, null, this.B);
        realWebSocket.connect(this);
        return realWebSocket;
    }

    public final Object clone() {
        return super.clone();
    }

    public jd7() {
        this(new id7());
    }
}
