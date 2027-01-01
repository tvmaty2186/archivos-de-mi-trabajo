package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ky {
    public final wy b;
    public final mna c;
    public int a = 0;
    public int d = 8;
    public int[] e = new int[8];
    public int[] f = new int[8];
    public float[] g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3533h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3534i = -1;
    public boolean j = false;

    public ky(wy wyVar, mna mnaVar) {
        this.b = wyVar;
        this.c = mnaVar;
    }

    public final void a(tp9 tp9Var, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int i2 = this.f3533h;
            wy wyVar = this.b;
            if (i2 == -1) {
                this.f3533h = 0;
                this.g[0] = f;
                this.e[0] = tp9Var.b;
                this.f[0] = -1;
                tp9Var.l++;
                tp9Var.a(wyVar);
                this.a++;
                if (this.j) {
                    return;
                }
                int i3 = this.f3534i + 1;
                this.f3534i = i3;
                int[] iArr = this.e;
                if (i3 >= iArr.length) {
                    this.j = true;
                    this.f3534i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i4 = -1;
            for (int i5 = 0; i2 != -1 && i5 < this.a; i5++) {
                int i6 = this.e[i2];
                int i7 = tp9Var.b;
                if (i6 == i7) {
                    float[] fArr = this.g;
                    float f2 = fArr[i2] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i2] = f2;
                    if (f2 == 0.0f) {
                        int i8 = this.f3533h;
                        int[] iArr2 = this.f;
                        if (i2 == i8) {
                            this.f3533h = iArr2[i2];
                        } else {
                            iArr2[i4] = iArr2[i2];
                        }
                        if (z) {
                            tp9Var.b(wyVar);
                        }
                        if (this.j) {
                            this.f3534i = i2;
                        }
                        tp9Var.l--;
                        this.a--;
                        return;
                    }
                    return;
                }
                if (i6 < i7) {
                    i4 = i2;
                }
                i2 = this.f[i2];
            }
            int length = this.f3534i;
            int i9 = length + 1;
            if (this.j) {
                int[] iArr3 = this.e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i9;
            }
            int[] iArr4 = this.e;
            if (length >= iArr4.length && this.a < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = this.e;
                    if (i10 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i10] == -1) {
                        length = i10;
                        break;
                    }
                    i10++;
                }
            }
            int[] iArr6 = this.e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i11 = this.d * 2;
                this.d = i11;
                this.j = false;
                this.f3534i = length - 1;
                this.g = Arrays.copyOf(this.g, i11);
                this.e = Arrays.copyOf(this.e, this.d);
                this.f = Arrays.copyOf(this.f, this.d);
            }
            this.e[length] = tp9Var.b;
            this.g[length] = f;
            int[] iArr7 = this.f;
            if (i4 != -1) {
                iArr7[length] = iArr7[i4];
                iArr7[i4] = length;
            } else {
                iArr7[length] = this.f3533h;
                this.f3533h = length;
            }
            tp9Var.l++;
            tp9Var.a(wyVar);
            this.a++;
            if (!this.j) {
                this.f3534i++;
            }
            int i12 = this.f3534i;
            int[] iArr8 = this.e;
            if (i12 >= iArr8.length) {
                this.j = true;
                this.f3534i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i2 = this.f3533h;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            tp9 tp9Var = ((tp9[]) this.c.d)[this.e[i2]];
            if (tp9Var != null) {
                tp9Var.b(this.b);
            }
            i2 = this.f[i2];
        }
        this.f3533h = -1;
        this.f3534i = -1;
        this.j = false;
        this.a = 0;
    }

    public final float c(tp9 tp9Var) {
        int i2 = this.f3533h;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (this.e[i2] == tp9Var.b) {
                return this.g[i2];
            }
            i2 = this.f[i2];
        }
        return 0.0f;
    }

    public final int d() {
        return this.a;
    }

    public final tp9 e(int i2) {
        int i3 = this.f3533h;
        for (int i4 = 0; i3 != -1 && i4 < this.a; i4++) {
            if (i4 == i2) {
                return ((tp9[]) this.c.d)[this.e[i3]];
            }
            i3 = this.f[i3];
        }
        return null;
    }

    public final float f(int i2) {
        int i3 = this.f3533h;
        for (int i4 = 0; i3 != -1 && i4 < this.a; i4++) {
            if (i4 == i2) {
                return this.g[i3];
            }
            i3 = this.f[i3];
        }
        return 0.0f;
    }

    public final void g(tp9 tp9Var, float f) {
        if (f == 0.0f) {
            h(tp9Var, true);
            return;
        }
        int i2 = this.f3533h;
        wy wyVar = this.b;
        if (i2 == -1) {
            this.f3533h = 0;
            this.g[0] = f;
            this.e[0] = tp9Var.b;
            this.f[0] = -1;
            tp9Var.l++;
            tp9Var.a(wyVar);
            this.a++;
            if (this.j) {
                return;
            }
            int i3 = this.f3534i + 1;
            this.f3534i = i3;
            int[] iArr = this.e;
            if (i3 >= iArr.length) {
                this.j = true;
                this.f3534i = iArr.length - 1;
                return;
            }
            return;
        }
        int i4 = -1;
        for (int i5 = 0; i2 != -1 && i5 < this.a; i5++) {
            int i6 = this.e[i2];
            int i7 = tp9Var.b;
            if (i6 == i7) {
                this.g[i2] = f;
                return;
            }
            if (i6 < i7) {
                i4 = i2;
            }
            i2 = this.f[i2];
        }
        int length = this.f3534i;
        int i8 = length + 1;
        if (this.j) {
            int[] iArr2 = this.e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i8;
        }
        int[] iArr3 = this.e;
        if (length >= iArr3.length && this.a < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.e;
                if (i9 >= iArr4.length) {
                    break;
                }
                if (iArr4[i9] == -1) {
                    length = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr5 = this.e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i10 = this.d * 2;
            this.d = i10;
            this.j = false;
            this.f3534i = length - 1;
            this.g = Arrays.copyOf(this.g, i10);
            this.e = Arrays.copyOf(this.e, this.d);
            this.f = Arrays.copyOf(this.f, this.d);
        }
        this.e[length] = tp9Var.b;
        this.g[length] = f;
        int[] iArr6 = this.f;
        if (i4 != -1) {
            iArr6[length] = iArr6[i4];
            iArr6[i4] = length;
        } else {
            iArr6[length] = this.f3533h;
            this.f3533h = length;
        }
        tp9Var.l++;
        tp9Var.a(wyVar);
        int i11 = this.a + 1;
        this.a = i11;
        if (!this.j) {
            this.f3534i++;
        }
        int[] iArr7 = this.e;
        if (i11 >= iArr7.length) {
            this.j = true;
        }
        if (this.f3534i >= iArr7.length) {
            this.j = true;
            this.f3534i = iArr7.length - 1;
        }
    }

    public final float h(tp9 tp9Var, boolean z) {
        int i2 = this.f3533h;
        if (i2 == -1) {
            return 0.0f;
        }
        int i3 = 0;
        int i4 = -1;
        while (i2 != -1 && i3 < this.a) {
            if (this.e[i2] == tp9Var.b) {
                int i5 = this.f3533h;
                int[] iArr = this.f;
                if (i2 == i5) {
                    this.f3533h = iArr[i2];
                } else {
                    iArr[i4] = iArr[i2];
                }
                if (z) {
                    tp9Var.b(this.b);
                }
                tp9Var.l--;
                this.a--;
                this.e[i2] = -1;
                if (this.j) {
                    this.f3534i = i2;
                }
                return this.g[i2];
            }
            i3++;
            i4 = i2;
            i2 = this.f[i2];
        }
        return 0.0f;
    }

    public final String toString() {
        int i2 = this.f3533h;
        String string = "";
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            StringBuilder sbN = js1.n(string.concat(" -> "));
            sbN.append(this.g[i2]);
            sbN.append(" : ");
            StringBuilder sbN2 = js1.n(sbN.toString());
            sbN2.append(((tp9[]) this.c.d)[this.e[i2]]);
            string = sbN2.toString();
            i2 = this.f[i2];
        }
        return string;
    }
}
