package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cla implements ci3 {
    public final int a;
    public final int b;
    public final List c;
    public final hl7 d;
    public final SparseIntArray e;
    public final gz6 f;
    public final SparseArray g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f457i;
    public final xb8 j;
    public pp3 k;
    public gi3 l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public hla q;
    public int r;
    public int s;

    public cla() {
        tda tdaVar = new tda(0L);
        this.f = new gz6(17);
        this.b = 112800;
        this.a = 1;
        this.c = Collections.singletonList(tdaVar);
        this.d = new hl7(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f456h = sparseBooleanArray;
        this.f457i = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.g = sparseArray;
        this.e = new SparseIntArray();
        this.j = new xb8(1);
        this.l = gi3.c9;
        this.s = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.put(sparseArray2.keyAt(i2), (hla) sparseArray2.valueAt(i2));
        }
        sparseArray.put(0, new b99(new ee6(this)));
        this.q = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [hla] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        ei3 ei3Var2;
        int i2;
        int i3;
        ?? r3;
        int i4;
        hla hlaVar;
        long j;
        long j2;
        long jY;
        long j3 = ((z72) ei3Var).c;
        boolean z = this.n;
        int i5 = this.a;
        if (z) {
            xb8 xb8Var = this.j;
            if (j3 != -1 && i5 != 2 && !xb8Var.d) {
                int i6 = this.s;
                tda tdaVar = xb8Var.b;
                hl7 hl7Var = xb8Var.c;
                if (i6 <= 0) {
                    xb8Var.a(ei3Var);
                    return 0;
                }
                if (!xb8Var.f) {
                    z72 z72Var = (z72) ei3Var;
                    long j4 = z72Var.c;
                    int iMin = (int) Math.min(112800L, j4);
                    long j5 = j4 - ((long) iMin);
                    if (z72Var.d != j5) {
                        sp3Var.b = j5;
                        return 1;
                    }
                    hl7Var.x(iMin);
                    z72Var.f = 0;
                    z72Var.peekFully(hl7Var.a, 0, iMin, false);
                    int i7 = hl7Var.b;
                    int i8 = hl7Var.c;
                    for (int i9 = i8 - 188; i9 >= i7; i9--) {
                        byte[] bArr = hl7Var.a;
                        int i10 = 0;
                        for (int i11 = -4; i11 <= 4; i11++) {
                            int i12 = (i11 * 188) + i9;
                            if (i12 < i7 || i12 >= i8 || bArr[i12] != 71) {
                                i10 = 0;
                            } else {
                                i10++;
                                if (i10 == 5) {
                                    jY = jna.Y(hl7Var, i9, i6);
                                    if (jY == C.TIME_UNSET) {
                                        break;
                                    }
                                    xb8Var.f4555h = jY;
                                    xb8Var.f = true;
                                    return 0;
                                }
                            }
                        }
                    }
                    jY = -9223372036854775807L;
                    xb8Var.f4555h = jY;
                    xb8Var.f = true;
                    return 0;
                }
                if (xb8Var.f4555h == C.TIME_UNSET) {
                    xb8Var.a(ei3Var);
                    return 0;
                }
                if (xb8Var.e) {
                    long j6 = xb8Var.g;
                    if (j6 == C.TIME_UNSET) {
                        xb8Var.a(ei3Var);
                        return 0;
                    }
                    long jB = tdaVar.b(xb8Var.f4555h) - tdaVar.b(j6);
                    xb8Var.f4556i = jB;
                    if (jB < 0) {
                        hw6.u0();
                        xb8Var.f4556i = C.TIME_UNSET;
                    }
                    xb8Var.a(ei3Var);
                    return 0;
                }
                z72 z72Var2 = (z72) ei3Var;
                int iMin2 = (int) Math.min(112800L, z72Var2.c);
                if (z72Var2.d != 0) {
                    sp3Var.b = 0L;
                    return 1;
                }
                hl7Var.x(iMin2);
                z72Var2.f = 0;
                z72Var2.peekFully(hl7Var.a, 0, iMin2, false);
                int i13 = hl7Var.c;
                for (int i14 = hl7Var.b; i14 < i13; i14++) {
                    if (hl7Var.a[i14] == 71) {
                        long jY2 = jna.Y(hl7Var, i14, i6);
                        if (jY2 != C.TIME_UNSET) {
                            j2 = jY2;
                            xb8Var.g = j2;
                            xb8Var.e = true;
                            return 0;
                        }
                    }
                }
                j2 = -9223372036854775807L;
                xb8Var.g = j2;
                xb8Var.e = true;
                return 0;
            }
            r3 = 0;
            if (this.o) {
                i2 = i5;
                j = 0;
                i3 = 1;
            } else {
                this.o = true;
                long j7 = xb8Var.f4556i;
                if (j7 != C.TIME_UNSET) {
                    tda tdaVar2 = xb8Var.b;
                    int i15 = this.s;
                    ck6 ck6Var = new ck6(5);
                    yu0 yu0Var = new yu0();
                    yu0Var.a = i15;
                    yu0Var.c = tdaVar2;
                    yu0Var.b = this.b;
                    yu0Var.d = new hl7();
                    i3 = 1;
                    i2 = i5;
                    j = 0;
                    pp3 pp3Var = new pp3(ck6Var, yu0Var, j7, j7 + 1, 0L, j3, 188L, 940);
                    this.k = pp3Var;
                    this.l.h((il0) pp3Var.c);
                } else {
                    i3 = 1;
                    i2 = i5;
                    j = 0;
                    this.l.h(new oa0(j7));
                }
            }
            if (this.p) {
                this.p = 0;
                seek(j, j);
                if (((z72) ei3Var).d != j) {
                    sp3Var.b = j;
                    return i3;
                }
            }
            pp3 pp3Var2 = this.k;
            if (pp3Var2 != null && ((jl0) pp3Var2.e) != null) {
                return pp3Var2.u(ei3Var, sp3Var);
            }
            ei3Var2 = ei3Var;
        } else {
            ei3Var2 = ei3Var;
            i2 = i5;
            i3 = 1;
            r3 = 0;
        }
        hl7 hl7Var2 = this.d;
        byte[] bArr2 = hl7Var2.a;
        if (9400 - hl7Var2.b < 188) {
            int iA = hl7Var2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, hl7Var2.b, bArr2, r3, iA);
            }
            hl7Var2.y(bArr2, iA);
        }
        while (hl7Var2.a() < 188) {
            int i16 = hl7Var2.c;
            int i17 = ((z72) ei3Var2).read(bArr2, i16, 9400 - i16);
            if (i17 == -1) {
                return -1;
            }
            hl7Var2.z(i16 + i17);
        }
        int i18 = hl7Var2.b;
        int i19 = hl7Var2.c;
        byte[] bArr3 = hl7Var2.a;
        int i20 = i18;
        while (i20 < i19 && bArr3[i20] != 71) {
            i20++;
        }
        hl7Var2.A(i20);
        int i21 = i20 + 188;
        ?? r7 = 0;
        if (i21 > i19) {
            int i22 = (i20 - i18) + this.r;
            this.r = i22;
            i4 = i2;
            if (i4 == 2 && i22 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            i4 = i2;
            this.r = r3;
        }
        int i23 = hl7Var2.c;
        if (i21 > i23) {
            return r3;
        }
        int iD = hl7Var2.d();
        if ((8388608 & iD) != 0) {
            hl7Var2.A(i21);
            return r3;
        }
        ?? r6 = (4194304 & iD) != 0 ? i3 : r3;
        int i24 = (2096896 & iD) >> 8;
        ?? r9 = (iD & 32) != 0 ? i3 : r3;
        if ((iD & 16) != 0) {
            hlaVar = (hla) this.g.get(i24);
        }
        if (r7 == 0) {
            r7 = hlaVar;
            hl7Var2.A(i21);
            return r3;
        }
        if (i4 != 2) {
            int i25 = iD & 15;
            SparseIntArray sparseIntArray = this.e;
            int i26 = sparseIntArray.get(i24, i25 - 1);
            sparseIntArray.put(i24, i25);
            if (i26 == i25) {
                r7 = hlaVar;
                hl7Var2.A(i21);
                return r3;
            }
            if (i25 != ((i26 + 1) & 15)) {
                r7 = hlaVar;
                r7.seek();
            }
        }
        if (r9 != 0) {
            int iQ = hl7Var2.q();
            r6 = (r6 == true ? 1 : 0) | ((hl7Var2.q() & 64) != 0 ? 2 : r3);
            hl7Var2.B(iQ - 1);
        }
        boolean z2 = this.n;
        if (i4 == 2 || z2 || !this.f457i.get(i24, r3)) {
            hl7Var2.z(i21);
            r7.a(r6, hl7Var2);
            hl7Var2.z(i23);
        }
        if (i4 != 2 && !z2 && this.n && j3 != -1) {
            this.p = i3;
        }
        hl7Var2.A(i21);
        return r3;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.l = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        byte[] bArr = this.d.a;
        z72 z72Var = (z72) ei3Var;
        z72Var.peekFully(bArr, 0, 940, false);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    z72Var.skipFully(i2);
                    return true;
                }
                if (bArr[(i3 * 188) + i2] != 71) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        pp3 pp3Var;
        long j3;
        SparseArray sparseArray = this.g;
        List list = this.c;
        jna.h(this.a != 2);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            tda tdaVar = (tda) list.get(i2);
            synchronized (tdaVar) {
                j3 = tdaVar.b;
            }
            boolean z = j3 == C.TIME_UNSET;
            if (!z) {
                long jC = tdaVar.c();
                z = (jC == C.TIME_UNSET || jC == 0 || jC == j2) ? false : true;
            }
            if (z) {
                tdaVar.d(j2);
            }
        }
        if (j2 != 0 && (pp3Var = this.k) != null) {
            pp3Var.C(j2);
        }
        this.d.x(0);
        this.e.clear();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((hla) sparseArray.valueAt(i3)).seek();
        }
        this.r = 0;
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
