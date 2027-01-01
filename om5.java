package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class om5 {
    public final nm5 a;
    public final List b;
    public final List c;
    public final float[] d;
    public final float[] e;
    public final float f;
    public final float g;

    public om5(nm5 nm5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.a = nm5Var;
        this.b = Collections.unmodifiableList(arrayList);
        this.c = Collections.unmodifiableList(arrayList2);
        float f = ((nm5) yz0.e(1, arrayList)).b().a - nm5Var.b().a;
        this.f = f;
        float f2 = nm5Var.d().a - ((nm5) yz0.e(1, arrayList2)).d().a;
        this.g = f2;
        this.d = d(f, arrayList, true);
        this.e = d(f2, arrayList2, false);
    }

    public static float[] d(float f, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        float[] fArr = new float[size];
        int i2 = 1;
        while (i2 < size) {
            int i3 = i2 - 1;
            nm5 nm5Var = (nm5) arrayList.get(i3);
            nm5 nm5Var2 = (nm5) arrayList.get(i2);
            fArr[i2] = i2 == size + (-1) ? 1.0f : fArr[i3] + ((z ? nm5Var2.b().a - nm5Var.b().a : nm5Var.d().a - nm5Var2.d().a) / f);
            i2++;
        }
        return fArr;
    }

    public static nm5 e(nm5 nm5Var, int i2, int i3, float f, int i4, int i5, float f2) {
        ArrayList arrayList = new ArrayList(nm5Var.b);
        arrayList.add(i3, (mm5) arrayList.remove(i2));
        lm5 lm5Var = new lm5(nm5Var.a, f2);
        float f3 = f;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            mm5 mm5Var = (mm5) arrayList.get(i6);
            float f4 = mm5Var.d;
            lm5Var.b((f4 / 2.0f) + f3, mm5Var.c, f4, i6 >= i4 && i6 <= i5, mm5Var.e, mm5Var.f, 0.0f, 0.0f);
            f3 += mm5Var.d;
            i6++;
        }
        return lm5Var.d();
    }

    public static nm5 f(nm5 nm5Var, float f, float f2, boolean z, float f3) {
        int i2;
        List list = nm5Var.b;
        ArrayList arrayList = new ArrayList(list);
        float f4 = nm5Var.a;
        lm5 lm5Var = new lm5(f4, f2);
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((mm5) it.next()).e) {
                i3++;
            }
        }
        float size = f / (list.size() - i3);
        float f5 = z ? f : 0.0f;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            mm5 mm5Var = (mm5) arrayList.get(i4);
            if (mm5Var.e) {
                i2 = i4;
                lm5Var.b(mm5Var.b, mm5Var.c, mm5Var.d, false, true, mm5Var.f, 0.0f, 0.0f);
            } else {
                i2 = i4;
                boolean z2 = i2 >= nm5Var.c && i2 <= nm5Var.d;
                float f6 = mm5Var.d - size;
                float fA = s01.a(f6, f4, f3);
                float f7 = (f6 / 2.0f) + f5;
                float f8 = f7 - mm5Var.b;
                float f9 = mm5Var.f;
                float f10 = f8;
                if (!z) {
                    f8 = 0.0f;
                }
                if (z) {
                    f10 = 0.0f;
                }
                lm5Var.b(f7, fA, f6, z2, false, f9, f8, f10);
                f5 += f6;
            }
            i4 = i2 + 1;
        }
        return lm5Var.d();
    }

    public final nm5 a() {
        return (nm5) v10.c(1, this.c);
    }

    public final nm5 b(float f, float f2, float f3) {
        float fB;
        List list;
        float[] fArr;
        float[] fArr2;
        float f4 = this.f;
        float f5 = f2 + f4;
        float f6 = this.g;
        float f7 = f3 - f6;
        float f8 = c().a().g;
        float f9 = a().c().f3652h;
        if (f4 == f8) {
            f5 += f8;
        }
        if (f6 == f9) {
            f7 -= f9;
        }
        if (f < f5) {
            fB = ho.b(1.0f, 0.0f, f2, f5, f);
            list = this.b;
            fArr = this.d;
        } else {
            if (f <= f7) {
                return this.a;
            }
            fB = ho.b(0.0f, 1.0f, f7, f3, f);
            list = this.c;
            fArr = this.e;
        }
        int size = list.size();
        float f10 = fArr[0];
        int i2 = 1;
        while (true) {
            if (i2 >= size) {
                fArr2 = new float[]{0.0f, 0.0f, 0.0f};
                break;
            }
            float f11 = fArr[i2];
            if (fB <= f11) {
                fArr2 = new float[]{ho.b(0.0f, 1.0f, f10, f11, fB), i2 - 1, i2};
                break;
            }
            i2++;
            f10 = f11;
        }
        nm5 nm5Var = (nm5) list.get((int) fArr2[1]);
        nm5 nm5Var2 = (nm5) list.get((int) fArr2[2]);
        float f12 = fArr2[0];
        float f13 = nm5Var.a;
        List list2 = nm5Var.b;
        if (f13 != nm5Var2.a) {
            zg0.p("Keylines being linearly interpolated must have the same item size.");
            return null;
        }
        List list3 = nm5Var2.b;
        if (list2.size() != list3.size()) {
            zg0.p("Keylines being linearly interpolated must have the same number of keylines.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list2.size(); i3++) {
            mm5 mm5Var = (mm5) list2.get(i3);
            mm5 mm5Var2 = (mm5) list3.get(i3);
            arrayList.add(new mm5(ho.a(mm5Var.a, mm5Var2.a, f12), ho.a(mm5Var.b, mm5Var2.b, f12), ho.a(mm5Var.c, mm5Var2.c, f12), ho.a(mm5Var.d, mm5Var2.d, f12), false, 0.0f, 0.0f, 0.0f));
        }
        return new nm5(nm5Var.a, arrayList, ho.c(f12, nm5Var.c, nm5Var2.c), ho.c(f12, nm5Var.d, nm5Var2.d));
    }

    public final nm5 c() {
        return (nm5) v10.c(1, this.b);
    }
}
