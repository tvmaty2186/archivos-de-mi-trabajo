package defpackage;

import com.facebook.imageformat.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p83 extends yc2 {
    public final qg6 c;
    public final jl9 d;
    public final boolean e;
    public final boolean f;

    public p83(jd0 jd0Var, qg6 qg6Var, jl9 jl9Var, boolean z) {
        super(jd0Var);
        this.c = qg6Var;
        this.d = jl9Var;
        this.e = z;
        this.f = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        o83 o83Var = (o83) obj;
        try {
            w34.y();
            boolean zB = jd0.b(i2);
            jd0 jd0Var = this.b;
            if (!zB && o83Var != null) {
                if (!((i2 & 10) != 0)) {
                    o83Var.s();
                    if (o83Var.b != c.c) {
                        u62 u62VarN = u62.n(o83Var.a);
                        if (u62VarN != null) {
                            try {
                                u62 u62VarC = (this.f && this.e) ? this.c.c(this.d, u62VarN) : null;
                                u62VarN.close();
                                if (u62VarC != null) {
                                    try {
                                        o83 o83Var2 = new o83(u62VarC);
                                        o83Var2.c(o83Var);
                                        u62VarC.close();
                                        try {
                                            jd0Var.i(1.0f);
                                            jd0Var.g(i2, o83Var2);
                                            o83Var2.close();
                                            w34.y();
                                            return;
                                        } catch (Throwable th) {
                                            o83Var2.close();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        u62VarC.close();
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                u62VarN.close();
                                throw th3;
                            }
                        }
                        jd0Var.g(i2, o83Var);
                        w34.y();
                        return;
                    }
                }
            }
            jd0Var.g(i2, o83Var);
            w34.y();
        } catch (Throwable th4) {
            w34.y();
            throw th4;
        }
    }
}
