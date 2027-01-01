package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dw5 {
    public final int a;
    public final long b;

    public dw5(int i2, long j) {
        bxb.h(j >= 0);
        this.a = i2;
        this.b = j;
    }

    public static dw5 b(di3 di3Var, gl7 gl7Var) {
        di3Var.peekFully(gl7Var.a, 0, 8);
        gl7Var.F(0);
        return new dw5(gl7Var.g(), gl7Var.k(), false);
    }

    public static dw5 c(ei3 ei3Var, hl7 hl7Var) {
        ei3Var.peekFully(hl7Var.a, 0, 8);
        hl7Var.A(0);
        return new dw5(hl7Var.d(), hl7Var.h(), false);
    }

    public boolean a() {
        int i2 = this.a;
        return i2 == 0 || i2 == 1;
    }

    public /* synthetic */ dw5(int i2, long j, boolean z) {
        this.a = i2;
        this.b = j;
    }
}
