package defpackage;

import android.os.Build;
import com.facebook.imageformat.e;
import java.lang.reflect.Constructor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class lt4 {
    public static lt4 o;
    public static ht4 p;
    public final ee6 a;
    public final jt4 b;
    public final opb c;
    public final vv2 d;
    public e36 e;
    public b72 f;
    public e36 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b72 f3594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public mna f3595i;
    public yp6 j;
    public c88 k;
    public g88 l;
    public pz m;
    public g72 n;

    public lt4(jt4 jt4Var) {
        w34.y();
        this.b = jt4Var;
        kt4 kt4Var = jt4Var.t;
        kt4Var.getClass();
        this.a = new ee6((ExecutorService) jt4Var.g.e);
        this.c = new opb(jt4Var.v);
        w34.y();
        this.d = jt4Var.e;
        if (kt4Var.c) {
            ((e) e.d.getValue()).c = true;
        }
    }

    public final void a() {
        pz pzVarF = f();
        jt4 jt4Var = this.b;
        x72 x72Var = jt4Var.g;
        e36 e36VarB = b();
        kt4 kt4Var = jt4Var.t;
        kt4Var.getClass();
        kt4Var.getClass();
        kt4Var.getClass();
        kt4Var.getClass();
        try {
            Class<?> cls = Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl");
            Class<?> cls2 = Boolean.TYPE;
            Class<?> cls3 = Integer.TYPE;
            Constructor<?> constructor = cls.getConstructor(pz.class, x72.class, e36.class, cls2, cls2, cls3, cls3, ac9.class);
            Boolean bool = Boolean.FALSE;
            constructor.newInstance(pzVarF, x72Var, e36VarB, bool, bool, 30, 1000, null).getClass();
            throw new ClassCastException();
        } catch (Throwable unused) {
        }
    }

    public final e36 b() {
        if (this.e == null) {
            jt4 jt4Var = this.b;
            kl4 kl4Var = jt4Var.w;
            kt4 kt4Var = jt4Var.t;
            o62 o62Var = jt4Var.a;
            u57 u57Var = jt4Var.k;
            kt4Var.getClass();
            kt4Var.getClass();
            kl4Var.getClass();
            e36 e36Var = new e36(new k53(6), o62Var);
            u57Var.getClass();
            this.e = e36Var;
        }
        return this.e;
    }

    public final b72 c() {
        if (this.f == null) {
            e36 e36VarB = b();
            t57 t57Var = this.b.f3422h;
            t57Var.getClass();
            this.f = new b72(22, e36VarB, new wt9(t57Var, 29));
        }
        return this.f;
    }

    public final b72 d() {
        if (this.f3594h == null) {
            jt4 jt4Var = this.b;
            jt4Var.getClass();
            if (this.g == null) {
                u72 u72Var = jt4Var.f;
                u57 u57Var = jt4Var.k;
                e36 e36Var = new e36(new gc1(10), u72Var);
                u57Var.getClass();
                this.g = e36Var;
            }
            e36 e36Var2 = this.g;
            t57 t57Var = jt4Var.f3422h;
            t57Var.getClass();
            int i2 = 22;
            this.f3594h = new b72(i2, e36Var2, new ab6(t57Var, i2));
        }
        return this.f3594h;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 ht4, still in use, count: 2, list:
          (r2v0 ht4) from 0x00ed: MOVE (r21v0 ht4) = (r2v0 ht4) (LINE:238)
          (r2v0 ht4) from 0x00f1: PHI (r21v1 ht4) = (r21v0 ht4), (r2v0 ht4) binds: [B:24:0x00ed, B:23:0x00de] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:468)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final defpackage.ht4 e() {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt4.e():ht4");
    }

    public final pz f() {
        if (this.m == null) {
            dy0 dy0Var = this.b.m;
            cs7 cs7VarG = g();
            dy0Var.getClass();
            cs7VarG.getClass();
            opb opbVar = this.c;
            opbVar.getClass();
            ln0 ln0VarB = dy0Var.b();
            ln0VarB.getClass();
            ln0VarB.getClass();
            opbVar.getClass();
            pz pzVar = new pz();
            pzVar.a = ln0VarB;
            pzVar.b = opbVar;
            this.m = pzVar;
        }
        return this.m;
    }

    public final cs7 g() {
        g72 qzVar;
        if (this.n == null) {
            jt4 jt4Var = this.b;
            dy0 dy0Var = jt4Var.m;
            kt4 kt4Var = jt4Var.t;
            kt4Var.getClass();
            kt4Var.getClass();
            ql4 ql4Var = kt4Var.b;
            dy0Var.getClass();
            ql4Var.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                ln0 ln0VarB = dy0Var.b();
                ln0VarB.getClass();
                qzVar = new oh7(ln0VarB, sa2.n(dy0Var), ql4Var);
            } else {
                ln0 ln0VarB2 = dy0Var.b();
                ln0VarB2.getClass();
                qzVar = new qz(ln0VarB2, sa2.n(dy0Var), ql4Var);
            }
            this.n = qzVar;
        }
        return this.n;
    }
}
