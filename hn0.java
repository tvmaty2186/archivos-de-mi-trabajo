package defpackage;

import android.util.Pair;
import com.facebook.common.util.TriState;
import java.io.Closeable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hn0 implements a88 {
    public final HashMap a;
    public final a88 b;
    public final String c;
    public final String d;
    public final /* synthetic */ int e;
    public final s62 f;

    public hn0(a88 a88Var, String str, String str2) {
        this.b = a88Var;
        this.a = new HashMap();
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        vq6 vq6Var;
        boolean z;
        try {
            w34.y();
            og0Var.c.a(og0Var, this.c);
            Pair pairD = d(og0Var);
            do {
                synchronized (this) {
                    synchronized (this) {
                        vq6Var = (vq6) this.a.get(pairD);
                    }
                }
                if (vq6Var == null) {
                    synchronized (this) {
                        vq6Var = new vq6(this, pairD);
                        this.a.put(pairD, vq6Var);
                        z = true;
                    }
                } else {
                    z = false;
                }
            } while (!vq6Var.a(jd0Var, og0Var));
            if (z) {
                vq6Var.i(TriState.valueOf(og0Var.g()));
            }
            w34.y();
        } catch (Throwable th) {
            w34.y();
            throw th;
        }
    }

    public final Closeable c(Closeable closeable) {
        switch (this.e) {
            case 0:
                return u62.n((u62) closeable);
            default:
                return o83.a((o83) closeable);
        }
    }

    public final Pair d(og0 og0Var) {
        int i2 = this.e;
        s62 s62Var = this.f;
        switch (i2) {
            case 0:
                ut4 ut4Var = og0Var.a;
                Object obj = og0Var.d;
                s62Var.getClass();
                return Pair.create(s62.v(ut4Var, obj), og0Var.e);
            default:
                ut4 ut4Var2 = og0Var.a;
                s62Var.getClass();
                return Pair.create(s62.w(ut4Var2.b), og0Var.e);
        }
    }

    public final synchronized void e(Object obj, vq6 vq6Var) {
        if (this.a.get(obj) == vq6Var) {
            this.a.remove(obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hn0(s62 s62Var, a88 a88Var) {
        this(a88Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt");
        this.e = 1;
        this.f = s62Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hn0(s62 s62Var, jn0 jn0Var) {
        this(jn0Var, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt");
        this.e = 0;
        this.f = s62Var;
    }
}
