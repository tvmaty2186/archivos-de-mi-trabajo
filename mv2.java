package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class mv2 {
    public final int a;
    public final String b;
    public final o62 c;
    public final long d;
    public final long e;
    public final long f;
    public final bs8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p57 f3669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q57 f3670i;
    public final Context j;

    public mv2(mna mnaVar) {
        p57 p57Var;
        q57 q57Var;
        Context context = (Context) mnaVar.d;
        this.j = context;
        o62 o62Var = (o62) mnaVar.c;
        int i2 = 0;
        if (!((o62Var == null && context == null) ? false : true)) {
            j2b.h("Either a non-null context or a base directory path or supplier must be provided.");
            throw null;
        }
        if (o62Var == null && context != null) {
            mnaVar.c = new o62(this, 1);
        }
        this.a = 1;
        this.b = "image_cache";
        o62 o62Var2 = (o62) mnaVar.c;
        o62Var2.getClass();
        this.c = o62Var2;
        this.d = 41943040L;
        this.e = 10485760L;
        this.f = 2097152L;
        this.g = (bs8) mnaVar.b;
        synchronized (p57.class) {
            try {
                if (p57.b == null) {
                    p57.b = new p57(i2);
                }
                p57Var = p57.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3669h = p57Var;
        synchronized (q57.class) {
            try {
                if (q57.b == null) {
                    q57.b = new q57(0);
                }
                q57Var = q57.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f3670i = q57Var;
        synchronized (s57.class) {
            if (s57.b == null) {
                s57.b = new s57(0);
            }
        }
    }
}
