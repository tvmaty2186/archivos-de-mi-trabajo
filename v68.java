package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v68 extends wy {
    public tp9[] f;
    public tp9[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ah6 f4360i;

    @Override // defpackage.wy
    public final tp9 d(boolean[] zArr) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.f4359h; i3++) {
            tp9[] tp9VarArr = this.f;
            tp9 tp9Var = tp9VarArr[i3];
            if (!zArr[tp9Var.b]) {
                ah6 ah6Var = this.f4360i;
                ah6Var.b = tp9Var;
                int i4 = 8;
                if (i2 != -1) {
                    tp9 tp9Var2 = tp9VarArr[i2];
                    while (i4 >= 0) {
                        float f = tp9Var2.f4223h[i4];
                        float f2 = ((tp9) ah6Var.b).f4223h[i4];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i2 = i3;
                            break;
                            break;
                        }
                        i4--;
                    }
                } else {
                    while (i4 >= 0) {
                        float f3 = ((tp9) ah6Var.b).f4223h[i4];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i2 = i3;
                            break;
                        }
                        i4--;
                    }
                }
            }
        }
        if (i2 == -1) {
            return null;
        }
        return this.f[i2];
    }

    @Override // defpackage.wy
    public final boolean e() {
        return this.f4359h == 0;
    }

    @Override // defpackage.wy
    public final void i(et5 et5Var, wy wyVar, boolean z) {
        tp9 tp9Var = wyVar.a;
        if (tp9Var == null) {
            return;
        }
        float[] fArr = tp9Var.f4223h;
        ky kyVar = wyVar.d;
        int iD = kyVar.d();
        for (int i2 = 0; i2 < iD; i2++) {
            tp9 tp9VarE = kyVar.e(i2);
            float f = kyVar.f(i2);
            ah6 ah6Var = this.f4360i;
            ah6Var.b = tp9VarE;
            if (tp9VarE.a) {
                boolean z2 = true;
                for (int i3 = 0; i3 < 9; i3++) {
                    float[] fArr2 = ((tp9) ah6Var.b).f4223h;
                    float f2 = (fArr[i3] * f) + fArr2[i3];
                    fArr2[i3] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((tp9) ah6Var.b).f4223h[i3] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((v68) ah6Var.c).k((tp9) ah6Var.b);
                }
            } else {
                for (int i4 = 0; i4 < 9; i4++) {
                    float f3 = fArr[i4];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((tp9) ah6Var.b).f4223h[i4] = f4;
                    } else {
                        ((tp9) ah6Var.b).f4223h[i4] = 0.0f;
                    }
                }
                j(tp9VarE);
            }
            this.b = (wyVar.b * f) + this.b;
        }
        k(tp9Var);
    }

    public final void j(tp9 tp9Var) {
        int i2;
        tp9[] tp9VarArr;
        int i3 = this.f4359h + 1;
        tp9[] tp9VarArr2 = this.f;
        if (i3 > tp9VarArr2.length) {
            tp9[] tp9VarArr3 = (tp9[]) Arrays.copyOf(tp9VarArr2, tp9VarArr2.length * 2);
            this.f = tp9VarArr3;
            this.g = (tp9[]) Arrays.copyOf(tp9VarArr3, tp9VarArr3.length * 2);
        }
        tp9[] tp9VarArr4 = this.f;
        int i4 = this.f4359h;
        tp9VarArr4[i4] = tp9Var;
        int i5 = i4 + 1;
        this.f4359h = i5;
        if (i5 > 1 && tp9VarArr4[i4].b > tp9Var.b) {
            int i6 = 0;
            while (true) {
                i2 = this.f4359h;
                tp9VarArr = this.g;
                if (i6 >= i2) {
                    break;
                }
                tp9VarArr[i6] = this.f[i6];
                i6++;
            }
            Arrays.sort(tp9VarArr, 0, i2, new se7(25));
            for (int i7 = 0; i7 < this.f4359h; i7++) {
                this.f[i7] = this.g[i7];
            }
        }
        tp9Var.a = true;
        tp9Var.a(this);
    }

    public final void k(tp9 tp9Var) {
        int i2 = 0;
        while (i2 < this.f4359h) {
            if (this.f[i2] == tp9Var) {
                while (true) {
                    int i3 = this.f4359h;
                    if (i2 >= i3 - 1) {
                        this.f4359h = i3 - 1;
                        tp9Var.a = false;
                        return;
                    } else {
                        tp9[] tp9VarArr = this.f;
                        int i4 = i2 + 1;
                        tp9VarArr[i2] = tp9VarArr[i4];
                        i2 = i4;
                    }
                }
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.wy
    public final String toString() {
        ah6 ah6Var = this.f4360i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i2 = 0; i2 < this.f4359h; i2++) {
            ah6Var.b = this.f[i2];
            str = str + ah6Var + " ";
        }
        return str;
    }
}
