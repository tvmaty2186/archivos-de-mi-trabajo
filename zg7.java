package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zg7 extends l55 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public yg7[] f4736i;
    public int j;
    public int[] k;
    public int l;
    public Object[] m;
    public int n;
    public int o;
    public int p;

    public zg7() {
        super(17);
        this.f4736i = new yg7[16];
        this.k = new int[16];
        this.m = new Object[16];
    }

    public static final int b0(zg7 zg7Var, int i2) {
        zg7Var.getClass();
        if (i2 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i2);
    }

    public final void c0() {
        this.j = 0;
        this.l = 0;
        Arrays.fill(this.m, 0, this.n, (Object) null);
        this.n = 0;
    }

    public final void d0(i0 i0Var, on9 on9Var, kfa kfaVar) {
        int i2;
        if (f0()) {
            pc0 pc0Var = new pc0();
            pc0Var.d = this;
            zg7 zg7Var = (zg7) pc0Var.d;
            do {
                yg7 yg7Var = zg7Var.f4736i[pc0Var.a];
                yg7Var.getClass();
                yg7Var.a(pc0Var, i0Var, on9Var, kfaVar);
                int i3 = pc0Var.a;
                if (i3 >= zg7Var.j) {
                    break;
                }
                yg7 yg7Var2 = zg7Var.f4736i[i3];
                yg7Var2.getClass();
                pc0Var.b += yg7Var2.a;
                pc0Var.c += yg7Var2.b;
                i2 = pc0Var.a + 1;
                pc0Var.a = i2;
            } while (i2 < zg7Var.j);
        }
        c0();
    }

    public final boolean e0() {
        return this.j == 0;
    }

    public final boolean f0() {
        return this.j != 0;
    }

    public final yg7 g0() {
        yg7 yg7Var = this.f4736i[this.j - 1];
        yg7Var.getClass();
        return yg7Var;
    }

    public final void h0(yg7 yg7Var) {
        int i2 = yg7Var.a;
        int i3 = yg7Var.b;
        if (i2 == 0 && i3 == 0) {
            i0(yg7Var);
            return;
        }
        n39.J("Cannot push " + yg7Var + " without arguments because it expects " + i2 + " ints and " + i3 + " objects.");
        throw null;
    }

    public final void i0(yg7 yg7Var) {
        this.o = 0;
        this.p = 0;
        int i2 = this.j;
        yg7[] yg7VarArr = this.f4736i;
        if (i2 == yg7VarArr.length) {
            this.f4736i = (yg7[]) Arrays.copyOf(yg7VarArr, i2 + (i2 > 1024 ? 1024 : i2));
        }
        int i3 = this.l;
        int i4 = yg7Var.a;
        int i5 = yg7Var.b;
        int i6 = i3 + i4;
        int[] iArr = this.k;
        int length = iArr.length;
        if (i6 > length) {
            int i7 = length + (length > 1024 ? 1024 : length);
            if (i7 >= i6) {
                i6 = i7;
            }
            this.k = Arrays.copyOf(iArr, i6);
        }
        int i8 = this.n + i5;
        Object[] objArr = this.m;
        int length2 = objArr.length;
        if (i8 > length2) {
            int i9 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i9 >= i8) {
                i8 = i9;
            }
            this.m = Arrays.copyOf(objArr, i8);
        }
        yg7[] yg7VarArr2 = this.f4736i;
        int i10 = this.j;
        this.j = i10 + 1;
        yg7VarArr2[i10] = yg7Var;
        this.l += yg7Var.a;
        this.n += i5;
    }
}
