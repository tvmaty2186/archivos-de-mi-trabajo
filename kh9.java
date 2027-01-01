package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kh9 extends re0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final eh9 f3493i;
    public final Path j;
    public Path k;
    public Path l;
    public ArrayList m;

    public kh9(List list) {
        super(list);
        this.f3493i = new eh9();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x016f  */
    @Override // defpackage.re0
    public final Object g(hm5 hm5Var, float f) {
        eh9 eh9Var;
        eh9 eh9Var2;
        int i2;
        int i3;
        eh9 eh9Var3;
        eh9 eh9Var4 = (eh9) hm5Var.b;
        eh9 eh9Var5 = (eh9) hm5Var.c;
        eh9 eh9Var6 = eh9Var5 == null ? eh9Var4 : eh9Var5;
        eh9 eh9Var7 = this.f3493i;
        ArrayList arrayList = eh9Var7.a;
        if (eh9Var7.b == null) {
            eh9Var7.b = new PointF();
        }
        boolean z = eh9Var4.c;
        ArrayList arrayList2 = eh9Var4.a;
        boolean z2 = true;
        eh9Var7.c = z || eh9Var6.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = eh9Var6.a;
        if (size != arrayList3.size()) {
            dz5.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new xw1());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = eh9Var4.b;
        PointF pointF2 = eh9Var6.b;
        eh9Var7.a(fl6.f(pointF.x, pointF2.x, f), fl6.f(pointF.y, pointF2.y, f));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            xw1 xw1Var = (xw1) arrayList2.get(size4);
            xw1 xw1Var2 = (xw1) arrayList3.get(size4);
            PointF pointF3 = xw1Var.a;
            PointF pointF4 = xw1Var.b;
            PointF pointF5 = xw1Var.c;
            boolean z3 = z2;
            PointF pointF6 = xw1Var2.a;
            PointF pointF7 = xw1Var2.b;
            PointF pointF8 = xw1Var2.c;
            ((xw1) arrayList.get(size4)).a.set(fl6.f(pointF3.x, pointF6.x, f), fl6.f(pointF3.y, pointF6.y, f));
            ((xw1) arrayList.get(size4)).b.set(fl6.f(pointF4.x, pointF7.x, f), fl6.f(pointF4.y, pointF7.y, f));
            ((xw1) arrayList.get(size4)).c.set(fl6.f(pointF5.x, pointF8.x, f), fl6.f(pointF5.y, pointF8.y, f));
            size4--;
            z2 = z3;
            arrayList2 = arrayList2;
            eh9Var7 = eh9Var7;
            arrayList3 = arrayList3;
        }
        eh9 eh9Var8 = eh9Var7;
        boolean z4 = z2;
        ArrayList arrayList4 = this.m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            eh9Var = eh9Var8;
            while (true) {
                ArrayList arrayList5 = eh9Var.a;
                if (size5 < 0) {
                    break;
                }
                a19 a19Var = (a19) this.m.get(size5);
                a19Var.getClass();
                if (arrayList5.size() <= 2) {
                    i2 = size5;
                } else {
                    float fFloatValue = ((Float) a19Var.b.f()).floatValue();
                    if (fFloatValue == 0.0f) {
                        i2 = size5;
                    } else {
                        boolean z5 = eh9Var.c;
                        int size6 = arrayList5.size() - 1;
                        int i4 = 0;
                        while (size6 >= 0) {
                            xw1 xw1Var3 = (xw1) arrayList5.get(size6);
                            xw1 xw1Var4 = (xw1) arrayList5.get(a19.a(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z5) ? xw1Var4.c : eh9Var.b;
                            int i5 = size5;
                            i4 = (((size6 != 0 || z5) ? xw1Var4.b : pointF9).equals(pointF9) && xw1Var3.a.equals(pointF9) && !((eh9Var.c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z4)) ? i4 + 2 : i4 + 1;
                            size6--;
                            size5 = i5;
                        }
                        i2 = size5;
                        eh9 eh9Var9 = a19Var.c;
                        if (eh9Var9 == null || eh9Var9.a.size() != i4) {
                            ArrayList arrayList6 = new ArrayList(i4);
                            for (int i6 = 0; i6 < i4; i6++) {
                                arrayList6.add(new xw1());
                            }
                            i3 = 0;
                            a19Var.c = new eh9(new PointF(0.0f, 0.0f), false, arrayList6);
                        } else {
                            i3 = 0;
                        }
                        eh9 eh9Var10 = a19Var.c;
                        eh9Var10.c = z5;
                        PointF pointF10 = eh9Var.b;
                        eh9Var10.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = eh9Var10.a;
                        boolean z6 = eh9Var.c;
                        int i7 = i3;
                        int i8 = i7;
                        while (i7 < arrayList5.size()) {
                            xw1 xw1Var5 = (xw1) arrayList5.get(i7);
                            xw1 xw1Var6 = (xw1) arrayList5.get(a19.a(i7 - 1, arrayList5.size()));
                            xw1 xw1Var7 = (xw1) arrayList5.get(a19.a(i7 - 2, arrayList5.size()));
                            PointF pointF11 = (i7 != 0 || z6) ? xw1Var6.c : eh9Var.b;
                            PointF pointF12 = (i7 != 0 || z6) ? xw1Var6.b : pointF11;
                            float f2 = fFloatValue;
                            PointF pointF13 = xw1Var5.a;
                            PointF pointF14 = xw1Var7.c;
                            boolean z7 = z6;
                            PointF pointF15 = xw1Var5.c;
                            boolean z8 = (eh9Var.c || !(i7 == 0 || i7 == arrayList5.size() + (-1))) ? false : z4;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z8) {
                                float f3 = pointF11.x;
                                float f4 = f3 - pointF14.x;
                                float f5 = pointF11.y;
                                float f6 = f5 - pointF14.y;
                                float f7 = pointF15.x - f3;
                                float f8 = pointF15.y - f5;
                                eh9 eh9Var11 = eh9Var;
                                float fHypot = (float) Math.hypot(f4, f6);
                                float fHypot2 = (float) Math.hypot(f7, f8);
                                float fMin = Math.min(f2 / fHypot, 0.5f);
                                float fMin2 = Math.min(f2 / fHypot2, 0.5f);
                                float f9 = pointF11.x;
                                float fA = y02.a(pointF14.x, f9, fMin, f9);
                                float f10 = pointF11.y;
                                float fA2 = y02.a(pointF14.y, f10, fMin, f10);
                                float fA3 = y02.a(pointF15.x, f9, fMin2, f9);
                                float fA4 = y02.a(pointF15.y, f10, fMin2, f10);
                                float f11 = fA - ((fA - f9) * 0.5519f);
                                float f12 = fA2 - ((fA2 - f10) * 0.5519f);
                                float f13 = fA3 - ((fA3 - f9) * 0.5519f);
                                float f14 = fA4 - ((fA4 - f10) * 0.5519f);
                                xw1 xw1Var8 = (xw1) arrayList7.get(a19.a(i8 - 1, arrayList7.size()));
                                xw1 xw1Var9 = (xw1) arrayList7.get(i8);
                                eh9Var3 = eh9Var11;
                                xw1Var8.b.set(fA, fA2);
                                xw1Var8.c.set(fA, fA2);
                                if (i7 == 0) {
                                    eh9Var10.a(fA, fA2);
                                }
                                xw1Var9.a.set(f11, f12);
                                xw1 xw1Var10 = (xw1) arrayList7.get(i8 + 1);
                                xw1Var9.b.set(f13, f14);
                                xw1Var9.c.set(fA3, fA4);
                                xw1Var10.a.set(fA3, fA4);
                                i8 += 2;
                            } else {
                                eh9Var3 = eh9Var;
                                xw1 xw1Var11 = (xw1) arrayList7.get(a19.a(i8 - 1, arrayList7.size()));
                                xw1 xw1Var12 = (xw1) arrayList7.get(i8);
                                PointF pointF16 = xw1Var6.b;
                                xw1Var11.b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = xw1Var6.c;
                                xw1Var11.c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = xw1Var5.a;
                                xw1Var12.a.set(pointF18.x, pointF18.y);
                                i8++;
                            }
                            i7++;
                            arrayList5 = arrayList5;
                            fFloatValue = f2;
                            z6 = z7;
                            eh9Var4 = eh9Var4;
                            eh9Var5 = eh9Var5;
                            eh9Var = eh9Var3;
                        }
                        eh9Var = eh9Var10;
                    }
                }
                size5 = i2 - 1;
                eh9Var4 = eh9Var4;
                eh9Var5 = eh9Var5;
            }
        } else {
            eh9Var = eh9Var8;
        }
        eh9 eh9Var12 = eh9Var4;
        eh9 eh9Var13 = eh9Var5;
        Path path = this.j;
        fl6.e(eh9Var, path);
        if (this.e == null) {
            return path;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        fl6.e(eh9Var12, this.k);
        if (eh9Var13 != null) {
            eh9Var2 = eh9Var13;
            fl6.e(eh9Var2, this.l);
        } else {
            eh9Var2 = eh9Var13;
        }
        j72 j72Var = this.e;
        float f15 = hm5Var.g;
        float fFloatValue2 = hm5Var.f2942h.floatValue();
        eh9 eh9Var14 = eh9Var2;
        Path path2 = this.k;
        return (Path) j72Var.t(f15, fFloatValue2, path2, eh9Var14 == null ? path2 : this.l, f, e(), this.d);
    }

    @Override // defpackage.re0
    public final boolean l() {
        ArrayList arrayList = this.m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
