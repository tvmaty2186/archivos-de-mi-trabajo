package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hw8 implements ll5 {
    public static final e62 j = new e62(50);
    public final a36 b;
    public final ll5 c;
    public final ll5 d;
    public final int e;
    public final int f;
    public final Class g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ih7 f2963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final via f2964i;

    public hw8(a36 a36Var, ll5 ll5Var, ll5 ll5Var2, int i2, int i3, via viaVar, Class cls, ih7 ih7Var) {
        this.b = a36Var;
        this.c = ll5Var;
        this.d = ll5Var2;
        this.e = i2;
        this.f = i3;
        this.f2964i = viaVar;
        this.g = cls;
        this.f2963h = ih7Var;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (obj instanceof hw8) {
            hw8 hw8Var = (hw8) obj;
            if (this.f == hw8Var.f && this.e == hw8Var.e && hya.m(this.f2964i, hw8Var.f2964i) && this.g.equals(hw8Var.g) && this.c.equals(hw8Var.c) && this.d.equals(hw8Var.d) && this.f2963h.equals(hw8Var.f2963h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        via viaVar = this.f2964i;
        if (viaVar != null) {
            iHashCode = (iHashCode * 31) + viaVar.hashCode();
        }
        int iHashCode2 = this.g.hashCode();
        return this.f2963h.b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.f2964i + "', options=" + this.f2963h + '}';
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        Object objF;
        a36 a36Var = this.b;
        synchronized (a36Var) {
            z26 z26Var = (z26) a36Var.d;
            a38 a38VarJ = (a38) ((ArrayDeque) z26Var.b).poll();
            if (a38VarJ == null) {
                a38VarJ = z26Var.J();
            }
            y26 y26Var = (y26) a38VarJ;
            y26Var.b = 8;
            y26Var.c = byte[].class;
            objF = a36Var.f(y26Var, byte[].class);
        }
        byte[] bArr = (byte[]) objF;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.updateDiskCacheKey(messageDigest);
        this.c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        via viaVar = this.f2964i;
        if (viaVar != null) {
            viaVar.updateDiskCacheKey(messageDigest);
        }
        this.f2963h.updateDiskCacheKey(messageDigest);
        e62 e62Var = j;
        Class cls = this.g;
        byte[] bytes = (byte[]) e62Var.b(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(ll5.a);
            e62Var.e(cls, bytes);
        }
        messageDigest.update(bytes);
        this.b.h(bArr);
    }
}
