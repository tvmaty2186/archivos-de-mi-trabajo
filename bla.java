package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bla implements bi3 {
    public final int a;
    public final int b;
    public final List c;
    public final gl7 d;
    public final SparseIntArray e;
    public final ec2 f;
    public final x1a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray f364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f365i;
    public final SparseBooleanArray j;
    public final wb8 k;
    public op3 l;
    public fi3 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public gla r;
    public int s;
    public int t;

    public bla(int i2, int i3, x1a x1aVar, sda sdaVar, ec2 ec2Var) {
        this.f = ec2Var;
        this.a = i2;
        this.b = i3;
        this.g = x1aVar;
        if (i2 == 1 || i2 == 2) {
            this.c = Collections.singletonList(sdaVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(sdaVar);
        }
        this.d = new gl7(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f365i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f364h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new wb8(1);
        this.m = fi3.b9;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i4 = 0; i4 < size; i4++) {
            sparseArray.put(sparseArray2.keyAt(i4), (gla) sparseArray2.valueAt(i4));
        }
        sparseArray.put(0, new a99(new ah6(this)));
        this.r = null;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        if ((this.b & 1) == 0) {
            fi3Var = new h20(fi3Var, this.g);
        }
        this.m = fi3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [gla] */
    /* JADX WARN: Type inference failed for: r8v20 */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        di3 di3Var2;
        ?? r1;
        int i2;
        int i3;
        int i4;
        int i5;
        gla glaVar;
        boolean z;
        long j;
        long jP;
        long length = di3Var.getLength();
        int i6 = this.a;
        boolean z2 = i6 == 2;
        if (this.o) {
            int i7 = 5;
            wb8 wb8Var = this.k;
            if (length != -1 && !z2 && !wb8Var.d) {
                int i8 = this.t;
                sda sdaVar = wb8Var.b;
                gl7 gl7Var = wb8Var.c;
                if (i8 <= 0) {
                    wb8Var.a(di3Var);
                    return 0;
                }
                if (wb8Var.f) {
                    if (wb8Var.f4478h == C.TIME_UNSET) {
                        wb8Var.a(di3Var);
                        return 0;
                    }
                    if (wb8Var.e) {
                        long j2 = wb8Var.g;
                        if (j2 == C.TIME_UNSET) {
                            wb8Var.a(di3Var);
                            return 0;
                        }
                        wb8Var.f4479i = sdaVar.c(wb8Var.f4478h) - sdaVar.b(j2);
                        wb8Var.a(di3Var);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800L, di3Var.getLength());
                    if (di3Var.getPosition() != 0) {
                        sp3Var.b = 0L;
                        return 1;
                    }
                    gl7Var.C(iMin);
                    di3Var.resetPeekPosition();
                    di3Var.peekFully(gl7Var.a, 0, iMin);
                    int i9 = gl7Var.c;
                    for (int i10 = gl7Var.b; i10 < i9; i10++) {
                        if (gl7Var.a[i10] == 71) {
                            long jP2 = ofa.P(gl7Var, i10, i8);
                            if (jP2 != C.TIME_UNSET) {
                                j = jP2;
                                wb8Var.g = j;
                                wb8Var.e = true;
                                return 0;
                            }
                        }
                    }
                    j = -9223372036854775807L;
                    wb8Var.g = j;
                    wb8Var.e = true;
                    return 0;
                }
                long length2 = di3Var.getLength();
                int iMin2 = (int) Math.min(112800L, length2);
                long j3 = length2 - ((long) iMin2);
                if (di3Var.getPosition() != j3) {
                    sp3Var.b = j3;
                    return 1;
                }
                gl7Var.C(iMin2);
                di3Var.resetPeekPosition();
                di3Var.peekFully(gl7Var.a, 0, iMin2);
                int i11 = gl7Var.b;
                int i12 = gl7Var.c;
                for (int i13 = i12 - 188; i13 >= i11; i13--) {
                    byte[] bArr = gl7Var.a;
                    int i14 = 0;
                    for (int i15 = -4; i15 <= 4; i15++) {
                        int i16 = (i15 * 188) + i13;
                        if (i16 < i11 || i16 >= i12 || bArr[i16] != 71) {
                            i14 = 0;
                        } else {
                            i14++;
                            if (i14 == 5) {
                                jP = ofa.P(gl7Var, i13, i8);
                                if (jP == C.TIME_UNSET) {
                                    break;
                                }
                                wb8Var.f4478h = jP;
                                wb8Var.f = true;
                                return 0;
                            }
                        }
                    }
                }
                jP = -9223372036854775807L;
                wb8Var.f4478h = jP;
                wb8Var.f = true;
                return 0;
            }
            if (this.p) {
                i2 = 1;
                z = false;
                i3 = i6;
            } else {
                this.p = true;
                long j4 = wb8Var.f4479i;
                if (j4 != C.TIME_UNSET) {
                    i2 = 1;
                    i3 = i6;
                    z = false;
                    op3 op3Var = new op3(new h36(i7), new wj1(this.t, wb8Var.b), j4, j4 + 1, 0L, length, 188L, 940);
                    this.l = op3Var;
                    this.m.f((hl0) op3Var.c);
                } else {
                    i2 = 1;
                    z = false;
                    i3 = i6;
                    this.m.f(new na0(j4));
                }
            }
            if (this.q) {
                this.q = z;
                seek(0L, 0L);
                if (di3Var.getPosition() != 0) {
                    sp3Var.b = 0L;
                    return i2;
                }
            }
            op3 op3Var2 = this.l;
            if (op3Var2 != null && ((jl0) op3Var2.e) != null) {
                return op3Var2.t(di3Var, sp3Var);
            }
            di3Var2 = di3Var;
            r1 = z;
        } else {
            di3Var2 = di3Var;
            r1 = 0;
            i2 = 1;
            i3 = i6;
        }
        gl7 gl7Var2 = this.d;
        byte[] bArr2 = gl7Var2.a;
        if (9400 - gl7Var2.b < 188) {
            int iA = gl7Var2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, gl7Var2.b, bArr2, r1, iA);
            }
            gl7Var2.D(bArr2, iA);
        }
        while (true) {
            int iA2 = gl7Var2.a();
            ?? r7 = this.f364h;
            if (iA2 >= 188) {
                int i17 = gl7Var2.b;
                int i18 = gl7Var2.c;
                byte[] bArr3 = gl7Var2.a;
                int i19 = i17;
                while (i19 < i18 && bArr3[i19] != 71) {
                    i19++;
                }
                gl7Var2.F(i19);
                int i20 = i19 + 188;
                ?? r8 = 0;
                if (i20 > i18) {
                    int i21 = (i19 - i17) + this.s;
                    this.s = i21;
                    i4 = i3;
                    i5 = 2;
                    if (i4 == 2 && i21 > 376) {
                        throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    i4 = i3;
                    i5 = 2;
                    this.s = r1;
                }
                int i22 = gl7Var2.c;
                if (i20 > i22) {
                    return r1;
                }
                int iG = gl7Var2.g();
                if ((8388608 & iG) != 0) {
                    gl7Var2.F(i20);
                    return r1;
                }
                ?? r10 = (4194304 & iG) != 0 ? 1 : r1;
                int i23 = (2096896 & iG) >> 8;
                ?? r14 = (iG & 32) != 0 ? 1 : r1;
                if ((iG & 16) != 0) {
                    glaVar = (gla) r7.get(i23);
                }
                if (r8 == 0) {
                    r8 = glaVar;
                    gl7Var2.F(i20);
                    return r1;
                }
                if (i4 != i5) {
                    int i24 = iG & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i25 = sparseIntArray.get(i23, i24 - 1);
                    sparseIntArray.put(i23, i24);
                    if (i25 == i24) {
                        gl7Var2.F(i20);
                        return r1;
                    }
                    if (i24 != ((i25 + 1) & 15)) {
                        r8.seek();
                    }
                }
                if (r14 != 0) {
                    int iT = gl7Var2.t();
                    r10 = (r10 == true ? 1 : 0) | ((gl7Var2.t() & 64) != 0 ? i5 : r1);
                    gl7Var2.G(iT - 1);
                }
                boolean z3 = this.o;
                if (i4 == i5 || z3 || !this.j.get(i23, r1)) {
                    gl7Var2.E(i20);
                    r8.a(r10, gl7Var2);
                    gl7Var2.E(i22);
                }
                if (i4 != i5 && !z3 && this.o && length != -1) {
                    this.q = true;
                }
                gl7Var2.F(i20);
                return r1;
            }
            int i26 = gl7Var2.c;
            int i27 = di3Var2.read(bArr2, i26, 9400 - i26);
            if (i27 == -1) {
                for (?? r4 = r1; r4 < r7.size(); r4++) {
                    gla glaVar2 = (gla) r7.valueAt(r4);
                    if (glaVar2 instanceof tp7) {
                        tp7 tp7Var = (tp7) glaVar2;
                        ?? r3 = (!z2 || tp7Var.c()) ? i2 : r1;
                        if (tp7Var.c == 3 && tp7Var.j == -1 && ((!z2 || !(tp7Var.a instanceof zc4)) && r3 != 0)) {
                            tp7Var.a(i2, new gl7());
                        }
                    }
                    i2 = 1;
                }
                return -1;
            }
            gl7Var2.E(i26 + i27);
            i2 = 1;
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        byte[] bArr = this.d.a;
        y72 y72Var = (y72) di3Var;
        y72Var.peekFully(bArr, 0, 940, false);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    y72Var.skipFully(i2);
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

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        op3 op3Var;
        long j3;
        SparseArray sparseArray = this.f364h;
        List list = this.c;
        bxb.m(this.a != 2);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sda sdaVar = (sda) list.get(i2);
            synchronized (sdaVar) {
                j3 = sdaVar.b;
            }
            boolean z = j3 == C.TIME_UNSET;
            if (!z) {
                long jD = sdaVar.d();
                z = (jD == C.TIME_UNSET || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                sdaVar.f(j2);
            }
        }
        if (j2 != 0 && (op3Var = this.l) != null) {
            op3Var.C(j2);
        }
        this.d.C(0);
        this.e.clear();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((gla) sparseArray.valueAt(i3)).seek();
        }
        this.s = 0;
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
