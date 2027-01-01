package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class s45 implements r45 {
    public final r45 a;

    public s45(r45 r45Var) {
        this.a = r45Var;
    }

    public static s45 a(r45 r45Var) {
        if (r45Var instanceof i32) {
            return ((i32) r45Var).a;
        }
        if (r45Var instanceof s45) {
            return (s45) r45Var;
        }
        if (r45Var == null) {
            return null;
        }
        return new s45(r45Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s45) {
            return this.a.equals(((s45) obj).a);
        }
        return false;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.a.estimateParsedLength();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        return this.a.parseInto(h32Var, charSequence, i2);
    }
}
