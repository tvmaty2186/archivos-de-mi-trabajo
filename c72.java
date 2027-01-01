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
public final class c72 implements b22 {
    public final Context a;
    public final ArrayList b;
    public final b22 c;
    public el3 d;
    public xz e;
    public hp1 f;
    public b22 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ypa f414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x12 f415i;
    public pg8 j;
    public b22 k;

    public c72(Context context, b22 b22Var) {
        this.a = context.getApplicationContext();
        b22Var.getClass();
        this.c = b22Var;
        this.b = new ArrayList();
    }

    public static void c(b22 b22Var, m62 m62Var) {
        if (b22Var != null) {
            b22Var.d(m62Var);
        }
    }

    public final void b(b22 b22Var) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return;
            }
            b22Var.d((m62) arrayList.get(i2));
            i2++;
        }
    }

    @Override // defpackage.b22
    public final void close() {
        b22 b22Var = this.k;
        if (b22Var != null) {
            try {
                b22Var.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // defpackage.b22
    public final void d(m62 m62Var) {
        m62Var.getClass();
        this.c.d(m62Var);
        this.b.add(m62Var);
        c(this.d, m62Var);
        c(this.e, m62Var);
        c(this.f, m62Var);
        c(this.g, m62Var);
        c(this.f414h, m62Var);
        c(this.f415i, m62Var);
        c(this.j, m62Var);
    }

    @Override // defpackage.b22
    public final Map getResponseHeaders() {
        b22 b22Var = this.k;
        return b22Var == null ? Collections.EMPTY_MAP : b22Var.getResponseHeaders();
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        b22 b22Var = this.k;
        if (b22Var == null) {
            return null;
        }
        return b22Var.getUri();
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) {
        bxb.m(this.k == null);
        Uri uri = e22Var.a;
        String scheme = uri.getScheme();
        int i2 = jya.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    el3 el3Var = new el3(false);
                    this.d = el3Var;
                    b(el3Var);
                }
                this.k = this.d;
            } else {
                if (this.e == null) {
                    xz xzVar = new xz(context);
                    this.e = xzVar;
                    b(xzVar);
                }
                this.k = this.e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                xz xzVar2 = new xz(context);
                this.e = xzVar2;
                b(xzVar2);
            }
            this.k = this.e;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                hp1 hp1Var = new hp1(context);
                this.f = hp1Var;
                b(hp1Var);
            }
            this.k = this.f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            b22 b22Var = this.c;
            if (zEquals) {
                if (this.g == null) {
                    try {
                        b22 b22Var2 = (b22) Class.forName("io.bidmachine.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.g = b22Var2;
                        b(b22Var2);
                    } catch (ClassNotFoundException unused) {
                        te6.J0("Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        x7c.o("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    if (this.g == null) {
                        this.g = b22Var;
                    }
                }
                this.k = this.g;
            } else if ("udp".equals(scheme)) {
                if (this.f414h == null) {
                    ypa ypaVar = new ypa();
                    this.f414h = ypaVar;
                    b(ypaVar);
                }
                this.k = this.f414h;
            } else if ("data".equals(scheme)) {
                if (this.f415i == null) {
                    x12 x12Var = new x12(false);
                    this.f415i = x12Var;
                    b(x12Var);
                }
                this.k = this.f415i;
            } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
                if (this.j == null) {
                    pg8 pg8Var = new pg8(context);
                    this.j = pg8Var;
                    b(pg8Var);
                }
                this.k = this.j;
            } else {
                this.k = b22Var;
            }
        }
        return this.k.j(e22Var);
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) {
        b22 b22Var = this.k;
        b22Var.getClass();
        return b22Var.read(bArr, i2, i3);
    }
}
