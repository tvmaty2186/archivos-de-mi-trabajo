package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.imagepipeline.core.DownsampleMode;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jt4 {
    public final o62 a;
    public final s62 b;
    public final Context c;
    public final DownsampleMode d;
    public final vv2 e;
    public final u72 f;
    public final x72 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t57 f3422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u72 f3423i;
    public final mv2 j;
    public final u57 k;
    public final sa2 l;
    public final dy0 m;
    public final ph6 n;
    public final Set o;
    public final EmptySet p;
    public final EmptySet q;
    public final boolean r;
    public final mv2 s;
    public final kt4 t;
    public final boolean u;
    public final ck6 v;
    public final kl4 w;

    public jt4(it4 it4Var) {
        s62 s62Var;
        t57 t57Var;
        w34.y();
        kt4 kt4Var = it4Var.g;
        kt4Var.getClass();
        kt4 kt4Var2 = new kt4();
        kt4Var.getClass();
        kt4Var2.a = kt4Var.a;
        kt4Var2.b = kt4Var.b;
        kt4Var2.c = kt4Var.c;
        this.t = kt4Var2;
        Object systemService = it4Var.a.getSystemService("activity");
        if (systemService == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        int i2 = 0;
        this.a = new o62((ActivityManager) systemService, 0);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        synchronized (s62.class) {
            try {
                if (s62.b == null) {
                    s62.b = new s62(i2);
                }
                s62Var = s62.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        s62Var.getClass();
        this.b = s62Var;
        Context context = it4Var.a;
        if (context == null) {
            j2b.h("Required value was null.");
            throw null;
        }
        this.c = context;
        this.d = it4Var.b;
        this.f = new u72(0);
        synchronized (t57.class) {
            try {
                if (t57.b == null) {
                    t57.b = new t57(i2);
                }
                t57Var = t57.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        t57Var.getClass();
        this.f3422h = t57Var;
        this.f3423i = ofa.f;
        Context context2 = it4Var.a;
        w34.y();
        mv2 mv2Var = new mv2(new mna(context2));
        this.j = mv2Var;
        u57 u57VarI = u57.i();
        u57VarI.getClass();
        this.k = u57VarI;
        int i3 = it4Var.f;
        i3 = i3 < 0 ? 30000 : i3;
        w34.y();
        sa2 sa2Var = it4Var.c;
        this.l = sa2Var == null ? new ym4(i3) : sa2Var;
        x28 x28Var = new x28(new gc1(15));
        this.m = new dy0(x28Var);
        this.n = new ph6(18);
        Set set = it4Var.d;
        this.o = set == null ? EmptySet.INSTANCE : set;
        EmptySet emptySet = EmptySet.INSTANCE;
        this.p = emptySet;
        this.q = emptySet;
        this.r = it4Var.e;
        this.s = mv2Var;
        this.g = new x72(x28Var.c.d);
        this.u = it4Var.f3322h;
        this.v = it4Var.f3323i;
        this.w = new kl4(6);
        this.e = new vv2(new t57(8), this);
        w34.y();
    }
}
