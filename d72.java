package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d72 implements c22 {
    public final Context a;
    public final ArrayList b;
    public final c22 c;
    public fl3 d;
    public yz e;
    public ip1 f;
    public c22 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zpa f2595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y12 f2596i;
    public qg8 j;
    public c22 k;

    public d72(Context context, c22 c22Var) {
        this.a = context.getApplicationContext();
        c22Var.getClass();
        this.c = c22Var;
        this.b = new ArrayList();
    }

    public static void d(c22 c22Var, n62 n62Var) {
        if (c22Var != null) {
            c22Var.i(n62Var);
        }
    }

    @Override // defpackage.c22
    public final long b(f22 f22Var) {
        jna.h(this.k == null);
        Uri uri = f22Var.a;
        String scheme = uri.getScheme();
        int i2 = iya.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    fl3 fl3Var = new fl3(false);
                    this.d = fl3Var;
                    c(fl3Var);
                }
                this.k = this.d;
            } else {
                if (this.e == null) {
                    yz yzVar = new yz(context);
                    this.e = yzVar;
                    c(yzVar);
                }
                this.k = this.e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                yz yzVar2 = new yz(context);
                this.e = yzVar2;
                c(yzVar2);
            }
            this.k = this.e;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                ip1 ip1Var = new ip1(context);
                this.f = ip1Var;
                c(ip1Var);
            }
            this.k = this.f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            c22 c22Var = this.c;
            if (zEquals) {
                if (this.g == null) {
                    try {
                        c22 c22Var2 = (c22) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.g = c22Var2;
                        c(c22Var2);
                    } catch (ClassNotFoundException unused) {
                        hw6.u0();
                    } catch (Exception e) {
                        x7c.o("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    if (this.g == null) {
                        this.g = c22Var;
                    }
                }
                this.k = this.g;
            } else if ("udp".equals(scheme)) {
                if (this.f2595h == null) {
                    zpa zpaVar = new zpa();
                    this.f2595h = zpaVar;
                    c(zpaVar);
                }
                this.k = this.f2595h;
            } else if ("data".equals(scheme)) {
                if (this.f2596i == null) {
                    y12 y12Var = new y12(false);
                    this.f2596i = y12Var;
                    c(y12Var);
                }
                this.k = this.f2596i;
            } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
                if (this.j == null) {
                    qg8 qg8Var = new qg8(context);
                    this.j = qg8Var;
                    c(qg8Var);
                }
                this.k = this.j;
            } else {
                this.k = c22Var;
            }
        }
        return this.k.b(f22Var);
    }

    public final void c(c22 c22Var) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return;
            }
            c22Var.i((n62) arrayList.get(i2));
            i2++;
        }
    }

    @Override // defpackage.c22
    public final void close() {
        c22 c22Var = this.k;
        if (c22Var != null) {
            try {
                c22Var.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // defpackage.c22
    public final Map getResponseHeaders() {
        c22 c22Var = this.k;
        return c22Var == null ? Collections.EMPTY_MAP : c22Var.getResponseHeaders();
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        c22 c22Var = this.k;
        if (c22Var == null) {
            return null;
        }
        return c22Var.getUri();
    }

    @Override // defpackage.c22
    public final void i(n62 n62Var) {
        n62Var.getClass();
        this.c.i(n62Var);
        this.b.add(n62Var);
        d(this.d, n62Var);
        d(this.e, n62Var);
        d(this.f, n62Var);
        d(this.g, n62Var);
        d(this.f2595h, n62Var);
        d(this.f2596i, n62Var);
        d(this.j, n62Var);
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) {
        c22 c22Var = this.k;
        c22Var.getClass();
        return c22Var.read(bArr, i2, i3);
    }
}
