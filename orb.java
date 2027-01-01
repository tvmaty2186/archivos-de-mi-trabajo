package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class orb {
    public CharSequence c;
    public long a = 0;
    public long b = 0;
    public int d = 2;
    public float e = -3.4028235E38f;
    public int f = 1;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3837h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3838i = Integer.MIN_VALUE;
    public float j = 1.0f;
    public int k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    public yw1 a() {
        Layout.Alignment alignment;
        float f = this.f3837h;
        float f2 = -3.4028235E38f;
        if (f == -3.4028235E38f) {
            int i2 = this.d;
            if (i2 != 4) {
                f = i2 != 5 ? 0.5f : 1.0f;
            } else {
                f = 0.0f;
            }
        }
        int i3 = this.f3838i;
        if (i3 == Integer.MIN_VALUE) {
            int i4 = this.d;
            if (i4 == 1) {
                i3 = 0;
            } else if (i4 == 3) {
                i3 = 2;
            } else if (i4 == 4) {
                i3 = 0;
            } else if (i4 != 5) {
                i3 = 1;
            } else {
                i3 = 2;
            }
        }
        yw1 yw1Var = new yw1();
        int i5 = this.d;
        if (i5 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i5 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i5 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 != 5) {
            ij6.t(i5, "Unknown textAlignment: ");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        yw1Var.c = alignment;
        float f3 = this.e;
        int i6 = this.f;
        if (f3 != -3.4028235E38f && i6 == 0 && (f3 < 0.0f || f3 > 1.0f)) {
            f2 = 1.0f;
        } else if (f3 != -3.4028235E38f) {
            f2 = f3;
        } else if (i6 == 0) {
            f2 = 1.0f;
        }
        yw1Var.e = f2;
        yw1Var.f = i6;
        yw1Var.g = this.g;
        yw1Var.f4667h = f;
        yw1Var.f4668i = i3;
        float f4 = this.j;
        if (i3 == 0) {
            f = 1.0f - f;
        } else if (i3 == 1) {
            f = f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
        } else if (i3 != 2) {
            j2b.h(String.valueOf(i3));
            return null;
        }
        yw1Var.l = Math.min(f4, f);
        yw1Var.p = this.k;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            yw1Var.a = charSequence;
        }
        return yw1Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    public zw1 b() {
        Layout.Alignment alignment;
        float f = this.f3837h;
        float f2 = -3.4028235E38f;
        if (f == -3.4028235E38f) {
            int i2 = this.d;
            if (i2 != 4) {
                f = i2 != 5 ? 0.5f : 1.0f;
            } else {
                f = 0.0f;
            }
        }
        int i3 = this.f3838i;
        if (i3 == Integer.MIN_VALUE) {
            int i4 = this.d;
            if (i4 == 1) {
                i3 = 0;
            } else if (i4 == 3) {
                i3 = 2;
            } else if (i4 == 4) {
                i3 = 0;
            } else if (i4 != 5) {
                i3 = 1;
            } else {
                i3 = 2;
            }
        }
        zw1 zw1Var = new zw1();
        int i5 = this.d;
        if (i5 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i5 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i5 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 != 5) {
            hw6.u0();
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        zw1Var.c = alignment;
        float f3 = this.e;
        int i6 = this.f;
        if (f3 != -3.4028235E38f && i6 == 0 && (f3 < 0.0f || f3 > 1.0f)) {
            f2 = 1.0f;
        } else if (f3 != -3.4028235E38f) {
            f2 = f3;
        } else if (i6 == 0) {
            f2 = 1.0f;
        }
        zw1Var.e = f2;
        zw1Var.f = i6;
        zw1Var.g = this.g;
        zw1Var.f4779h = f;
        zw1Var.f4780i = i3;
        float f4 = this.j;
        if (i3 == 0) {
            f = 1.0f - f;
        } else if (i3 == 1) {
            f = f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
        } else if (i3 != 2) {
            j2b.h(String.valueOf(i3));
            return null;
        }
        zw1Var.l = Math.min(f4, f);
        zw1Var.p = this.k;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            zw1Var.a = charSequence;
        }
        return zw1Var;
    }
}
