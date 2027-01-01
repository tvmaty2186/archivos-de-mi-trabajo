package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class wh3 extends tv5 {
    public final /* synthetic */ xh3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh3(xh3 xh3Var, ds5 ds5Var, jc7 jc7Var) {
        super(xh3Var, ds5Var, jc7Var);
        this.g = xh3Var;
    }

    @Override // defpackage.tv5, defpackage.uv5
    public final boolean d() {
        return this.e.getLifecycle().b().isAtLeast(this.g.observerActiveLevel());
    }
}
