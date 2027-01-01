package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rv6 extends mv6 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ rv6(int i2, int i3) {
        this.b = i3;
        this.c = i2;
    }

    @Override // defpackage.mv6
    public final void a(wv6 wv6Var) {
        int i2 = this.b;
        int i3 = this.c;
        wv6Var.getClass();
        switch (i2) {
            case 0:
                wv6Var.b.remove(i3);
                wv6Var.d.remove(i3);
                break;
            case 1:
                wv6Var.g(i3);
                break;
            case 2:
                wv6Var.h(i3);
                break;
            case 3:
                wv6Var.m(i3);
                break;
            case 4:
                wv6Var.s(i3);
                break;
            default:
                wv6Var.u(i3);
                break;
        }
    }
}
