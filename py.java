package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class py extends bx4 {
    public final /* synthetic */ int d;
    public final /* synthetic */ uy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py(uy uyVar, int i2) {
        super(uyVar.c);
        this.d = i2;
        switch (i2) {
            case 1:
                this.e = uyVar;
                super(uyVar.c);
                break;
            default:
                this.e = uyVar;
                break;
        }
    }

    @Override // defpackage.bx4
    public final Object a(int i2) {
        int i3 = this.d;
        uy uyVar = this.e;
        switch (i3) {
            case 0:
                return uyVar.f(i2);
            default:
                return uyVar.k(i2);
        }
    }

    @Override // defpackage.bx4
    public final void b(int i2) {
        int i3 = this.d;
        uy uyVar = this.e;
        switch (i3) {
            case 0:
                uyVar.i(i2);
                break;
            default:
                uyVar.i(i2);
                break;
        }
    }
}
