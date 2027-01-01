package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o23 extends j72 {
    public final /* synthetic */ j72 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o23(j72 j72Var) {
        super(28);
        this.d = j72Var;
    }

    @Override // defpackage.j72
    public final Object r(l26 l26Var) {
        Float f = (Float) ((kl9) this.d.c);
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
