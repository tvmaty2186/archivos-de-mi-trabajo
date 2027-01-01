package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pd7 implements rl6 {
    public static volatile jd7 c;
    public final /* synthetic */ int a;
    public final Object b;

    public pd7(int i2) {
        this.a = i2;
        switch (i2) {
            case 2:
                this.b = new iy4(6);
                break;
            default:
                this.b = new gc1(7);
                break;
        }
    }

    @Override // defpackage.rl6
    public final ql6 a(ve9 ve9Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new vu0((ey0) obj, 3);
            case 1:
                return new vu0((gc1) obj, 1);
            default:
                return new cm4((iy4) obj);
        }
    }

    public pd7(ey0 ey0Var) {
        this.a = 0;
        this.b = ey0Var;
    }
}
