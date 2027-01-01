package defpackage;

import android.util.SparseArray;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v49 implements dha {
    public boolean A;
    public boolean B;
    public final q49 a;
    public final c23 d;
    public final v13 e;
    public aa8 f;
    public ox3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public gz6 f4352h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public ox3 z;
    public final n21 b = new n21();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4353i = 1000;
    public int[] j = new int[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public bha[] o = new bha[1000];
    public final wj1 c = new wj1(new gx8(12), (byte) 0);
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;

    public v49(e52 e52Var, c23 c23Var, v13 v13Var) {
        this.d = c23Var;
        this.e = v13Var;
        this.a = new q49(e52Var, (byte) 0);
    }

    @Override // defpackage.dha
    public final int a(r12 r12Var, int i2, boolean z) throws EOFException {
        q49 q49Var = this.a;
        int iC = q49Var.c(i2);
        tp3 tp3Var = (tp3) q49Var.f3936h;
        oj ojVar = (oj) tp3Var.d;
        int i3 = r12Var.read(ojVar.a, ((int) (q49Var.c - tp3Var.b)) + ojVar.b, iC);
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

    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:4:0x0002, B:8:0x000f, B:13:0x0021, B:15:0x003a, B:19:0x0055, B:81:0x0109, B:73:0x00f6, B:76:0x00fe, B:18:0x0053), top: B:91:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108  */
    @Override // defpackage.dha
    public final void b(ox3 ox3Var) {
        boolean z;
        boolean z2;
        vz vzVarD;
        int iB;
        synchronized (this) {
            z = false;
            try {
                this.y = false;
                if (!iya.a(ox3Var, this.z)) {
                    if (((SparseArray) this.c.c).size() == 0) {
                        this.z = ox3Var;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.c;
                        if (((s49) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(ox3Var)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.c;
                            this.z = ((s49) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        } else {
                            this.z = ox3Var;
                        }
                    }
                    ox3 ox3Var2 = this.z;
                    String str = ox3Var2.l;
                    String str2 = ox3Var2.f3848i;
                    ArrayList arrayList = qk6.a;
                    if (str != null) {
                        switch (str) {
                            case "audio/eac3-joc":
                            case "audio/mpeg-L1":
                            case "audio/mpeg-L2":
                            case "audio/ac3":
                            case "audio/raw":
                            case "audio/eac3":
                            case "audio/flac":
                            case "audio/mpeg":
                            case "audio/g711-alaw":
                            case "audio/g711-mlaw":
                                z2 = true;
                                break;
                            case "audio/mp4a-latm":
                                if (str2 != null && (vzVarD = qk6.d(str2)) != null && (iB = vzVarD.b()) != 0 && iB != 16) {
                                    z2 = true;
                                    break;
                                } else {
                                    z2 = false;
                                    break;
                                }
                                break;
                            default:
                                z2 = false;
                                break;
                        }
                    } else {
                        z2 = false;
                    }
                    this.A = z2;
                    this.B = false;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aa8 aa8Var = this.f;
        if (aa8Var == null || !z) {
            return;
        }
        aa8Var.p.post(aa8Var.n);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b5 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:23:0x0038, B:25:0x003c, B:29:0x0052, B:32:0x0059, B:36:0x0061, B:41:0x009a, B:64:0x0112, B:66:0x011b, B:43:0x00b5, B:45:0x00b9, B:47:0x00be, B:49:0x00d8, B:53:0x00e1, B:54:0x00e6, B:56:0x00ec, B:60:0x00fa, B:62:0x00ff, B:63:0x010f, B:46:0x00bc), top: B:71:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:23:0x0038, B:25:0x003c, B:29:0x0052, B:32:0x0059, B:36:0x0061, B:41:0x009a, B:64:0x0112, B:66:0x011b, B:43:0x00b5, B:45:0x00b9, B:47:0x00be, B:49:0x00d8, B:53:0x00e1, B:54:0x00e6, B:56:0x00ec, B:60:0x00fa, B:62:0x00ff, B:63:0x010f, B:46:0x00bc), top: B:71:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:23:0x0038, B:25:0x003c, B:29:0x0052, B:32:0x0059, B:36:0x0061, B:41:0x009a, B:64:0x0112, B:66:0x011b, B:43:0x00b5, B:45:0x00b9, B:47:0x00be, B:49:0x00d8, B:53:0x00e1, B:54:0x00e6, B:56:0x00ec, B:60:0x00fa, B:62:0x00ff, B:63:0x010f, B:46:0x00bc), top: B:71:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:23:0x0038, B:25:0x003c, B:29:0x0052, B:32:0x0059, B:36:0x0061, B:41:0x009a, B:64:0x0112, B:66:0x011b, B:43:0x00b5, B:45:0x00b9, B:47:0x00be, B:49:0x00d8, B:53:0x00e1, B:54:0x00e6, B:56:0x00ec, B:60:0x00fa, B:62:0x00ff, B:63:0x010f, B:46:0x00bc), top: B:71:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:23:0x0038, B:25:0x003c, B:29:0x0052, B:32:0x0059, B:36:0x0061, B:41:0x009a, B:64:0x0112, B:66:0x011b, B:43:0x00b5, B:45:0x00b9, B:47:0x00be, B:49:0x00d8, B:53:0x00e1, B:54:0x00e6, B:56:0x00ec, B:60:0x00fa, B:62:0x00ff, B:63:0x010f, B:46:0x00bc), top: B:71:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:23:0x0038, B:25:0x003c, B:29:0x0052, B:32:0x0059, B:36:0x0061, B:41:0x009a, B:64:0x0112, B:66:0x011b, B:43:0x00b5, B:45:0x00b9, B:47:0x00be, B:49:0x00d8, B:53:0x00e1, B:54:0x00e6, B:56:0x00ec, B:60:0x00fa, B:62:0x00ff, B:63:0x010f, B:46:0x00bc), top: B:71:0x0038 }] */
    @Override // defpackage.dha
    public final void c(long j, int i2, int i3, int i4, bha bhaVar) {
        a23 a23Var;
        wj1 wj1Var;
        int i5;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        int i6 = i2 & 1;
        boolean z3 = i6 != 0;
        if (this.x) {
            if (!z3) {
                return;
            } else {
                this.x = false;
            }
        }
        if (this.A) {
            if (j < this.t) {
                return;
            }
            if (i6 == 0) {
                if (!this.B) {
                    Objects.toString(this.z);
                    hw6.u0();
                    this.B = true;
                }
                i2 |= 1;
            }
        }
        long j2 = (this.a.c - ((long) i3)) - ((long) i4);
        synchronized (this) {
            try {
                int i7 = this.p;
                if (i7 > 0) {
                    int iH = h(i7 - 1);
                    jna.d(this.k[iH] + ((long) this.l[iH]) <= j2);
                }
                this.w = (536870912 & i2) != 0;
                this.v = Math.max(this.v, j);
                int iH2 = h(this.p);
                this.n[iH2] = j;
                this.k[iH2] = j2;
                this.l[iH2] = i3;
                this.m[iH2] = i2;
                this.o[iH2] = bhaVar;
                this.j[iH2] = 0;
                if (((SparseArray) this.c.c).size() == 0) {
                    if (this.d != null) {
                        a23Var = a23.c;
                    } else {
                        a23Var = a23.c;
                    }
                    wj1Var = this.c;
                    i5 = this.q + this.p;
                    ox3 ox3Var = this.z;
                    ox3Var.getClass();
                    s49 s49Var = new s49(a23Var, ox3Var);
                    sparseArray = (SparseArray) wj1Var.c;
                    if (wj1Var.b == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jna.h(z2);
                        wj1Var.b = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i5 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jna.d(z);
                        if (iKeyAt == i5) {
                            ((gx8) wj1Var.d).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i5, s49Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.c;
                    if (!((s49) sparseArray2.valueAt(sparseArray2.size() - 1)).a.equals(this.z)) {
                        if (this.d != null) {
                            a23Var = a23.c;
                        } else {
                            a23Var = a23.c;
                        }
                        wj1Var = this.c;
                        i5 = this.q + this.p;
                        ox3 ox3Var2 = this.z;
                        ox3Var2.getClass();
                        s49 s49Var2 = new s49(a23Var, ox3Var2);
                        sparseArray = (SparseArray) wj1Var.c;
                        if (wj1Var.b == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            jna.h(z2);
                            wj1Var.b = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i5 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            jna.d(z);
                            if (iKeyAt == i5) {
                                ((gx8) wj1Var.d).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i5, s49Var2);
                    }
                }
                int i8 = this.p + 1;
                this.p = i8;
                int i9 = this.f4353i;
                if (i8 == i9) {
                    int i10 = i9 + 1000;
                    int[] iArr = new int[i10];
                    long[] jArr = new long[i10];
                    long[] jArr2 = new long[i10];
                    int[] iArr2 = new int[i10];
                    int[] iArr3 = new int[i10];
                    bha[] bhaVarArr = new bha[i10];
                    int i11 = this.r;
                    int i12 = i9 - i11;
                    System.arraycopy(this.k, i11, jArr, 0, i12);
                    System.arraycopy(this.n, this.r, jArr2, 0, i12);
                    System.arraycopy(this.m, this.r, iArr2, 0, i12);
                    System.arraycopy(this.l, this.r, iArr3, 0, i12);
                    System.arraycopy(this.o, this.r, bhaVarArr, 0, i12);
                    System.arraycopy(this.j, this.r, iArr, 0, i12);
                    int i13 = this.r;
                    System.arraycopy(this.k, 0, jArr, i12, i13);
                    System.arraycopy(this.n, 0, jArr2, i12, i13);
                    System.arraycopy(this.m, 0, iArr2, i12, i13);
                    System.arraycopy(this.l, 0, iArr3, i12, i13);
                    System.arraycopy(this.o, 0, bhaVarArr, i12, i13);
                    System.arraycopy(this.j, 0, iArr, i12, i13);
                    this.k = jArr;
                    this.n = jArr2;
                    this.m = iArr2;
                    this.l = iArr3;
                    this.o = bhaVarArr;
                    this.j = iArr;
                    this.r = 0;
                    this.f4353i = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dha
    public final void d(int i2, hl7 hl7Var) {
        while (true) {
            q49 q49Var = this.a;
            if (i2 <= 0) {
                q49Var.getClass();
                return;
            }
            int iC = q49Var.c(i2);
            tp3 tp3Var = (tp3) q49Var.f3936h;
            oj ojVar = (oj) tp3Var.d;
            hl7Var.c(ojVar.a, ((int) (q49Var.c - tp3Var.b)) + ojVar.b, iC);
            i2 -= iC;
            long j = q49Var.c + ((long) iC);
            q49Var.c = j;
            tp3 tp3Var2 = (tp3) q49Var.f3936h;
            if (j == tp3Var2.c) {
                q49Var.f3936h = (tp3) tp3Var2.e;
            }
        }
    }

    public final long e(int i2) {
        long j = this.u;
        int i3 = 0;
        long jMax = Long.MIN_VALUE;
        if (i2 != 0) {
            int iH = h(i2 - 1);
            for (int i4 = 0; i4 < i2; i4++) {
                jMax = Math.max(jMax, this.n[iH]);
                if ((this.m[iH] & 1) != 0) {
                    break;
                }
                iH--;
                if (iH == -1) {
                    iH = this.f4353i - 1;
                }
            }
        }
        this.u = Math.max(j, jMax);
        this.p -= i2;
        int i5 = this.q + i2;
        this.q = i5;
        int i6 = this.r + i2;
        this.r = i6;
        int i7 = this.f4353i;
        if (i6 >= i7) {
            this.r = i6 - i7;
        }
        int i8 = this.s - i2;
        this.s = i8;
        if (i8 < 0) {
            this.s = 0;
        }
        wj1 wj1Var = this.c;
        SparseArray sparseArray = (SparseArray) wj1Var.c;
        while (i3 < sparseArray.size() - 1) {
            int i9 = i3 + 1;
            if (i5 < sparseArray.keyAt(i9)) {
                break;
            }
            ((gx8) wj1Var.d).accept(sparseArray.valueAt(i3));
            sparseArray.removeAt(i3);
            int i10 = wj1Var.b;
            if (i10 > 0) {
                wj1Var.b = i10 - 1;
            }
            i3 = i9;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i11 = this.r;
        if (i11 == 0) {
            i11 = this.f4353i;
        }
        int i12 = i11 - 1;
        return this.k[i12] + ((long) this.l[i12]);
    }

    public final void f() {
        long jE;
        q49 q49Var = this.a;
        synchronized (this) {
            int i2 = this.p;
            jE = i2 == 0 ? -1L : e(i2);
        }
        q49Var.b(jE);
    }

    public final int g(int i2, int i3, long j, boolean z) {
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
            if (i2 == this.f4353i) {
                i2 = 0;
            }
        }
        return i4;
    }

    public final int h(int i2) {
        int i3 = this.r + i2;
        int i4 = this.f4353i;
        return i3 < i4 ? i3 : i3 - i4;
    }

    public final synchronized boolean i(boolean z) {
        ox3 ox3Var;
        int i2 = this.s;
        boolean z2 = false;
        if (i2 != this.p) {
            if (((s49) this.c.f(this.q + i2)).a != this.g) {
                return true;
            }
            return j(h(this.s));
        }
        if (z || this.w || ((ox3Var = this.z) != null && ox3Var != this.g)) {
            z2 = true;
        }
        return z2;
    }

    public final boolean j(int i2) {
        gz6 gz6Var = this.f4352h;
        if (gz6Var == null || gz6Var.H() == 4) {
            return true;
        }
        if ((this.m[i2] & 1073741824) != 0) {
            return false;
        }
        this.f4352h.getClass();
        return false;
    }

    public final void k(ox3 ox3Var, b72 b72Var) {
        ox3 ox3Var2;
        ox3 ox3Var3 = this.g;
        boolean z = ox3Var3 == null;
        DrmInitData drmInitData = z ? null : ox3Var3.o;
        this.g = ox3Var;
        DrmInitData drmInitData2 = ox3Var.o;
        c23 c23Var = this.d;
        if (c23Var != null) {
            int iC = c23Var.c(ox3Var);
            nx3 nx3VarA = ox3Var.a();
            nx3VarA.D = iC;
            ox3Var2 = new ox3(nx3VarA);
        } else {
            ox3Var2 = ox3Var;
        }
        b72Var.c = ox3Var2;
        b72Var.b = this.f4352h;
        if (c23Var == null) {
            return;
        }
        if (z || !iya.a(drmInitData, drmInitData2)) {
            gz6 gz6Var = this.f4352h;
            v13 v13Var = this.e;
            gz6 gz6VarA = c23Var.a(v13Var, ox3Var);
            this.f4352h = gz6VarA;
            b72Var.b = gz6VarA;
            if (gz6Var != null) {
                gz6Var.O(v13Var);
            }
        }
    }

    public final void l(boolean z) {
        q49 q49Var = this.a;
        tp3 tp3Var = (tp3) q49Var.f;
        if (((oj) tp3Var.d) != null) {
            e52 e52Var = (e52) q49Var.d;
            synchronized (e52Var) {
                tp3 tp3Var2 = tp3Var;
                while (tp3Var2 != null) {
                    try {
                        oj[] ojVarArr = (oj[]) e52Var.g;
                        int i2 = e52Var.f;
                        e52Var.f = i2 + 1;
                        oj ojVar = (oj) tp3Var2.d;
                        ojVar.getClass();
                        ojVarArr[i2] = ojVar;
                        e52Var.e--;
                        tp3Var2 = (tp3) tp3Var2.e;
                        if (tp3Var2 == null || ((oj) tp3Var2.d) == null) {
                            tp3Var2 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                e52Var.notifyAll();
            }
            tp3Var.d = null;
            tp3Var.e = null;
        }
        tp3 tp3Var3 = (tp3) q49Var.f;
        int i3 = q49Var.b;
        jna.h(((oj) tp3Var3.d) == null);
        tp3Var3.b = 0L;
        tp3Var3.c = i3;
        tp3 tp3Var4 = (tp3) q49Var.f;
        q49Var.g = tp3Var4;
        q49Var.f3936h = tp3Var4;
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
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            ((gx8) wj1Var.d).accept(sparseArray.valueAt(i4));
        }
        wj1Var.b = -1;
        sparseArray.clear();
        if (z) {
            this.z = null;
            this.y = true;
        }
    }

    public final synchronized boolean m(long j, boolean z) throws Throwable {
        try {
            try {
                synchronized (this) {
                    try {
                        this.s = 0;
                        q49 q49Var = this.a;
                        q49Var.g = (tp3) q49Var.f;
                        int iH = h(0);
                        int i2 = this.s;
                        int i3 = this.p;
                        if (!(i2 != i3) || j < this.n[iH] || (j > this.v && !z)) {
                            return false;
                        }
                        int iG = g(iH, i3 - i2, j, true);
                        if (iG == -1) {
                            return false;
                        }
                        this.t = j;
                        this.s += iG;
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }
}
