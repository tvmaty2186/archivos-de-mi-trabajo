package defpackage;

import androidx.constraintlayout.core.SolverVariable$Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tp9 implements Comparable {
    public boolean a;
    public float e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SolverVariable$Type f4224i;
    public int b = -1;
    public int c = -1;
    public int d = 0;
    public boolean f = false;
    public final float[] g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f4223h = new float[9];
    public wy[] j = new wy[16];
    public int k = 0;
    public int l = 0;

    public tp9(SolverVariable$Type solverVariable$Type) {
        this.f4224i = solverVariable$Type;
    }

    public final void a(wy wyVar) {
        int i2 = 0;
        while (true) {
            int i3 = this.k;
            wy[] wyVarArr = this.j;
            if (i2 >= i3) {
                if (i3 >= wyVarArr.length) {
                    this.j = (wy[]) Arrays.copyOf(wyVarArr, wyVarArr.length * 2);
                }
                wy[] wyVarArr2 = this.j;
                int i4 = this.k;
                wyVarArr2[i4] = wyVar;
                this.k = i4 + 1;
                return;
            }
            if (wyVarArr[i2] == wyVar) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final void b(wy wyVar) {
        int i2 = this.k;
        int i3 = 0;
        while (i3 < i2) {
            if (this.j[i3] == wyVar) {
                while (i3 < i2 - 1) {
                    wy[] wyVarArr = this.j;
                    int i4 = i3 + 1;
                    wyVarArr[i3] = wyVarArr[i4];
                    i3 = i4;
                }
                this.k--;
                return;
            }
            i3++;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.b - ((tp9) obj).b;
    }

    public final void d() {
        this.f4224i = SolverVariable$Type.UNKNOWN;
        this.d = 0;
        this.b = -1;
        this.c = -1;
        this.e = 0.0f;
        this.f = false;
        int i2 = this.k;
        for (int i3 = 0; i3 < i2; i3++) {
            this.j[i3] = null;
        }
        this.k = 0;
        this.l = 0;
        this.a = false;
        Arrays.fill(this.f4223h, 0.0f);
    }

    public final void e(et5 et5Var, float f) {
        this.e = f;
        this.f = true;
        int i2 = this.k;
        this.c = -1;
        for (int i3 = 0; i3 < i2; i3++) {
            this.j[i3].h(et5Var, this, false);
        }
        this.k = 0;
    }

    public final void f(et5 et5Var, wy wyVar) {
        int i2 = this.k;
        for (int i3 = 0; i3 < i2; i3++) {
            this.j[i3].i(et5Var, wyVar, false);
        }
        this.k = 0;
    }

    public final String toString() {
        return "" + this.b;
    }
}
