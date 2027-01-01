package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dg extends yc2 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg(jd0 jd0Var, int i2) {
        super(jd0Var);
        this.c = i2;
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
    public final void h(int i2, Object obj) throws Throwable {
        int i3 = this.c;
        u62 u62VarN = null;
        jd0 jd0Var = this.b;
        switch (i3) {
            case 0:
                o83 o83Var = (o83) obj;
                if (o83Var == null) {
                    jd0Var.g(i2, null);
                    return;
                }
                if (!o83.m(o83Var)) {
                    o83Var.r();
                }
                jd0Var.g(i2, o83Var);
                return;
            case 1:
                u62 u62Var = (u62) obj;
                if (jd0.b(i2)) {
                    return;
                }
                jd0Var.g(i2, u62Var);
                return;
            case 2:
                o83 o83Var2 = (o83) obj;
                try {
                    if (o83.p(o83Var2) && o83Var2 != null) {
                        u62VarN = u62.n(o83Var2.a);
                    }
                    jd0Var.g(i2, u62VarN);
                    return;
                } finally {
                    u62.p(u62VarN);
                }
            default:
                if (jd0.a(i2)) {
                    jd0Var.g(i2, null);
                    return;
                }
                return;
        }
    }
}
