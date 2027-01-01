package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.b;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class id7 {
    public int A;
    public long B;
    public RouteDatabase C;
    public mw2 a = new mw2();
    public en1 b = new en1(5, TimeUnit.MINUTES);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public mc3 e = Util.asFactory(nc3.NONE);
    public boolean f = true;
    public xj6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3013i;
    public wr1 j;
    public kx0 k;
    public mx2 l;
    public Proxy m;
    public ProxySelector n;
    public y30 o;
    public SocketFactory p;
    public SSLSocketFactory q;
    public X509TrustManager r;
    public List s;
    public List t;
    public HostnameVerifier u;
    public b v;
    public CertificateChainCleaner w;
    public int x;
    public int y;
    public int z;

    public id7() {
        xj6 xj6Var = y30.V8;
        this.g = xj6Var;
        this.f3012h = true;
        this.f3013i = true;
        this.j = wr1.Z8;
        this.l = mx2.a9;
        this.o = xj6Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.p = socketFactory;
        this.s = jd7.E;
        this.t = jd7.D;
        this.u = OkHostnameVerifier.INSTANCE;
        this.v = b.c;
        this.y = 10000;
        this.z = 10000;
        this.A = 10000;
        this.B = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.y = Util.checkDuration("timeout", j, timeUnit);
    }

    public final void b(HostnameVerifier hostnameVerifier) {
        if (!hostnameVerifier.equals(this.u)) {
            this.C = null;
        }
        this.u = hostnameVerifier;
    }

    public final void c(Proxy proxy) {
        if (!Intrinsics.b(proxy, this.m)) {
            this.C = null;
        }
        this.m = proxy;
    }

    public final void d(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.z = Util.checkDuration("timeout", j, timeUnit);
    }

    public final void e(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
        sSLSocketFactory.getClass();
        if (!sSLSocketFactory.equals(this.q) || !x509TrustManager.equals(this.r)) {
            this.C = null;
        }
        this.q = sSLSocketFactory;
        this.w = CertificateChainCleaner.INSTANCE.get(x509TrustManager);
        this.r = x509TrustManager;
    }

    public final void f(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.A = Util.checkDuration("timeout", j, timeUnit);
    }
}
