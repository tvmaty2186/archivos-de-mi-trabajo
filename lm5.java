package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lm5 {
    public final float a;
    public final float b;
    public mm5 d;
    public mm5 e;
    public final ArrayList c = new ArrayList();
    public int f = -1;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3575h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3576i = -1;

    public lm5(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final void a(float f, float f2, float f3, boolean z, boolean z2) {
        float fAbs;
        float f4 = f3 / 2.0f;
        float f5 = f - f4;
        float f6 = f4 + f;
        float f7 = this.b;
        if (f6 > f7) {
            fAbs = Math.abs(f6 - Math.max(f6 - f3, f7));
        } else {
            fAbs = 0.0f;
            if (f5 < 0.0f) {
                fAbs = Math.abs(f5 - Math.min(f5 + f3, 0.0f));
            }
        }
        b(f, f2, f3, z, z2, fAbs, 0.0f, 0.0f);
    }

    public final void b(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5, float f6) {
        if (f3 <= 0.0f) {
            return;
        }
        ArrayList arrayList = this.c;
        if (z2) {
            if (z) {
                zg0.p("Anchor keylines cannot be focal.");
                return;
            }
            int i2 = this.f3576i;
            if (i2 != -1 && i2 != 0) {
                zg0.p("Anchor keylines must be either the first or last keyline.");
                return;
            }
            this.f3576i = arrayList.size();
        }
        mm5 mm5Var = new mm5(Float.MIN_VALUE, f, f2, f3, z2, f4, f5, f6);
        mm5 mm5Var2 = this.d;
        if (z) {
            if (mm5Var2 == null) {
                this.d = mm5Var;
                this.f = arrayList.size();
            }
            if (this.g != -1 && arrayList.size() - this.g > 1) {
                zg0.p("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                return;
            } else if (f3 != this.d.d) {
                zg0.p("Keylines that are marked as focal must all have the same masked item size.");
                return;
            } else {
                this.e = mm5Var;
                this.g = arrayList.size();
            }
        } else if (mm5Var2 == null && f3 < this.f3575h) {
            zg0.p("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            return;
        } else if (this.e != null && f3 > this.f3575h) {
            zg0.p("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
            return;
        }
        this.f3575h = f3;
        arrayList.add(mm5Var);
    }

    public final void c(float f, float f2, int i2, boolean z, float f3) {
        if (i2 <= 0 || f3 <= 0.0f) {
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            a((i3 * f3) + f, f2, f3, z, false);
        }
    }

    public final nm5 d() {
        if (this.d == null) {
            j2b.h("There must be a keyline marked as focal.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            int size = arrayList2.size();
            float f = this.a;
            if (i2 >= size) {
                return new nm5(f, arrayList, this.f, this.g);
            }
            mm5 mm5Var = (mm5) arrayList2.get(i2);
            arrayList.add(new mm5((i2 * f) + (this.d.b - (this.f * f)), mm5Var.b, mm5Var.c, mm5Var.d, mm5Var.e, mm5Var.f, mm5Var.g, mm5Var.f3652h));
            i2++;
        }
    }
}
