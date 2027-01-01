package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class uv6 extends mv6 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ double d;

    public /* synthetic */ uv6(int i2, int i3, double d) {
        this.b = i3;
        this.c = i2;
        this.d = d;
    }

    @Override // defpackage.mv6
    public final void a(wv6 wv6Var) {
        int i2 = this.b;
        double d = this.d;
        int i3 = this.c;
        wv6Var.getClass();
        switch (i2) {
            case 0:
                wv6Var.o(i3, d);
                break;
            default:
                wv6Var.p(i3, d);
                break;
        }
    }
}
