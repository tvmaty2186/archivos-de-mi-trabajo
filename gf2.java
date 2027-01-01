package defpackage;

import androidx.compose.runtime.e;
import androidx.compose.runtime.h;
import androidx.compose.runtime.snapshots.c;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gf2 extends lv9 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f2858h = new Object();
    public int c;
    public int d;
    public qr6 e;
    public Object f;
    public int g;

    public gf2() {
        qr6 qr6Var = sb7.a;
        qr6Var.getClass();
        this.e = qr6Var;
        this.f = f2858h;
    }

    @Override // defpackage.lv9
    public final void a(lv9 lv9Var) {
        lv9Var.getClass();
        gf2 gf2Var = (gf2) lv9Var;
        this.e = gf2Var.e;
        this.f = gf2Var.f;
        this.g = gf2Var.g;
    }

    @Override // defpackage.lv9
    public final lv9 b() {
        return new gf2();
    }

    public final boolean c(h hVar, wo9 wo9Var) {
        boolean z;
        boolean z2;
        Object obj = c.c;
        synchronized (obj) {
            z = true;
            z2 = (this.c == wo9Var.d() && this.d == wo9Var.h()) ? false : true;
        }
        if (this.f == f2858h || (z2 && this.g != d(hVar, wo9Var))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.c = wo9Var.d();
            this.d = wo9Var.h();
            Unit unit = Unit.a;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    public final int d(h hVar, wo9 wo9Var) throws Throwable {
        qr6 qr6Var;
        int iIdentityHashCode;
        int i2;
        Object[] objArr;
        int i3;
        int i4;
        int i5;
        int i6;
        lv9 lv9VarJ;
        synchronized (c.c) {
            qr6Var = this.e;
        }
        int i7 = 7;
        if (qr6Var.e == 0) {
            return 7;
        }
        es6 es6VarD = e.d();
        int i8 = es6VarD.c;
        int i9 = 1;
        int i10 = 0;
        if (i8 > 0) {
            Object[] objArr2 = es6VarD.a;
            int i11 = 0;
            do {
                ((gl1) objArr2[i11]).b();
                i11++;
            } while (i11 < i8);
        }
        try {
            Object[] objArr3 = qr6Var.b;
            int[] iArr = qr6Var.c;
            long[] jArr = qr6Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i12 = 0;
                while (true) {
                    long j = jArr[i12];
                    if ((((~j) << i7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j & 255) < 128) {
                                int i16 = (i12 << 3) + i15;
                                i5 = i7;
                                i6 = i13;
                                jv9 jv9Var = (jv9) objArr3[i16];
                                if (iArr[i16] != i9) {
                                    i9 = i9;
                                } else {
                                    if (jv9Var instanceof h) {
                                        h hVar2 = (h) jv9Var;
                                        lv9VarJ = hVar2.a((gf2) c.j(hVar2.b, wo9Var), wo9Var, false, hVar2.a);
                                    } else {
                                        lv9VarJ = c.j(jv9Var.getFirstStateRecord(), wo9Var);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(lv9VarJ)) * 31) + lv9VarJ.a;
                                }
                            } else {
                                i5 = i7;
                                i9 = i9;
                                i6 = i13;
                            }
                            try {
                                j >>= i6;
                                i15++;
                                i7 = i5;
                                i13 = i6;
                                i9 = i9;
                            } catch (Throwable th) {
                                th = th;
                                int i17 = es6VarD.c;
                                if (i17 > 0) {
                                    Object[] objArr4 = es6VarD.a;
                                    do {
                                        ((gl1) objArr4[i10]).a();
                                        i10++;
                                    } while (i10 < i17);
                                }
                                throw th;
                            }
                        }
                        i3 = i7;
                        i4 = i9;
                        if (i14 != i13) {
                            break;
                        }
                    } else {
                        i3 = i7;
                        i4 = i9;
                    }
                    if (i12 != length) {
                        i12++;
                        i7 = i3;
                        i9 = i4;
                    } else {
                        i7 = iIdentityHashCode;
                    }
                }
                Unit unit = Unit.a;
                i2 = es6VarD.c;
                if (i2 > 0) {
                    objArr = es6VarD.a;
                    do {
                        ((gl1) objArr[i10]).a();
                        i10++;
                    } while (i10 < i2);
                }
                return iIdentityHashCode;
            }
            iIdentityHashCode = i7;
            Unit unit2 = Unit.a;
            i2 = es6VarD.c;
            if (i2 > 0) {
                objArr = es6VarD.a;
                do {
                    ((gl1) objArr[i10]).a();
                    i10++;
                } while (i10 < i2);
            }
            return iIdentityHashCode;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
