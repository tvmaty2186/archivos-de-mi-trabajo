package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class va0 implements bi3 {
    public final /* synthetic */ int a;
    public final gl7 b;
    public final dm9 c;

    public va0(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new gl7(4);
                this.c = new dm9(-1, -1, "image/heif");
                break;
            case 2:
                this.b = new gl7(4);
                this.c = new dm9(-1, -1, "image/webp");
                break;
            default:
                this.b = new gl7(4);
                this.c = new dm9(-1, -1, "image/avif");
                break;
        }
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        int i2 = this.a;
        dm9 dm9Var = this.c;
        switch (i2) {
            case 0:
                dm9Var.b(fi3Var);
                break;
            case 1:
                dm9Var.b(fi3Var);
                break;
            default:
                dm9Var.b(fi3Var);
                break;
        }
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c.d(di3Var, sp3Var);
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        int i2 = this.a;
        gl7 gl7Var = this.b;
        switch (i2) {
            case 0:
                y72 y72Var = (y72) di3Var;
                y72Var.b(4, false);
                gl7Var.C(4);
                y72Var.peekFully(gl7Var.a, 0, 4, false);
                if (gl7Var.v() == 1718909296) {
                    gl7Var.C(4);
                    y72Var.peekFully(gl7Var.a, 0, 4, false);
                    if (gl7Var.v() == 1635150182) {
                        return true;
                    }
                }
                return false;
            case 1:
                y72 y72Var2 = (y72) di3Var;
                y72Var2.b(4, false);
                gl7Var.C(4);
                y72Var2.peekFully(gl7Var.a, 0, 4, false);
                if (gl7Var.v() == 1718909296) {
                    gl7Var.C(4);
                    y72Var2.peekFully(gl7Var.a, 0, 4, false);
                    if (gl7Var.v() == 1751476579) {
                        return true;
                    }
                }
                return false;
            default:
                gl7Var.C(4);
                y72 y72Var3 = (y72) di3Var;
                y72Var3.peekFully(gl7Var.a, 0, 4, false);
                if (gl7Var.v() == 1380533830) {
                    y72Var3.b(4, false);
                    gl7Var.C(4);
                    y72Var3.peekFully(gl7Var.a, 0, 4, false);
                    if (gl7Var.v() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.bi3
    public final void release() {
        int i2 = this.a;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        switch (this.a) {
            case 0:
                this.c.seek(j, j2);
                break;
            case 1:
                this.c.seek(j, j2);
                break;
            default:
                this.c.seek(j, j2);
                break;
        }
    }

    private final void a() {
    }

    private final void f() {
    }

    private final void g() {
    }
}
