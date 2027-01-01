package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class i32 implements r45 {
    public final s45 a;

    public i32(s45 s45Var) {
        this.a = s45Var;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.a.a.estimateParsedLength();
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        return this.a.a.parseInto(h32Var, charSequence.toString(), i2);
    }
}
