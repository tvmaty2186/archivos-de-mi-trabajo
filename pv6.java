package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pv6 extends mv6 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ pv6(int i2, int i3, int i4) {
        this.b = i4;
        this.c = i2;
        this.d = i3;
    }

    @Override // defpackage.mv6
    public final void a(wv6 wv6Var) {
        int i2 = this.b;
        int i3 = this.d;
        int i4 = this.c;
        wv6Var.getClass();
        switch (i2) {
            case 0:
                wv6Var.b(i4, i3);
                break;
            case 1:
                wv6Var.c(i4, i3);
                break;
            case 2:
                wv6Var.e(i4, i3);
                break;
            default:
                wv6Var.f(i4, i3);
                break;
        }
    }
}
