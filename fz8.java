package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fz8 extends a1 {
    public int c;
    public int d;
    public final /* synthetic */ gz8 e;

    public fz8(gz8 gz8Var) {
        this.e = gz8Var;
        this.c = gz8Var.size();
        this.d = gz8Var.c;
    }

    @Override // defpackage.a1
    public final void a() {
        int i2 = this.c;
        if (i2 == 0) {
            this.a = 2;
            return;
        }
        gz8 gz8Var = this.e;
        Object[] objArr = gz8Var.a;
        int i3 = this.d;
        this.b = objArr[i3];
        this.a = 1;
        this.d = (i3 + 1) % gz8Var.b;
        this.c = i2 - 1;
    }
}
