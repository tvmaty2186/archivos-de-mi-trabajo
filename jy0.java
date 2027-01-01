package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class jy0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pz2 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;

    public /* synthetic */ jy0(pz2 pz2Var, int i2, long j, int i3) {
        this.a = i3;
        this.b = pz2Var;
        this.c = i2;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.o.j(this.b, this.c, this.d);
                break;
            case 1:
                this.b.o.f(this.b, this.c, this.d);
                break;
            default:
                this.b.o.k(this.b, this.c, this.d);
                break;
        }
    }
}
