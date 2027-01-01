package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cz extends x0 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz(Object obj, int i2, int i3) {
        super(i2, 0);
        this.c = i3;
        this.d = obj;
    }

    @Override // defpackage.x0
    public final Object a(int i2) {
        int i3 = this.c;
        Object obj = this.d;
        switch (i3) {
            case 0:
                dz dzVar = (dz) obj;
                xz8.m(i2, dzVar.a.size());
                return new bz(dzVar, i2);
            default:
                return ((Iterable[]) ((et3) obj).c)[i2].iterator();
        }
    }
}
