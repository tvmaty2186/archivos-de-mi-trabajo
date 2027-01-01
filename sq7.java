package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class sq7 implements l2a {
    public final Context a;
    public final ht4 b;
    public final p52 c;

    public sq7(Context context, wt9 wt9Var) {
        oc2 oc2Var;
        lt4 lt4Var = lt4.o;
        gf8.l(lt4Var, "ImagePipelineFactory was not initialized!");
        this.a = context;
        ht4 ht4VarE = lt4Var.e();
        this.b = ht4VarE;
        p52 p52Var = new p52();
        this.c = p52Var;
        Resources resources = context.getResources();
        synchronized (oc2.class) {
            try {
                if (oc2.g == null) {
                    oc2.g = new oc2(0);
                }
                oc2Var = oc2.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        lt4Var.a();
        ck6 ck6Var = lt4Var.b.t.c ? new ck6(18) : null;
        if (era.b == null) {
            era.b = new era();
        }
        era eraVar = era.b;
        qg6 qg6Var = ht4VarE.f;
        u72 u72Var = (u72) wt9Var.b;
        p52Var.c = resources;
        p52Var.a = oc2Var;
        p52Var.b = ck6Var;
        p52Var.d = eraVar;
        p52Var.e = qg6Var;
        p52Var.f = u72Var;
    }

    @Override // defpackage.l2a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final rq7 get() {
        return new rq7(this.a, this.c, this.b);
    }
}
