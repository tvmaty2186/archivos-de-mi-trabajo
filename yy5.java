package defpackage;

import com.bumptech.glide.load.EncodeStrategy;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoy;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yy5 implements bi6, db1, x35, tz2, w35, mw8, ycc {
    public static final yy5 b = new yy5(1);
    public static final yy5 c = new yy5(2);
    public static final yy5 d = new yy5(3);
    public static kn8 e;
    public final /* synthetic */ int a;

    public /* synthetic */ yy5(int i2) {
        this.a = i2;
    }

    public static final void a(double[] dArr) {
        int length = dArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            dArr[i2] = 0.0d;
        }
    }

    public static void c() {
        zy5.a.f("CMSRN-StartupPrefetch", "homepage stable -> schedule manifest prefetch on idle");
    }

    @Override // defpackage.bi6
    public boolean I(hh6 hh6Var) {
        return false;
    }

    @Override // defpackage.mw8
    public EncodeStrategy g(ih7 ih7Var) {
        return EncodeStrategy.SOURCE;
    }

    @Override // defpackage.db1
    public void n(zj9 zj9Var, Throwable th) {
        Object objA = zj9Var.a();
        xi3.l(u62.class, "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(zj9Var)), objA == null ? null : objA.getClass().getName());
    }

    @Override // defpackage.u83
    public boolean o(Object obj, File file, ih7 ih7Var) throws Throwable {
        try {
            hv0.d(((w84) ((q84) ((fw8) obj).get()).a.b).a.d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzi());
            case 20:
                return Integer.valueOf((int) zznu.zzz());
            case 21:
                return Integer.valueOf((int) zznu.zzm());
            case 22:
                return zznu.zzbf();
            default:
                return Boolean.valueOf(zzoy.zzf());
        }
    }

    @Override // defpackage.db1
    public void y() {
    }

    @Override // defpackage.bi6
    public void b(hh6 hh6Var, boolean z) {
    }
}
