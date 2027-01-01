package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tq9 {
    public static final tq9 a;

    static {
        new mga(mga.a);
        a = new tq9();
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
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tq9)) {
            return false;
        }
        jga jgaVar = jga.a;
        if (!jgaVar.equals(jgaVar)) {
            return false;
        }
        uq9 uq9Var = uq9.a;
        if (!uq9Var.equals(uq9Var)) {
            return false;
        }
        kga kgaVar = kga.b;
        return kgaVar.equals(kgaVar);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{jga.a, uq9.a, kga.b});
    }

    public final String toString() {
        return "SpanContext{traceId=" + jga.a + ", spanId=" + uq9.a + ", traceOptions=" + kga.b + "}";
    }
}
