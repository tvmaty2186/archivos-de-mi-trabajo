package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kg7 extends yg7 {
    public static final kg7 c = new kg7(1, 0, 2);

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) throws Throwable {
        ek ekVar;
        int iC;
        int iD = pc0Var.d(0);
        Throwable th = null;
        if (on9Var.n != 0) {
            iw6.o("Cannot move a group while inserting");
            throw null;
        }
        if (iD < 0) {
            iw6.o("Parameter offset is out of bounds");
            throw null;
        }
        if (iD == 0) {
            return;
        }
        int i2 = on9Var.s;
        int i3 = on9Var.u;
        int i4 = on9Var.t;
        int i5 = i2;
        while (true) {
            int[] iArr = on9Var.b;
            if (iD <= 0) {
                int i6 = iArr[(on9Var.p(i5) * 5) + 3];
                int iF = on9Var.f(on9Var.p(on9Var.s), on9Var.b);
                int iF2 = on9Var.f(on9Var.p(i5), on9Var.b);
                int i7 = i5 + i6;
                int iF3 = on9Var.f(on9Var.p(i7), on9Var.b);
                int i8 = iF3 - iF2;
                on9Var.s(i8, Math.max(on9Var.s - 1, 0));
                on9Var.r(i6);
                int[] iArr2 = on9Var.b;
                int iP = on9Var.p(i7) * 5;
                lz.f(on9Var.p(i2) * 5, iP, (i6 * 5) + iP, iArr2, iArr2);
                if (i8 > 0) {
                    Object[] objArr = on9Var.c;
                    lz.g(objArr, iF, objArr, on9Var.g(iF2 + i8), on9Var.g(iF3 + i8));
                }
                int i9 = iF2 + i8;
                int i10 = i9 - iF;
                int i11 = on9Var.k;
                int i12 = on9Var.l;
                int length = on9Var.c.length;
                int i13 = on9Var.m;
                int i14 = i2 + i6;
                int i15 = i2;
                while (i15 < i14) {
                    Throwable th2 = th;
                    int iP2 = on9Var.p(i15);
                    int i16 = i15;
                    int i17 = i10;
                    iArr2[(iP2 * 5) + 4] = on9.h(on9.h(on9Var.f(iP2, iArr2) - i10, i13 < iP2 ? 0 : i11, i12, length), on9Var.k, on9Var.l, on9Var.c.length);
                    i15 = i16 + 1;
                    th = th2;
                    i10 = i17;
                    i11 = i11;
                }
                Throwable th3 = th;
                int i18 = i7 + i6;
                int iN = on9Var.n();
                int iG = qhc.g(on9Var.d, i7, iN);
                ArrayList arrayList = new ArrayList();
                if (iG >= 0) {
                    while (iG < on9Var.d.size() && (iC = on9Var.c((ekVar = (ek) on9Var.d.get(iG)))) >= i7 && iC < i18) {
                        arrayList.add(ekVar);
                        on9Var.d.remove(iG);
                    }
                }
                int i19 = i2 - i7;
                int size = arrayList.size();
                for (int i20 = 0; i20 < size; i20++) {
                    ek ekVar2 = (ek) arrayList.get(i20);
                    int iC2 = on9Var.c(ekVar2) + i19;
                    if (iC2 >= on9Var.g) {
                        ekVar2.a = -(iN - iC2);
                    } else {
                        ekVar2.a = iC2;
                    }
                    on9Var.d.add(qhc.g(on9Var.d, iC2, iN), ekVar2);
                }
                if (on9Var.z(i7, i6)) {
                    iw6.o("Unexpectedly removed anchors");
                    throw th3;
                }
                on9Var.l(i3, on9Var.t, i2);
                if (i8 > 0) {
                    on9Var.A(i9, i8, i7 - 1);
                    return;
                }
                return;
            }
            i5 += iArr[(on9Var.p(i5) * 5) + 3];
            if (i5 > i4) {
                iw6.o("Parameter offset is out of bounds");
                throw null;
            }
            iD--;
        }
    }

    @Override // defpackage.yg7
    public final String b(int i2) {
        return i2 == 0 ? "offset" : super.b(i2);
    }
}
