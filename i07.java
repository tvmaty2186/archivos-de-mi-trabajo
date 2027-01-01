package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import io.bidmachine.util.network.Method;
import io.bidmachine.util.network.Redirect;
import io.bidmachine.util.network.RequestInDestroyedStateException;
import io.bidmachine.util.taskmanager.coroutine.a;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class i07 {
    public static final x07 u = new x07();
    public static final a v;
    public final String a;
    public final Method b;
    public final Map c;
    public final Map d;
    public final Redirect e;
    public final Long f;
    public final ve9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final lx8 f2978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b07 f2979i;
    public final c07 j;
    public d33 k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public h8a p;
    public io.bidmachine.util.network.a q;
    public f07 r;
    public byte[] s;
    public int t;

    static {
        CoroutineContext coroutineContextPlus = new ss1("NetworkTimeOutTaskManager").plus(rv.b());
        pa2 pa2Var = ow2.a;
        v = new a(coroutineContextPlus.plus(u82.b));
    }

    public i07(String str, Method method, HashMap map, HashMap map2, Redirect redirect, Long l, ve9 ve9Var, lx8 lx8Var, b07 b07Var, c07 c07Var) {
        str.getClass();
        method.getClass();
        map.getClass();
        map2.getClass();
        redirect.getClass();
        this.a = str;
        this.b = method;
        this.c = map;
        this.d = map2;
        this.e = redirect;
        this.f = l;
        this.g = ve9Var;
        this.f2978h = lx8Var;
        this.f2979i = b07Var;
        this.j = c07Var;
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
    }

    public static void b(i07 i07Var, wj1 wj1Var, Throwable th, int i2) {
        boolean z = (i2 & 1) == 0;
        if ((i2 & 2) != 0) {
            wj1Var = null;
        }
        i07Var.a(z, wj1Var, new mz6(th));
    }

    public final void a(boolean z, wj1 wj1Var, mz6 mz6Var) {
        if (this.m.compareAndSet(false, true) || z) {
            if (!this.n.get() || z) {
                c07 c07Var = this.j;
                if (c07Var != null) {
                    c07Var.z(wj1Var);
                }
                b07 b07Var = this.f2979i;
                if (b07Var != null) {
                    b07Var.a(mz6Var);
                }
            }
        }
    }

    public final void c(wj1 wj1Var, Object obj) {
        if (this.m.compareAndSet(false, true) && !this.n.get()) {
            c07 c07Var = this.j;
            if (c07Var != null) {
                c07Var.z(wj1Var);
            }
            b07 b07Var = this.f2979i;
            if (b07Var != null) {
                b07Var.onSuccess(obj);
            }
        }
    }

    public final HttpURLConnection d(URL url) throws Throwable {
        int i2 = this.t + 1;
        this.t = i2;
        HttpURLConnection httpURLConnection = null;
        if (i2 > 20) {
            j2b.h("The maximum number of connections for one request has been reached");
            return null;
        }
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean.get()) {
            throw new RequestInDestroyedStateException();
        }
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            Redirect redirect = Redirect.Native;
            Redirect redirect2 = this.e;
            httpURLConnection2.setInstanceFollowRedirects(redirect2 == redirect);
            httpURLConnection2.setDoInput(true);
            httpURLConnection2.setUseCaches(false);
            httpURLConnection2.setAllowUserInteraction(false);
            ve9 ve9Var = this.g;
            if (ve9Var != null) {
                try {
                    httpURLConnection2.setRequestProperty("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    gf8.s(httpURLConnection);
                    throw th;
                }
            }
            httpURLConnection2.setRequestMethod(this.b.getNetworkName());
            for (Map.Entry entry : this.c.entrySet()) {
                httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            if (this.o.compareAndSet(false, true)) {
                this.s = ve9Var != null ? ve9Var.C() : null;
            }
            byte[] bArr = this.s;
            if (bArr != null) {
                httpURLConnection2.setDoOutput(true);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                outputStream.getClass();
                BufferedOutputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192);
                try {
                    bufferedOutputStream.write(bArr);
                    Unit unit = Unit.a;
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        l8c.b(bufferedOutputStream, th2);
                        throw th3;
                    }
                }
            }
            if (atomicBoolean.get()) {
                throw new RequestInDestroyedStateException();
            }
            if (redirect2 == Redirect.Manual) {
                int responseCode = httpURLConnection2.getResponseCode();
                switch (responseCode) {
                    case MRAID_ERROR_VALUE:
                    case INVALID_IFA_STATUS_VALUE:
                    case 303:
                    case MRAID_BRIDGE_ERROR_VALUE:
                    case 307:
                    case 308:
                        String headerField = httpURLConnection2.getHeaderField(HttpHeaders.LOCATION);
                        gf8.s(httpURLConnection2);
                        if (headerField == null || headerField.length() == 0) {
                            throw new IllegalArgumentException("Location header url could not be null or empty when server responds with " + responseCode + " code");
                        }
                        URL url2 = new URL(url, headerField);
                        if (!HttpHost.DEFAULT_SCHEME_NAME.equals(url2.getProtocol()) && !"https".equals(url2.getProtocol())) {
                            throw new IllegalArgumentException("Location header url is not http or https, but has " + url2.getProtocol() + " protocol");
                        }
                        return d(url2);
                    case AD_EXPIRED_VALUE:
                    case 306:
                    default:
                        break;
                }
            }
            return httpURLConnection2;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(h8a h8aVar) {
        h8aVar.getClass();
        if (this.n.get()) {
            b(this, null, new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"), 2);
            return;
        }
        if (this.l.compareAndSet(false, true)) {
            f07 f07Var = this.r;
            a aVar = v;
            if (f07Var != null) {
                aVar.getClass();
                aVar.c(f07Var, true);
            }
            this.r = null;
            Long l = this.f;
            if (l != null && l.longValue() > 0) {
                try {
                    f07 f07Var2 = new f07(this);
                    aVar.a(f07Var2, l.longValue());
                    this.r = f07Var2;
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                }
            }
            try {
                io.bidmachine.util.network.a aVar2 = new io.bidmachine.util.network.a(this);
                h8aVar.execute(aVar2);
                this.p = h8aVar;
                this.q = aVar2;
            } catch (Throwable th) {
                b(this, null, th, 3);
            }
        }
    }
}
