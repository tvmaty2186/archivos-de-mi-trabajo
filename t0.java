package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.datasource.f;
import com.facebook.datasource.j;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder$CacheLevel;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r0 f4157h = new r0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final NullPointerException f4158i = new NullPointerException("No image request was specified!");
    public static final AtomicLong j = new AtomicLong();
    public final Context a;
    public Object b;
    public ut4 c;
    public ut4 d;
    public pr1 e;
    public boolean f;
    public d13 g;

    public t0(Context context) {
        this.a = context;
        b();
    }

    public final pq7 a() {
        pq7 pq7Var;
        gn0 gn0VarZ;
        ut4 ut4Var;
        if (this.c == null && (ut4Var = this.d) != null) {
            this.c = ut4Var;
            this.d = null;
        }
        w34.y();
        rq7 rq7Var = (rq7) this;
        w34.y();
        try {
            d13 d13Var = rq7Var.g;
            String strValueOf = String.valueOf(j.getAndIncrement());
            if (d13Var instanceof pq7) {
                pq7Var = (pq7) d13Var;
            } else {
                p52 p52Var = rq7Var.l;
                pq7 pq7Var2 = new pq7((Resources) p52Var.c, (oc2) p52Var.a, (ck6) p52Var.b, (era) p52Var.d, (qg6) p52Var.e);
                if (((u72) p52Var.f) != null) {
                    pq7Var2.x = Boolean.FALSE.booleanValue();
                }
                pq7Var = pq7Var2;
            }
            l2a l2aVarC = rq7Var.c(pq7Var, strValueOf);
            ut4 ut4Var2 = rq7Var.c;
            if (rq7Var.k.f2955h == null || ut4Var2 == null) {
                gn0VarZ = null;
            } else {
                c48 c48Var = ut4Var2.p;
                Object obj = rq7Var.b;
                gn0VarZ = c48Var != null ? s62.z(ut4Var2, obj) : s62.v(ut4Var2, obj);
            }
            Object obj2 = rq7Var.b;
            w34.y();
            pq7Var.f(obj2, strValueOf);
            pq7Var.o = false;
            pq7Var.w = l2aVarC;
            pq7Var.r(null);
            pq7Var.v = gn0VarZ;
            pq7Var.r(null);
            w34.y();
            synchronized (pq7Var) {
            }
            w34.y();
            pr1 pr1Var = this.e;
            if (pr1Var != null) {
                pq7Var.a(pr1Var);
            }
            if (this.f) {
                pq7Var.a(f4157h);
            }
            return pq7Var;
        } finally {
            w34.y();
        }
    }

    public final void b() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = false;
        this.g = null;
    }

    public final l2a c(pq7 pq7Var, String str) {
        t0 t0Var;
        pq7 pq7Var2;
        String str2;
        l2a jVar;
        ut4 ut4Var = this.c;
        if (ut4Var != null) {
            t0Var = this;
            pq7Var2 = pq7Var;
            str2 = str;
            jVar = new s0(t0Var, pq7Var2, str2, ut4Var, this.b, AbstractDraweeControllerBuilder$CacheLevel.FULL_FETCH);
        } else {
            t0Var = this;
            pq7Var2 = pq7Var;
            str2 = str;
            jVar = null;
        }
        if (jVar != null && t0Var.d != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(jVar);
            String str3 = str2;
            pq7 pq7Var3 = pq7Var2;
            arrayList.add(new s0(t0Var, pq7Var3, str3, t0Var.d, t0Var.b, AbstractDraweeControllerBuilder$CacheLevel.FULL_FETCH));
            jVar = new j(arrayList);
        }
        return jVar == null ? new f() : jVar;
    }
}
