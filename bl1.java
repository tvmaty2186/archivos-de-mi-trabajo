package defpackage;

import androidx.compose.runtime.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bl1 {
    public final d a;
    public c41 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final m10 d = new m10(8);
    public final boolean e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yr f362h = new yr(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f363i = -1;
    public int j = -1;
    public int k = -1;

    public bl1(d dVar, c41 c41Var) {
        this.a = dVar;
        this.b = c41Var;
    }

    public final void a() {
        c();
        yr yrVar = this.f362h;
        if (yrVar.a.isEmpty()) {
            this.g++;
        } else {
            ArrayList arrayList = yrVar.a;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        Throwable th;
        int i2 = this.g;
        int i3 = 1;
        int i4 = 0;
        if (i2 > 0) {
            zg7 zg7Var = this.b.f403i;
            xg7 xg7Var = xg7.c;
            int i5 = xg7Var.b;
            zg7Var.i0(xg7Var);
            f94.K(zg7Var, 0, i2);
            int i6 = zg7Var.o;
            int i7 = xg7Var.a;
            th = null;
            if (i6 != zg7.b0(zg7Var, i7) || zg7Var.p != zg7.b0(zg7Var, i5)) {
                StringBuilder sb = new StringBuilder();
                int i8 = 0;
                int i9 = 0;
                while (i8 < i7) {
                    int i10 = i3;
                    if (((i3 << i8) & zg7Var.o) != 0) {
                        if (i9 > 0) {
                            sb.append(", ");
                        }
                        sb.append(xg7Var.b(i8));
                        i9++;
                    }
                    i8++;
                    i3 = i10;
                }
                int i11 = i3;
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                int i12 = 0;
                while (i4 < i5) {
                    int i13 = i5;
                    if ((zg7Var.p & (i11 << i4)) != 0) {
                        if (i9 > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xg7Var.c(i4));
                        i12++;
                    }
                    i4++;
                    i5 = i13;
                }
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(xg7Var);
                sb3.append(". Not all arguments were provided. Missing ");
                sb3.append(i9);
                sb3.append(" int arguments (");
                yz0.l(i12, string, ") and ", " object arguments (", sb3);
                yz0.s(sb3, string2, ").");
                throw null;
            }
            this.g = 0;
        } else {
            th = null;
        }
        yr yrVar = this.f362h;
        ArrayList arrayList = yrVar.a;
        ArrayList arrayList2 = yrVar.a;
        if (arrayList.isEmpty()) {
            return;
        }
        c41 c41Var = this.b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i14 = 0; i14 < size; i14++) {
            objArr[i14] = arrayList2.get(i14);
        }
        c41Var.getClass();
        if (size != 0) {
            zg7 zg7Var2 = c41Var.f403i;
            bg7 bg7Var = bg7.c;
            int i15 = bg7Var.b;
            int i16 = bg7Var.a;
            zg7Var2.i0(bg7Var);
            f94.L(zg7Var2, 0, objArr);
            if (zg7Var2.o != zg7.b0(zg7Var2, i16) || zg7Var2.p != zg7.b0(zg7Var2, i15)) {
                StringBuilder sb4 = new StringBuilder();
                int i17 = 0;
                for (int i18 = 0; i18 < i16; i18++) {
                    if ((zg7Var2.o & (1 << i18)) != 0) {
                        if (i17 > 0) {
                            sb4.append(", ");
                        }
                        sb4.append(bg7Var.b(i18));
                        i17++;
                    }
                }
                String string3 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                int i19 = 0;
                int i20 = 0;
                while (i19 < i15) {
                    int i21 = i15;
                    if ((zg7Var2.p & (1 << i19)) != 0) {
                        if (i17 > 0) {
                            sb5.append(", ");
                        }
                        sb5.append(bg7Var.c(i19));
                        i20++;
                    }
                    i19++;
                    i15 = i21;
                }
                String string4 = sb5.toString();
                StringBuilder sb6 = new StringBuilder("Error while pushing ");
                sb6.append(bg7Var);
                sb6.append(". Not all arguments were provided. Missing ");
                sb6.append(i17);
                sb6.append(" int arguments (");
                yz0.l(i20, string3, ") and ", " object arguments (", sb6);
                yz0.s(sb6, string4, ").");
                throw th;
            }
        }
        arrayList2.clear();
    }

    public final void c() {
        int i2 = this.l;
        if (i2 > 0) {
            int i3 = this.f363i;
            int i4 = 1;
            if (i3 >= 0) {
                b();
                zg7 zg7Var = this.b.f403i;
                og7 og7Var = og7.c;
                int i5 = og7Var.b;
                zg7Var.i0(og7Var);
                f94.K(zg7Var, 0, i3);
                f94.K(zg7Var, 1, i2);
                int i6 = zg7Var.o;
                int i7 = og7Var.a;
                if (i6 != zg7.b0(zg7Var, i7) || zg7Var.p != zg7.b0(zg7Var, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < i7) {
                        int i10 = i4;
                        if ((zg7Var.o & (i4 << i8)) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(og7Var.b(i8));
                            i9++;
                        }
                        i8++;
                        i4 = i10;
                    }
                    int i11 = i4;
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < i5) {
                        int i14 = i5;
                        if ((zg7Var.p & (i11 << i13)) != 0) {
                            if (i9 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(og7Var.c(i13));
                            i12++;
                        }
                        i13++;
                        i5 = i14;
                    }
                    String string2 = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(og7Var);
                    sb3.append(". Not all arguments were provided. Missing ");
                    sb3.append(i9);
                    sb3.append(" int arguments (");
                    yz0.l(i12, string, ") and ", " object arguments (", sb3);
                    yz0.s(sb3, string2, ").");
                    throw null;
                }
                this.f363i = -1;
            } else {
                int i15 = this.k;
                int i16 = this.j;
                b();
                zg7 zg7Var2 = this.b.f403i;
                lg7 lg7Var = lg7.c;
                int i17 = lg7Var.b;
                zg7Var2.i0(lg7Var);
                f94.K(zg7Var2, 1, i15);
                f94.K(zg7Var2, 0, i16);
                f94.K(zg7Var2, 2, i2);
                int i18 = zg7Var2.o;
                int i19 = lg7Var.a;
                if (i18 != zg7.b0(zg7Var2, i19) || zg7Var2.p != zg7.b0(zg7Var2, i17)) {
                    StringBuilder sb4 = new StringBuilder();
                    int i20 = 0;
                    for (int i21 = 0; i21 < i19; i21++) {
                        if ((zg7Var2.o & (1 << i21)) != 0) {
                            if (i20 > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(lg7Var.b(i21));
                            i20++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sb5 = new StringBuilder();
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < i17) {
                        int i24 = i17;
                        if ((zg7Var2.p & (1 << i22)) != 0) {
                            if (i20 > 0) {
                                sb5.append(", ");
                            }
                            sb5.append(lg7Var.c(i22));
                            i23++;
                        }
                        i22++;
                        i17 = i24;
                    }
                    String string4 = sb5.toString();
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(lg7Var);
                    sb6.append(". Not all arguments were provided. Missing ");
                    sb6.append(i20);
                    sb6.append(" int arguments (");
                    yz0.l(i23, string3, ") and ", " object arguments (", sb6);
                    yz0.s(sb6, string4, ").");
                    throw null;
                }
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        ln9 ln9Var = this.a.F;
        int i2 = z ? ln9Var.f3579i : ln9Var.g;
        int i3 = i2 - this.f;
        if (i3 < 0) {
            iw6.o("Tried to seek backward");
            throw null;
        }
        if (i3 > 0) {
            zg7 zg7Var = this.b.f403i;
            zf7 zf7Var = zf7.c;
            int i4 = zf7Var.b;
            zg7Var.i0(zf7Var);
            f94.K(zg7Var, 0, i3);
            int i5 = zg7Var.o;
            int i6 = zf7Var.a;
            if (i5 == zg7.b0(zg7Var, i6) && zg7Var.p == zg7.b0(zg7Var, i4)) {
                this.f = i2;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                if (((1 << i8) & zg7Var.o) != 0) {
                    if (i7 > 0) {
                        sb.append(", ");
                    }
                    sb.append(zf7Var.b(i8));
                    i7++;
                }
            }
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < i4; i10++) {
                if (((1 << i10) & zg7Var.p) != 0) {
                    if (i7 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(zf7Var.c(i10));
                    i9++;
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(zf7Var);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i7);
            sb3.append(" int arguments (");
            yz0.l(i9, string, ") and ", " object arguments (", sb3);
            yz0.s(sb3, string2, ").");
            throw null;
        }
    }

    public final void e(int i2, int i3) {
        if (i3 > 0) {
            if (!(i2 >= 0)) {
                iw6.o("Invalid remove index " + i2);
                throw null;
            }
            if (this.f363i == i2) {
                this.l += i3;
                return;
            }
            c();
            this.f363i = i2;
            this.l = i3;
        }
    }
}
