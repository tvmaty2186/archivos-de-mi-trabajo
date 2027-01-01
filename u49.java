package defpackage;

import android.util.SparseArray;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.io.EOFException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class u49 implements cha {
    public b A;
    public b B;
    public long C;
    public boolean E;
    public long F;
    public boolean G;
    public final q49 a;
    public final b23 d;
    public final u13 e;
    public t49 f;
    public b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ab6 f4260h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public boolean z;
    public final n21 b = new n21();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4261i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public aha[] o = new aha[1000];
    public final wj1 c = new wj1(new gx8(11));
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;
    public boolean D = true;

    public u49(e52 e52Var, b23 b23Var, u13 u13Var) {
        this.d = b23Var;
        this.e = u13Var;
        this.a = new q49(e52Var);
    }

    public final synchronized boolean A(int i2) {
        synchronized (this) {
            this.s = 0;
            q49 q49Var = this.a;
            q49Var.g = (tp3) q49Var.f;
        }
        int i3 = this.q;
        if (i2 >= i3 && i2 <= this.p + i3) {
            this.t = Long.MIN_VALUE;
            this.s = i2 - i3;
            return true;
        }
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0085 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean B(long r12, boolean r14) throws java.lang.Throwable {
        /*
            r11 = this;
            monitor-enter(r11)
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L76
            r0 = 0
            r11.s = r0     // Catch: java.lang.Throwable -> L7e
            q49 r1 = r11.a     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r2 = r1.f     // Catch: java.lang.Throwable -> L7e
            tp3 r2 = (defpackage.tp3) r2     // Catch: java.lang.Throwable -> L7e
            r1.g = r2     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L7b
            int r4 = r11.q(r0)     // Catch: java.lang.Throwable -> L71
            int r1 = r11.s     // Catch: java.lang.Throwable -> L76
            int r2 = r11.p     // Catch: java.lang.Throwable -> L76
            r9 = 1
            if (r1 == r2) goto L1b
            r3 = r9
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r3 == 0) goto L2e
            long[] r3 = r11.n     // Catch: java.lang.Throwable -> L71
            r5 = r3[r4]     // Catch: java.lang.Throwable -> L71
            int r3 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r3 < 0) goto L2e
            long r5 = r11.v     // Catch: java.lang.Throwable -> L71
            int r3 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r3 <= 0) goto L30
            if (r14 != 0) goto L30
        L2e:
            r3 = r11
            goto L74
        L30:
            boolean r3 = r11.D     // Catch: java.lang.Throwable -> L71
            r10 = -1
            if (r3 == 0) goto L58
            int r2 = r2 - r1
            r1 = r0
        L37:
            if (r1 >= r2) goto L51
            long[] r3 = r11.n     // Catch: java.lang.Throwable -> L4d
            r5 = r3[r4]     // Catch: java.lang.Throwable -> L4d
            int r3 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r3 < 0) goto L43
            r2 = r1
            goto L55
        L43:
            int r4 = r4 + 1
            int r3 = r11.f4261i     // Catch: java.lang.Throwable -> L4d
            if (r4 != r3) goto L4a
            r4 = r0
        L4a:
            int r1 = r1 + 1
            goto L37
        L4d:
            r0 = move-exception
            r12 = r0
            r3 = r11
            goto L87
        L51:
            if (r14 == 0) goto L54
            goto L55
        L54:
            r2 = r10
        L55:
            r3 = r11
            r6 = r12
            goto L61
        L58:
            int r5 = r2 - r1
            r8 = 1
            r3 = r11
            r6 = r12
            int r2 = r3.l(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L6e
        L61:
            if (r2 != r10) goto L65
            monitor-exit(r3)
            return r0
        L65:
            r3.t = r6     // Catch: java.lang.Throwable -> L6e
            int r11 = r3.s     // Catch: java.lang.Throwable -> L6e
            int r11 = r11 + r2
            r3.s = r11     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r3)
            return r9
        L6e:
            r0 = move-exception
        L6f:
            r12 = r0
            goto L87
        L71:
            r0 = move-exception
            r3 = r11
            goto L6f
        L74:
            monitor-exit(r3)
            return r0
        L76:
            r0 = move-exception
            r3 = r11
        L78:
            r11 = r0
            r12 = r11
            goto L87
        L7b:
            r0 = move-exception
            r3 = r11
            goto L78
        L7e:
            r0 = move-exception
            r3 = r11
        L80:
            r11 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L85
            throw r11     // Catch: java.lang.Throwable -> L83
        L83:
            r0 = move-exception
            goto L78
        L85:
            r0 = move-exception
            goto L80
        L87:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6e
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u49.B(long, boolean):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void C(int i2) {
        boolean z;
        if (i2 >= 0) {
            try {
                if (this.s + i2 <= this.p) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        bxb.h(z);
        this.s += i2;
    }

    @Override // defpackage.cha
    public final void a(gl7 gl7Var, int i2, int i3) {
        while (true) {
            q49 q49Var = this.a;
            if (i2 <= 0) {
                q49Var.getClass();
                return;
            }
            int iC = q49Var.c(i2);
            tp3 tp3Var = (tp3) q49Var.f3936h;
            nj njVar = (nj) tp3Var.d;
            gl7Var.e(njVar.a, ((int) (q49Var.c - tp3Var.b)) + njVar.b, iC);
            i2 -= iC;
            long j = q49Var.c + ((long) iC);
            q49Var.c = j;
            tp3 tp3Var2 = (tp3) q49Var.f3936h;
            if (j == tp3Var2.c) {
                q49Var.f3936h = (tp3) tp3Var2.e;
            }
        }
    }

    @Override // defpackage.cha
    public final int b(q12 q12Var, int i2, boolean z) throws EOFException {
        q49 q49Var = this.a;
        int iC = q49Var.c(i2);
        tp3 tp3Var = (tp3) q49Var.f3936h;
        nj njVar = (nj) tp3Var.d;
        int i3 = q12Var.read(njVar.a, ((int) (q49Var.c - tp3Var.b)) + njVar.b, iC);
        if (i3 == -1) {
            if (z) {
                return -1;
            }
            zg0.g();
            return 0;
        }
        long j = q49Var.c + ((long) i3);
        q49Var.c = j;
        tp3 tp3Var2 = (tp3) q49Var.f3936h;
        if (j == tp3Var2.c) {
            q49Var.f3936h = (tp3) tp3Var2.e;
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0118 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:60:0x0099, B:62:0x009d, B:66:0x00b3, B:69:0x00ba, B:73:0x00c2, B:78:0x00fd, B:101:0x0175, B:103:0x017e, B:80:0x0118, B:82:0x0121, B:84:0x0126, B:86:0x013b, B:90:0x0144, B:91:0x0149, B:93:0x014f, B:97:0x015d, B:99:0x0162, B:100:0x0172, B:83:0x0124), top: B:109:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0121 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:60:0x0099, B:62:0x009d, B:66:0x00b3, B:69:0x00ba, B:73:0x00c2, B:78:0x00fd, B:101:0x0175, B:103:0x017e, B:80:0x0118, B:82:0x0121, B:84:0x0126, B:86:0x013b, B:90:0x0144, B:91:0x0149, B:93:0x014f, B:97:0x015d, B:99:0x0162, B:100:0x0172, B:83:0x0124), top: B:109:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0124 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:60:0x0099, B:62:0x009d, B:66:0x00b3, B:69:0x00ba, B:73:0x00c2, B:78:0x00fd, B:101:0x0175, B:103:0x017e, B:80:0x0118, B:82:0x0121, B:84:0x0126, B:86:0x013b, B:90:0x0144, B:91:0x0149, B:93:0x014f, B:97:0x015d, B:99:0x0162, B:100:0x0172, B:83:0x0124), top: B:109:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x013b A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:60:0x0099, B:62:0x009d, B:66:0x00b3, B:69:0x00ba, B:73:0x00c2, B:78:0x00fd, B:101:0x0175, B:103:0x017e, B:80:0x0118, B:82:0x0121, B:84:0x0126, B:86:0x013b, B:90:0x0144, B:91:0x0149, B:93:0x014f, B:97:0x015d, B:99:0x0162, B:100:0x0172, B:83:0x0124), top: B:109:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:89:0x0143  */
    /* JADX WARN: Code duplicated, block: B:93:0x014f A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:60:0x0099, B:62:0x009d, B:66:0x00b3, B:69:0x00ba, B:73:0x00c2, B:78:0x00fd, B:101:0x0175, B:103:0x017e, B:80:0x0118, B:82:0x0121, B:84:0x0126, B:86:0x013b, B:90:0x0144, B:91:0x0149, B:93:0x014f, B:97:0x015d, B:99:0x0162, B:100:0x0172, B:83:0x0124), top: B:109:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x015a  */
    /* JADX WARN: Code duplicated, block: B:96:0x015c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0162 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:60:0x0099, B:62:0x009d, B:66:0x00b3, B:69:0x00ba, B:73:0x00c2, B:78:0x00fd, B:101:0x0175, B:103:0x017e, B:80:0x0118, B:82:0x0121, B:84:0x0126, B:86:0x013b, B:90:0x0144, B:91:0x0149, B:93:0x014f, B:97:0x015d, B:99:0x0162, B:100:0x0172, B:83:0x0124), top: B:109:0x0099 }] */
    @Override // defpackage.cha
    public void c(long j, int i2, int i3, int i4, aha ahaVar) {
        a23 a23Var;
        wj1 wj1Var;
        int i5;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.z) {
            b bVar = this.A;
            bxb.n(bVar);
            d(bVar);
        }
        int i6 = i2 & 1;
        boolean z4 = i6 != 0;
        if (this.x) {
            if (!z4) {
                return;
            } else {
                this.x = false;
            }
        }
        long j2 = j + this.F;
        if (this.D) {
            if (j2 < this.t) {
                return;
            }
            if (i6 == 0) {
                if (!this.E) {
                    te6.J0("Overriding unexpected non-sync sample for format: " + this.B);
                    this.E = true;
                }
                i2 |= 1;
            }
        }
        if (this.G) {
            if (!z4) {
                return;
            }
            synchronized (this) {
                if (this.p == 0) {
                    z3 = j2 > this.u;
                } else {
                    synchronized (this) {
                        long jMax = Math.max(this.u, o(this.s));
                        if (jMax >= j2) {
                            z3 = false;
                        } else {
                            j(this.q + e(j2));
                            z3 = true;
                        }
                    }
                }
            }
            if (!z3) {
                return;
            } else {
                this.G = false;
            }
        }
        long j3 = (this.a.c - ((long) i3)) - ((long) i4);
        synchronized (this) {
            try {
                int i7 = this.p;
                if (i7 > 0) {
                    int iQ = q(i7 - 1);
                    bxb.h(this.k[iQ] + ((long) this.l[iQ]) <= j3);
                }
                this.w = (536870912 & i2) != 0;
                this.v = Math.max(this.v, j2);
                int iQ2 = q(this.p);
                this.n[iQ2] = j2;
                this.k[iQ2] = j3;
                this.l[iQ2] = i3;
                this.m[iQ2] = i2;
                this.o[iQ2] = ahaVar;
                this.j[iQ2] = this.C;
                if (((SparseArray) this.c.c).size() == 0) {
                    b bVar2 = this.B;
                    bVar2.getClass();
                    if (this.d != null) {
                        a23Var = a23.b;
                    } else {
                        a23Var = a23.b;
                    }
                    wj1Var = this.c;
                    i5 = this.q + this.p;
                    r49 r49Var = new r49(a23Var, bVar2);
                    sparseArray = (SparseArray) wj1Var.c;
                    if (wj1Var.b == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bxb.m(z2);
                        wj1Var.b = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i5 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bxb.h(z);
                        if (iKeyAt == i5) {
                            ((gx8) wj1Var.d).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i5, r49Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.c;
                    if (!((r49) sparseArray2.valueAt(sparseArray2.size() - 1)).a.equals(this.B)) {
                        b bVar3 = this.B;
                        bVar3.getClass();
                        if (this.d != null) {
                            a23Var = a23.b;
                        } else {
                            a23Var = a23.b;
                        }
                        wj1Var = this.c;
                        i5 = this.q + this.p;
                        r49 r49Var2 = new r49(a23Var, bVar3);
                        sparseArray = (SparseArray) wj1Var.c;
                        if (wj1Var.b == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            bxb.m(z2);
                            wj1Var.b = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i5 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bxb.h(z);
                            if (iKeyAt == i5) {
                                ((gx8) wj1Var.d).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i5, r49Var2);
                    }
                }
                int i8 = this.p + 1;
                this.p = i8;
                int i9 = this.f4261i;
                if (i8 == i9) {
                    int i10 = i9 + 1000;
                    long[] jArr = new long[i10];
                    long[] jArr2 = new long[i10];
                    long[] jArr3 = new long[i10];
                    int[] iArr = new int[i10];
                    int[] iArr2 = new int[i10];
                    aha[] ahaVarArr = new aha[i10];
                    int i11 = this.r;
                    int i12 = i9 - i11;
                    System.arraycopy(this.k, i11, jArr2, 0, i12);
                    System.arraycopy(this.n, this.r, jArr3, 0, i12);
                    System.arraycopy(this.m, this.r, iArr, 0, i12);
                    System.arraycopy(this.l, this.r, iArr2, 0, i12);
                    System.arraycopy(this.o, this.r, ahaVarArr, 0, i12);
                    System.arraycopy(this.j, this.r, jArr, 0, i12);
                    int i13 = this.r;
                    System.arraycopy(this.k, 0, jArr2, i12, i13);
                    System.arraycopy(this.n, 0, jArr3, i12, i13);
                    System.arraycopy(this.m, 0, iArr, i12, i13);
                    System.arraycopy(this.l, 0, iArr2, i12, i13);
                    System.arraycopy(this.o, 0, ahaVarArr, i12, i13);
                    System.arraycopy(this.j, 0, jArr, i12, i13);
                    this.k = jArr2;
                    this.n = jArr3;
                    this.m = iArr;
                    this.l = iArr2;
                    this.o = ahaVarArr;
                    this.j = jArr;
                    this.r = 0;
                    this.f4261i = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:4:0x000a, B:8:0x0016, B:13:0x0028, B:15:0x0041, B:19:0x005b, B:18:0x0059), top: B:29:0x000a }] */
    @Override // defpackage.cha
    public final void d(b bVar) {
        b bVarM = m(bVar);
        boolean z = false;
        this.z = false;
        this.A = bVar;
        synchronized (this) {
            try {
                this.y = false;
                if (!Objects.equals(bVarM, this.B)) {
                    if (((SparseArray) this.c.c).size() == 0) {
                        this.B = bVarM;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.c;
                        if (((r49) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(bVarM)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.c;
                            this.B = ((r49) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        } else {
                            this.B = bVarM;
                        }
                    }
                    boolean z2 = this.D;
                    b bVar2 = this.B;
                    this.D = z2 & rk6.a(bVar2.n, bVar2.k);
                    this.E = false;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        t49 t49Var = this.f;
        if (t49Var == null || !z) {
            return;
        }
        t49Var.a();
    }

    public final int e(long j) {
        int i2 = this.p;
        int iQ = q(i2 - 1);
        while (i2 > this.s && this.n[iQ] >= j) {
            i2--;
            iQ--;
            if (iQ == -1) {
                iQ = this.f4261i - 1;
            }
        }
        return i2;
    }

    public final long f(int i2) {
        this.u = Math.max(this.u, o(i2));
        this.p -= i2;
        int i3 = this.q + i2;
        this.q = i3;
        int i4 = this.r + i2;
        this.r = i4;
        int i5 = this.f4261i;
        if (i4 >= i5) {
            this.r = i4 - i5;
        }
        int i6 = this.s - i2;
        this.s = i6;
        int i7 = 0;
        if (i6 < 0) {
            this.s = 0;
        }
        wj1 wj1Var = this.c;
        SparseArray sparseArray = (SparseArray) wj1Var.c;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((gx8) wj1Var.d).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = wj1Var.b;
            if (i9 > 0) {
                wj1Var.b = i9 - 1;
            }
            i7 = i8;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i10 = this.r;
        if (i10 == 0) {
            i10 = this.f4261i;
        }
        int i11 = i10 - 1;
        return this.k[i11] + ((long) this.l[i11]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void g(long j, boolean z) throws Throwable {
        Throwable th;
        q49 q49Var = this.a;
        synchronized (this) {
            try {
                try {
                    int i2 = this.p;
                    long jF = -1;
                    if (i2 != 0) {
                        long[] jArr = this.n;
                        int i3 = this.r;
                        if (j >= jArr[i3]) {
                            if (z) {
                                try {
                                    int i4 = this.s;
                                    if (i4 != i2) {
                                        i2 = i4 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int iL = l(i3, i2, j, false);
                            if (iL != -1) {
                                jF = f(iL);
                            }
                        }
                    }
                    q49Var.b(jF);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void h() {
        long jF;
        q49 q49Var = this.a;
        synchronized (this) {
            int i2 = this.p;
            jF = i2 == 0 ? -1L : f(i2);
        }
        q49Var.b(jF);
    }

    public final void i(long j) {
        long jMax;
        if (this.p == 0) {
            return;
        }
        synchronized (this) {
            jMax = Math.max(this.u, o(this.s));
        }
        bxb.h(j > jMax);
        k(this.q + e(j));
    }

    public final long j(int i2) {
        int i3 = this.q;
        int i4 = this.p;
        int i5 = (i3 + i4) - i2;
        boolean z = false;
        bxb.h(i5 >= 0 && i5 <= i4 - this.s);
        int i6 = this.p - i5;
        this.p = i6;
        this.v = Math.max(this.u, o(i6));
        if (i5 == 0 && this.w) {
            z = true;
        }
        this.w = z;
        wj1 wj1Var = this.c;
        SparseArray sparseArray = (SparseArray) wj1Var.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i2 < sparseArray.keyAt(size); size--) {
            ((gx8) wj1Var.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        wj1Var.b = sparseArray.size() > 0 ? Math.min(wj1Var.b, sparseArray.size() - 1) : -1;
        int i7 = this.p;
        if (i7 == 0) {
            return 0L;
        }
        int iQ = q(i7 - 1);
        return this.k[iQ] + ((long) this.l[iQ]);
    }

    public final void k(int i2) {
        tp3 tp3Var;
        long j = j(i2);
        q49 q49Var = this.a;
        int i3 = q49Var.b;
        bxb.h(j <= q49Var.c);
        q49Var.c = j;
        if (j != 0) {
            tp3 tp3Var2 = (tp3) q49Var.f;
            if (j != tp3Var2.b) {
                while (true) {
                    long j2 = q49Var.c;
                    long j3 = tp3Var2.c;
                    tp3Var = (tp3) tp3Var2.e;
                    if (j2 <= j3) {
                        break;
                    } else {
                        tp3Var2 = tp3Var;
                    }
                }
                tp3Var.getClass();
                q49Var.a(tp3Var);
                tp3 tp3Var3 = new tp3(i3, 2, tp3Var2.c);
                tp3Var2.e = tp3Var3;
                if (q49Var.c == tp3Var2.c) {
                    tp3Var2 = tp3Var3;
                }
                q49Var.f3936h = tp3Var2;
                if (((tp3) q49Var.g) == tp3Var) {
                    q49Var.g = tp3Var3;
                    return;
                }
                return;
            }
        }
        q49Var.a((tp3) q49Var.f);
        tp3 tp3Var4 = new tp3(i3, 2, q49Var.c);
        q49Var.f = tp3Var4;
        q49Var.g = tp3Var4;
        q49Var.f3936h = tp3Var4;
    }

    public final int l(int i2, int i3, long j, boolean z) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j2 = this.n[i2];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i2] & 1) != 0) {
                if (j2 == j) {
                    return i5;
                }
                i4 = i5;
            }
            i2++;
            if (i2 == this.f4261i) {
                i2 = 0;
            }
        }
        return i4;
    }

    public b m(b bVar) {
        if (this.F == 0 || bVar.s == Long.MAX_VALUE) {
            return bVar;
        }
        mx3 mx3VarA = bVar.a();
        mx3VarA.r = bVar.s + this.F;
        return new b(mx3VarA);
    }

    public final synchronized long n() {
        return this.v;
    }

    public final long o(int i2) {
        long jMax = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int iQ = q(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            jMax = Math.max(jMax, this.n[iQ]);
            if ((this.m[iQ] & 1) != 0) {
                return jMax;
            }
            iQ--;
            if (iQ == -1) {
                iQ = this.f4261i - 1;
            }
        }
        return jMax;
    }

    public final int p() {
        return this.q + this.s;
    }

    public final int q(int i2) {
        int i3 = this.r + i2;
        int i4 = this.f4261i;
        return i3 < i4 ? i3 : i3 - i4;
    }

    public final synchronized int r(long j, boolean z) {
        try {
            try {
                int iQ = q(this.s);
                int i2 = this.s;
                int i3 = this.p;
                if (!(i2 != i3) || j < this.n[iQ]) {
                    return 0;
                }
                if (j > this.v && z) {
                    return i3 - i2;
                }
                int iL = l(iQ, i3 - i2, j, true);
                if (iL == -1) {
                    return 0;
                }
                return iL;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized b s() {
        return this.y ? null : this.B;
    }

    public final synchronized boolean t(boolean z) {
        b bVar;
        boolean z2 = false;
        if (this.s != this.p) {
            if (((r49) this.c.f(p())).a != this.g) {
                return true;
            }
            return u(q(this.s));
        }
        if (z || this.w || ((bVar = this.B) != null && bVar != this.g)) {
            z2 = true;
        }
        return z2;
    }

    public final boolean u(int i2) {
        ab6 ab6Var = this.f4260h;
        if (ab6Var == null || ab6Var.D() == 4) {
            return true;
        }
        if ((this.m[i2] & 1073741824) != 0) {
            return false;
        }
        this.f4260h.getClass();
        return false;
    }

    public final void v() {
        ab6 ab6Var = this.f4260h;
        if (ab6Var == null || ab6Var.D() != 1) {
            return;
        }
        DrmSession$DrmSessionException drmSession$DrmSessionExceptionY = this.f4260h.y();
        drmSession$DrmSessionExceptionY.getClass();
        throw drmSession$DrmSessionExceptionY;
    }

    public final void w(b bVar, j72 j72Var) {
        b bVar2;
        b bVar3 = this.g;
        boolean z = bVar3 == null;
        DrmInitData drmInitData = bVar3 == null ? null : bVar3.r;
        this.g = bVar;
        DrmInitData drmInitData2 = bVar.r;
        b23 b23Var = this.d;
        if (b23Var != null) {
            int iC = b23Var.c(bVar);
            mx3 mx3VarA = bVar.a();
            mx3VarA.L = iC;
            bVar2 = new b(mx3VarA);
        } else {
            bVar2 = bVar;
        }
        j72Var.c = bVar2;
        j72Var.b = this.f4260h;
        if (b23Var == null) {
            return;
        }
        if (z || !Objects.equals(drmInitData, drmInitData2)) {
            ab6 ab6Var = this.f4260h;
            u13 u13Var = this.e;
            ab6 ab6VarA = b23Var.a(u13Var, bVar);
            this.f4260h = ab6VarA;
            j72Var.b = ab6VarA;
            if (ab6Var != null) {
                ab6Var.O(u13Var);
            }
        }
    }

    public final synchronized long x() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.s != this.p ? this.j[q(this.s)] : this.C;
    }

    public final int y(j72 j72Var, j42 j42Var, int i2, boolean z) {
        int i3;
        boolean z2 = (i2 & 2) != 0;
        n21 n21Var = this.b;
        synchronized (this) {
            try {
                j42Var.f = false;
                i3 = -3;
                if (this.s != this.p) {
                    b bVar = ((r49) this.c.f(p())).a;
                    if (z2 || bVar != this.g) {
                        w(bVar, j72Var);
                        i3 = -5;
                    } else {
                        int iQ = q(this.s);
                        if (u(iQ)) {
                            j42Var.b = this.m[iQ];
                            if (this.s == this.p - 1 && (z || this.w)) {
                                j42Var.a(536870912);
                            }
                            j42Var.g = this.n[iQ];
                            n21Var.a = this.l[iQ];
                            n21Var.b = this.k[iQ];
                            n21Var.c = this.o[iQ];
                            i3 = -4;
                        } else {
                            j42Var.f = true;
                        }
                    }
                } else if (z || this.w) {
                    j42Var.b = 4;
                    j42Var.g = Long.MIN_VALUE;
                    i3 = -4;
                } else {
                    b bVar2 = this.B;
                    if (bVar2 != null && (z2 || bVar2 != this.g)) {
                        w(bVar2, j72Var);
                        i3 = -5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 == -4 && !j42Var.e(4)) {
            boolean z3 = (i2 & 1) != 0;
            if ((i2 & 4) == 0) {
                q49 q49Var = this.a;
                n21 n21Var2 = this.b;
                if (z3) {
                    q49.h((tp3) q49Var.g, j42Var, n21Var2, (gl7) q49Var.e);
                } else {
                    q49Var.g = q49.h((tp3) q49Var.g, j42Var, n21Var2, (gl7) q49Var.e);
                }
            }
            if (!z3) {
                this.s++;
            }
        }
        return i3;
    }

    public final void z(boolean z) {
        q49 q49Var = this.a;
        q49Var.a((tp3) q49Var.f);
        tp3 tp3Var = (tp3) q49Var.f;
        int i2 = q49Var.b;
        bxb.m(((nj) tp3Var.d) == null);
        tp3Var.b = 0L;
        tp3Var.c = i2;
        tp3 tp3Var2 = (tp3) q49Var.f;
        q49Var.g = tp3Var2;
        q49Var.f3936h = tp3Var2;
        q49Var.c = 0L;
        ((e52) q49Var.d).b();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        wj1 wj1Var = this.c;
        SparseArray sparseArray = (SparseArray) wj1Var.c;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((gx8) wj1Var.d).accept(sparseArray.valueAt(i3));
        }
        wj1Var.b = -1;
        sparseArray.clear();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
    }
}
