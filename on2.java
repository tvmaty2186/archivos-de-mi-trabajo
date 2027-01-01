package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class on2 {
    public final ArrayList a;
    public final int[] b;
    public final int[] c;
    public final lu0 d;
    public final int e;
    public final int f;
    public final boolean g;

    public on2(lu0 lu0Var, ArrayList arrayList, int[] iArr, int[] iArr2, boolean z) {
        int i2;
        int i3;
        this.a = arrayList;
        this.b = iArr;
        this.c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.d = lu0Var;
        int iH = lu0Var.H();
        this.e = iH;
        int iG = lu0Var.G();
        this.f = iG;
        this.g = z;
        nn2 nn2Var = arrayList.isEmpty() ? null : (nn2) arrayList.get(0);
        if (nn2Var == null || nn2Var.a != 0 || nn2Var.b != 0) {
            arrayList.add(0, new nn2(0, 0, 0));
        }
        arrayList.add(new nn2(iH, iG, 0));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            nn2 nn2Var2 = (nn2) obj;
            for (int i5 = 0; i5 < nn2Var2.c; i5++) {
                int i6 = nn2Var2.a + i5;
                int i7 = nn2Var2.b + i5;
                int i8 = lu0Var.f(i6, i7) ? 1 : 2;
                iArr[i6] = (i7 << 4) | i8;
                iArr2[i7] = (i6 << 4) | i8;
            }
        }
        if (this.g) {
            int size2 = arrayList.size();
            int i9 = 0;
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList.get(i10);
                i10++;
                nn2 nn2Var3 = (nn2) obj2;
                while (true) {
                    i2 = nn2Var3.a;
                    if (i9 < i2) {
                        if (iArr[i9] == 0) {
                            int size3 = arrayList.size();
                            int i11 = 0;
                            for (int i12 = 0; i12 < size3; i12++) {
                                nn2 nn2Var4 = (nn2) arrayList.get(i12);
                                while (true) {
                                    i3 = nn2Var4.b;
                                    if (i11 < i3) {
                                        if (iArr2[i11] == 0 && lu0Var.g(i9, i11)) {
                                            int i13 = lu0Var.f(i9, i11) ? 8 : 4;
                                            iArr[i9] = (i11 << 4) | i13;
                                            iArr2[i11] = i13 | (i9 << 4);
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                                i11 = nn2Var4.c + i3;
                            }
                        }
                        i9++;
                    }
                }
                i9 = nn2Var3.c + i2;
            }
        }
    }

    public static pn2 b(ArrayDeque arrayDeque, int i2, boolean z) {
        pn2 pn2Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                pn2Var = null;
                break;
            }
            pn2Var = (pn2) it.next();
            if (pn2Var.a == i2 && pn2Var.c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            pn2 pn2Var2 = (pn2) it.next();
            if (z) {
                pn2Var2.b--;
            } else {
                pn2Var2.b++;
            }
        }
        return pn2Var;
    }

    public final void a(oz6 oz6Var) {
        int[] iArr;
        lu0 lu0Var;
        int i2;
        int i3;
        ArrayList arrayList;
        on2 on2Var = this;
        ni0 ni0Var = new ni0(oz6Var);
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList2 = on2Var.a;
        boolean z = true;
        int size = arrayList2.size() - 1;
        int i4 = on2Var.e;
        int i5 = on2Var.f;
        int i6 = i4;
        while (size >= 0) {
            nn2 nn2Var = (nn2) arrayList2.get(size);
            int i7 = nn2Var.a;
            int i8 = nn2Var.c;
            int i9 = i7 + i8;
            int i10 = nn2Var.b;
            int i11 = i10 + i8;
            while (true) {
                iArr = on2Var.b;
                lu0Var = on2Var.d;
                boolean z2 = z;
                i2 = 0;
                if (i6 <= i9) {
                    break;
                }
                i6--;
                int i12 = iArr[i6];
                if ((i12 & 12) != 0) {
                    arrayList = arrayList2;
                    int i13 = i12 >> 4;
                    pn2 pn2VarB = b(arrayDeque, i13, false);
                    if (pn2VarB != null) {
                        int i14 = (i4 - pn2VarB.b) - 1;
                        ni0Var.t(i6, i14);
                        if ((i12 & 4) != 0) {
                            ni0Var.k(i14, z2 ? 1 : 0, lu0Var.E(i6, i13));
                        }
                    } else {
                        arrayDeque.add(new pn2(i6, (i4 - i6) - (z2 ? 1 : 0), z2));
                    }
                } else {
                    arrayList = arrayList2;
                    ni0Var.r(i6, z2 ? 1 : 0);
                    i4--;
                }
                arrayList2 = arrayList;
                z = true;
            }
            ArrayList arrayList3 = arrayList2;
            while (i5 > i11) {
                i5--;
                int i15 = on2Var.c[i5];
                if ((i15 & 12) != 0) {
                    int i16 = i15 >> 4;
                    pn2 pn2VarB2 = b(arrayDeque, i16, true);
                    if (pn2VarB2 == null) {
                        arrayDeque.add(new pn2(i5, i4 - i6, false));
                        i3 = 0;
                    } else {
                        i3 = 0;
                        ni0Var.t((i4 - pn2VarB2.b) - 1, i6);
                        if ((i15 & 4) != 0) {
                            ni0Var.k(i6, 1, lu0Var.E(i16, i5));
                        }
                    }
                } else {
                    i3 = i2;
                    ni0Var.p(i6, 1);
                    i4++;
                }
                on2Var = this;
                i2 = i3;
            }
            int i17 = i10;
            int i18 = i7;
            while (i2 < i8) {
                if ((iArr[i18] & 15) == 2) {
                    ni0Var.k(i18, 1, lu0Var.E(i18, i17));
                }
                i18++;
                i17++;
                i2++;
            }
            size--;
            on2Var = this;
            z = true;
            i5 = i10;
            i6 = i7;
            arrayList2 = arrayList3;
        }
        ni0Var.a();
    }
}
