package defpackage;

import com.facebook.common.internal.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d48 extends yc2 {
    public final d88 c;
    public final og0 d;
    public final c48 e;
    public boolean f;
    public u62 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2591i;
    public boolean j;
    public final /* synthetic */ ov2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d48(ov2 ov2Var, jd0 jd0Var, d88 d88Var, c48 c48Var, og0 og0Var) {
        super(jd0Var);
        this.k = ov2Var;
        this.g = null;
        this.f2590h = 0;
        this.f2591i = false;
        this.j = false;
        this.c = d88Var;
        this.e = c48Var;
        this.d = og0Var;
        og0Var.a(new a42(this, 6));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void m(d48 d48Var, u62 u62Var, int i2) throws Throwable {
        c48 c48Var = d48Var.e;
        og0 og0Var = d48Var.d;
        d88 d88Var = d48Var.c;
        gf8.h(Boolean.valueOf(u62.U(u62Var)));
        if (!(((za1) u62Var.r()) instanceof v62)) {
            d48Var.o(u62Var, i2);
            return;
        }
        d88Var.a(og0Var, "PostprocessorProducer");
        u62 u62Var2 = null;
        Map mapOf = null;
        try {
            try {
                u62 u62VarP = d48Var.p((za1) u62Var.r());
                try {
                    if (d88Var.i(og0Var, "PostprocessorProducer")) {
                        mapOf = ImmutableMap.of("Postprocessor", c48Var.getName());
                    }
                    d88Var.c(og0Var, "PostprocessorProducer", mapOf);
                    d48Var.o(u62VarP, i2);
                    u62.p(u62VarP);
                } catch (Throwable th) {
                    th = th;
                    u62Var2 = u62VarP;
                    u62.p(u62Var2);
                    throw th;
                }
            } catch (Exception e) {
                d88Var.b(og0Var, "PostprocessorProducer", e, !d88Var.i(og0Var, "PostprocessorProducer") ? null : ImmutableMap.of("Postprocessor", c48Var.getName()));
                if (d48Var.n()) {
                    d48Var.b.e(e);
                    return;
                }
                return;
                u62.p(u62Var2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void d() {
        if (n()) {
            this.b.c();
        }
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void f(Throwable th) {
        if (n()) {
            this.b.e(th);
        }
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        u62 u62Var = (u62) obj;
        if (!u62.U(u62Var)) {
            if (jd0.a(i2)) {
                o(null, i2);
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                u62 u62Var2 = this.g;
                this.g = u62.n(u62Var);
                this.f2590h = i2;
                this.f2591i = true;
                boolean zQ = q();
                u62.p(u62Var2);
                if (zQ) {
                    ((Executor) this.k.d).execute(new gi5(this, 16));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n() {
        synchronized (this) {
            try {
                if (this.f) {
                    return false;
                }
                u62 u62Var = this.g;
                this.g = null;
                this.f = true;
                u62.p(u62Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0010  */
    public final void o(u62 u62Var, int i2) {
        boolean z;
        boolean zA = jd0.a(i2);
        if (zA) {
            if (zA) {
                return;
            } else {
                return;
            }
        }
        synchronized (this) {
            z = this.f;
        }
        if (z) {
            if (zA || !n()) {
                return;
            }
        }
        this.b.g(i2, u62Var);
    }

    public final u62 p(za1 za1Var) {
        v62 v62Var = (v62) za1Var;
        u62 u62VarA = this.e.a(v62Var.e, (pz) this.k.c);
        int i2 = v62Var.g;
        int i3 = v62Var.f4358h;
        try {
            qv4 qv4VarS0 = za1Var.s0();
            int i4 = v62.f4357i;
            v62 v62Var2 = new v62(u62VarA, qv4VarS0, i2, i3);
            v62Var2.a(v62Var.a);
            u62 u62VarY = u62.Y(v62Var2);
            u62VarA.close();
            return u62VarY;
        } catch (Throwable th) {
            u62.p(u62VarA);
            throw th;
        }
    }

    public final synchronized boolean q() {
        if (this.f || !this.f2591i || this.j || !u62.U(this.g)) {
            return false;
        }
        this.j = true;
        return true;
    }
}
