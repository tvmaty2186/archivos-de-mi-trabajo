package defpackage;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tha extends hn {
    public final wv6 e;
    public final JavaOnlyMap f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4204i;

    public tha(ReadableMap readableMap, wv6 wv6Var) {
        readableMap.getClass();
        this.e = wv6Var;
        this.f = JavaOnlyMap.INSTANCE.deepClone(readableMap.getMap("animationConfig"));
        this.g = readableMap.getInt("animationId");
        this.f4203h = readableMap.getInt("toValue");
        this.f4204i = readableMap.getInt("value");
    }

    @Override // defpackage.hn
    public final String c() {
        StringBuilder sbM = jl5.m(this.d, this.g, "TrackingAnimatedNode[", "]: animationID: ", " toValueNode: ");
        dv9.r(this.f4203h, this.f4204i, " valueNode: ", " animationConfig: ", sbM);
        sbM.append(this.f);
        return sbM.toString();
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
    @Override // defpackage.hn
    public final void d() {
        int i2 = this.f4203h;
        wv6 wv6Var = this.e;
        hn hnVarI = wv6Var.i(i2);
        eza ezaVar = hnVarI instanceof eza ? (eza) hnVarI : null;
        JavaOnlyMap javaOnlyMap = this.f;
        if (ezaVar != null) {
            javaOnlyMap.putDouble("toValue", ezaVar.f());
        } else {
            javaOnlyMap.putNull("toValue");
        }
        wv6Var.q(this.g, this.f4204i, javaOnlyMap, null);
    }
}
