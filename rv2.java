package defpackage;

import com.facebook.imageformat.c;
import com.facebook.imagepipeline.producers.DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rv2 extends yc2 {
    public final og0 c;
    public final l2a d;
    public final s62 e;

    public rv2(jd0 jd0Var, og0 og0Var, l2a l2aVar, s62 s62Var) {
        super(jd0Var);
        this.c = og0Var;
        this.d = l2aVar;
        this.e = s62Var;
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        o83 o83Var = (o83) obj;
        jd0 jd0Var = this.b;
        og0 og0Var = this.c;
        d88 d88Var = og0Var.c;
        d88Var.a(og0Var, "DiskCacheWriteProducer");
        if (!jd0.b(i2) && o83Var != null && (i2 & 10) == 0) {
            o83Var.s();
            if (o83Var.b != c.c) {
                ut4 ut4Var = og0Var.a;
                this.e.getClass();
                jl9 jl9VarW = s62.w(ut4Var.b);
                uv2 uv2Var = (uv2) this.d.get();
                it0 it0VarI = c94.i(ut4Var, uv2Var.c(), uv2Var.b(), uv2Var.a());
                if (it0VarI == null) {
                    d88Var.b(og0Var, "DiskCacheWriteProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(ut4Var.a.ordinal()).toString()), null);
                    jd0Var.g(i2, o83Var);
                    return;
                }
                wt9 wt9Var = it0VarI.g;
                jl9VarW.getClass();
                o83Var.getClass();
                w34.y();
                if (o83.p(o83Var)) {
                    synchronized (wt9Var) {
                        gf8.h(Boolean.valueOf(o83.p(o83Var)));
                        o83.b((o83) ((HashMap) wt9Var.b).put(jl9VarW, o83.a(o83Var)));
                        wt9Var.P();
                    }
                    o83 o83VarA = o83.a(o83Var);
                    try {
                        it0VarI.e.execute(new be(it0VarI, 10, jl9VarW, o83VarA));
                    } catch (Exception e) {
                        xi3.n(e, "Failed to schedule disk-cache write for %s", jl9VarW.a);
                        wt9Var.S(jl9VarW, o83Var);
                        o83.b(o83VarA);
                    }
                } else {
                    j2b.h("Check failed.");
                }
                d88Var.c(og0Var, "DiskCacheWriteProducer", null);
                jd0Var.g(i2, o83Var);
                return;
            }
        }
        d88Var.c(og0Var, "DiskCacheWriteProducer", null);
        jd0Var.g(i2, o83Var);
    }
}
