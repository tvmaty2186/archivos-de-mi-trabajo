package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oo0 implements bi3 {
    public final /* synthetic */ int a;
    public final bi3 b;

    public oo0(byte b, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new dm9(35152, 2, "image/png");
                break;
            default:
                this.b = new dm9(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        int i2 = this.a;
        bi3 bi3Var = this.b;
        switch (i2) {
            case 0:
                ((dm9) bi3Var).b(fi3Var);
                break;
            case 1:
                ((dm9) bi3Var).b(fi3Var);
                break;
            default:
                bi3Var.b(fi3Var);
                break;
        }
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) {
        int i2 = this.a;
        bi3 bi3Var = this.b;
        switch (i2) {
            case 0:
                return ((dm9) bi3Var).d(di3Var, sp3Var);
            case 1:
                return ((dm9) bi3Var).d(di3Var, sp3Var);
            default:
                return bi3Var.d(di3Var, sp3Var);
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        int i2 = this.a;
        bi3 bi3Var = this.b;
        switch (i2) {
            case 0:
                return ((dm9) bi3Var).e(di3Var);
            case 1:
                return ((dm9) bi3Var).e(di3Var);
            default:
                return bi3Var.e(di3Var);
        }
    }

    @Override // defpackage.bi3
    public final void release() {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                this.b.release();
                break;
        }
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        int i2 = this.a;
        bi3 bi3Var = this.b;
        switch (i2) {
            case 0:
                ((dm9) bi3Var).seek(j, j2);
                break;
            case 1:
                ((dm9) bi3Var).seek(j, j2);
                break;
            default:
                bi3Var.seek(j, j2);
                break;
        }
    }

    private final void a() {
    }

    private final void f() {
    }

    public oo0(int i2) {
        this.a = 2;
        if ((i2 & 1) != 0) {
            this.b = new dm9(65496, 2, "image/jpeg");
        } else {
            this.b = new vi5();
        }
    }
}
