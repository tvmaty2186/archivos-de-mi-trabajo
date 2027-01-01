package defpackage;

import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bc0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bc0(Object obj, int i2, long j, long j2, int i3) {
        this.a = i3;
        this.e = obj;
        this.b = i2;
        this.c = j;
        this.d = j2;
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
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                q52 q52Var = ((cc0) obj).b;
                p52 p52Var = q52Var.d;
                ak akVarE = q52Var.E(((ImmutableList) p52Var.a).isEmpty() ? null : (xe6) l55.E((ImmutableList) p52Var.a));
                q52Var.I(akVarE, 1006, new n52(akVarE, this.b, this.c, this.d, 1));
                break;
            default:
                r52 r52Var = ((dc0) obj).b;
                p52 p52Var2 = r52Var.d;
                bk bkVarE = r52Var.E(((ImmutableList) p52Var2.a).isEmpty() ? null : (ye6) l55.E((ImmutableList) p52Var2.a));
                r52Var.I(bkVarE, 1006, new n52(bkVarE, this.b, this.c, this.d, 0));
                break;
        }
    }
}
