package defpackage;

import androidx.compose.runtime.snapshots.a;
import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xr6 extends wo9 {
    public static final int[] n = new int[0];
    public final Function1 e;
    public final Function1 f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ur6 f4580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f4581i;
    public b j;
    public int[] k;
    public int l;
    public boolean m;

    public xr6(int i2, b bVar, Function1 function1, Function1 function2) {
        super(i2, bVar);
        this.e = function1;
        this.f = function2;
        this.j = b.e;
        this.k = n;
        this.l = 1;
    }

    public void A(ur6 ur6Var) {
        this.f4580h = ur6Var;
    }

    public xr6 B(Function1 function1, Function1 function2) {
        sy6 sy6Var;
        if (this.c) {
            n39.J("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            n39.K("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = c.c;
        synchronized (obj) {
            int i2 = c.e;
            c.e = i2 + 1;
            c.d = c.d.i(i2);
            b bVarE = e();
            r(bVarE.i(i2));
            sy6Var = new sy6(i2, c.e(bVarE, d() + 1, i2), c.l(function1, f(), true), c.b(function2, i()), this);
        }
        if (this.m || this.c) {
            return sy6Var;
        }
        int iD = d();
        synchronized (obj) {
            int i3 = c.e;
            c.e = i3 + 1;
            q(i3);
            c.d = c.d.i(d());
            Unit unit = Unit.a;
        }
        r(c.e(e(), iD + 1, d()));
        return sy6Var;
    }

    @Override // defpackage.wo9
    public final void b() {
        c.d = c.d.c(d()).b(this.j);
    }

    @Override // defpackage.wo9
    public void c() {
        if (this.c) {
            return;
        }
        super.c();
        l();
    }

    @Override // defpackage.wo9
    public boolean g() {
        return false;
    }

    @Override // defpackage.wo9
    public int h() {
        return this.g;
    }

    @Override // defpackage.wo9
    public Function1 i() {
        return this.f;
    }

    @Override // defpackage.wo9
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[LOOP:0: B:15:0x002b->B:32:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[EDGE_INSN: B:40:0x0083->B:35:0x0083 BREAK  A[LOOP:0: B:15:0x002b->B:32:0x007a], SYNTHETIC] */
    @Override // defpackage.wo9
    public void l() {
        int i2 = this.l;
        if (i2 <= 0) {
            n39.J("no pending nested snapshots");
            throw null;
        }
        int i3 = i2 - 1;
        this.l = i3;
        if (i3 != 0 || this.m) {
            return;
        }
        ur6 ur6VarW = w();
        if (ur6VarW != null) {
            if (this.m) {
                n39.K("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = ur6VarW.b;
            long[] jArr = ur6VarW.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((255 & j) < 128) {
                                for (lv9 firstStateRecord = ((jv9) objArr[(i4 << 3) + i6]).getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.b) {
                                    int i7 = firstStateRecord.a;
                                    if (i7 == iD || CollectionsKt.H(this.j, Integer.valueOf(i7))) {
                                        firstStateRecord.a = 0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.wo9
    public void m() {
        if (this.m || this.c) {
            return;
        }
        u();
    }

    @Override // defpackage.wo9
    public void n(jv9 jv9Var) {
        ur6 ur6VarW = w();
        if (ur6VarW == null) {
            int i2 = f69.a;
            ur6VarW = new ur6();
            A(ur6VarW);
        }
        ur6VarW.d(jv9Var);
    }

    @Override // defpackage.wo9
    public final void o() {
        int length = this.k.length;
        for (int i2 = 0; i2 < length; i2++) {
            c.u(this.k[i2]);
        }
        int i3 = this.d;
        if (i3 >= 0) {
            c.u(i3);
            this.d = -1;
        }
    }

    @Override // defpackage.wo9
    public void s(int i2) {
        this.g = i2;
    }

    @Override // defpackage.wo9
    public wo9 t(Function1 function1) {
        ty6 ty6Var;
        if (this.c) {
            n39.J("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            n39.K("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = c.c;
        synchronized (obj) {
            int i2 = c.e;
            c.e = i2 + 1;
            c.d = c.d.i(i2);
            ty6Var = new ty6(i2, c.e(e(), iD + 1, i2), c.l(function1, f(), true), this);
        }
        if (this.m || this.c) {
            return ty6Var;
        }
        int iD2 = d();
        synchronized (obj) {
            int i3 = c.e;
            c.e = i3 + 1;
            q(i3);
            c.d = c.d.i(d());
            Unit unit = Unit.a;
        }
        r(c.e(e(), iD2 + 1, d()));
        return ty6Var;
    }

    public final void u() {
        z(d());
        Unit unit = Unit.a;
        if (this.m || this.c) {
            return;
        }
        int iD = d();
        synchronized (c.c) {
            int i2 = c.e;
            c.e = i2 + 1;
            q(i2);
            c.d = c.d.i(d());
        }
        r(c.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161 A[EDGE_INSN: B:102:0x0161->B:77:0x0161 BREAK  A[LOOP:4: B:66:0x0132->B:76:0x015e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[Catch: all -> 0x0114, LOOP:2: B:48:0x00ec->B:60:0x011f, LOOP_END, TryCatch #0 {all -> 0x0114, blocks: (B:43:0x00d0, B:45:0x00e0, B:48:0x00ec, B:50:0x00f8, B:52:0x0102, B:54:0x0108, B:57:0x0117, B:63:0x0128, B:66:0x0132, B:68:0x013c, B:70:0x0146, B:72:0x014c, B:73:0x0156, B:76:0x015e, B:77:0x0161, B:79:0x0165, B:81:0x016c, B:82:0x0178, B:60:0x011f), top: B:90:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:75:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x015e A[Catch: all -> 0x0114, LOOP:4: B:66:0x0132->B:76:0x015e, LOOP_END, TryCatch #0 {all -> 0x0114, blocks: (B:43:0x00d0, B:45:0x00e0, B:48:0x00ec, B:50:0x00f8, B:52:0x0102, B:54:0x0108, B:57:0x0117, B:63:0x0128, B:66:0x0132, B:68:0x013c, B:70:0x0146, B:72:0x014c, B:73:0x0156, B:76:0x015e, B:77:0x0161, B:79:0x0165, B:81:0x016c, B:82:0x0178, B:60:0x011f), top: B:90:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0126 A[EDGE_INSN: B:97:0x0126->B:62:0x0126 BREAK  A[LOOP:2: B:48:0x00ec->B:60:0x011f], SYNTHETIC] */
    public lb0 v() {
        HashMap mapC;
        ur6 ur6Var;
        long j;
        long j2;
        ur6 ur6VarW = w();
        if (ur6VarW != null) {
            AtomicReference atomicReference = c.j;
            mapC = c.c((xr6) atomicReference.get(), this, c.d.c(((a) atomicReference.get()).b));
        } else {
            mapC = null;
        }
        List list = EmptyList.INSTANCE;
        synchronized (c.c) {
            try {
                c.d(this);
                if (ur6VarW == null || ur6VarW.d == 0) {
                    b();
                    a aVar = (a) c.j.get();
                    c.v(aVar, c.a);
                    ur6Var = aVar.f4580h;
                    if (ur6Var == null || !ur6Var.c()) {
                        ur6Var = null;
                    } else {
                        list = c.f122h;
                    }
                } else {
                    a aVar2 = (a) c.j.get();
                    lb0 lb0VarY = y(c.e, mapC, c.d.c(aVar2.b));
                    if (!lb0VarY.equals(yo9.f)) {
                        return lb0VarY;
                    }
                    b();
                    c.v(aVar2, c.a);
                    ur6Var = aVar2.f4580h;
                    A(null);
                    aVar2.f4580h = null;
                    list = c.f122h;
                }
                Unit unit = Unit.a;
                this.m = true;
                if (ur6Var != null) {
                    androidx.compose.runtime.collection.a aVar3 = new androidx.compose.runtime.collection.a(ur6Var);
                    if (!ur6Var.b()) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((Function2) list.get(i2)).invoke(aVar3, this);
                        }
                    }
                }
                if (ur6VarW != null && ur6VarW.c()) {
                    androidx.compose.runtime.collection.a aVar4 = new androidx.compose.runtime.collection.a(ur6VarW);
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((Function2) list.get(i3)).invoke(aVar4, this);
                    }
                }
                synchronized (c.c) {
                    try {
                        o();
                        c.g();
                        if (ur6Var != null) {
                            Object[] objArr = ur6Var.b;
                            long[] jArr = ur6Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i4 = 0;
                                j = 128;
                                while (true) {
                                    long j3 = jArr[i4];
                                    j2 = 255;
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i4 != length) {
                                            break;
                                            break;
                                        }
                                        i4++;
                                    } else {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((j3 & 255) < 128) {
                                                c.q((jv9) objArr[(i4 << 3) + i6]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i5 != 8) {
                                            break;
                                        }
                                        if (i4 != length) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        if (ur6VarW != null) {
                            Object[] objArr2 = ur6VarW.b;
                            long[] jArr2 = ur6VarW.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i7 = 0;
                                while (true) {
                                    long j4 = jArr2[i7];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i7 != length2) {
                                            break;
                                            break;
                                        }
                                        i7++;
                                    } else {
                                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                        for (int i9 = 0; i9 < i8; i9++) {
                                            if ((j4 & j2) < j) {
                                                c.q((jv9) objArr2[(i7 << 3) + i9]);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i8 != 8) {
                                            break;
                                        }
                                        if (i7 != length2) {
                                            break;
                                        }
                                        i7++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f4581i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i10 = 0; i10 < size3; i10++) {
                                c.q((jv9) arrayList.get(i10));
                            }
                        }
                        this.f4581i = null;
                        Unit unit2 = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return yo9.f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ur6 w() {
        return this.f4580h;
    }

    @Override // defpackage.wo9
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Function1 f() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x014b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x0184  */
    /* JADX WARN: Code duplicated, block: B:75:0x018b A[LOOP:3: B:74:0x0189->B:75:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final lb0 y(int i2, HashMap map, b bVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListB0;
        ArrayList arrayList3;
        int size;
        int i3;
        ArrayList arrayList4;
        int size2;
        int i4;
        jv9 jv9Var;
        lv9 lv9Var;
        b bVar2;
        Object[] objArr;
        long[] jArr;
        b bVar3;
        Object[] objArr2;
        long[] jArr2;
        int i5;
        int i6;
        lv9 lv9VarS;
        lv9 lv9VarMergeRecords;
        b bVarF = e().i(d()).f(this.j);
        ur6 ur6VarW = w();
        ur6VarW.getClass();
        Object[] objArr3 = ur6VarW.b;
        long[] jArr3 = ur6VarW.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i7 = 0;
            arrayList3 = null;
            arrayListB0 = null;
            while (true) {
                long j = jArr3[i7];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8;
                    int i9 = 8 - ((~(i7 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j & 255) < 128) {
                            jv9 jv9Var2 = (jv9) objArr3[(i7 << 3) + i10];
                            i6 = i8;
                            lv9 firstStateRecord = jv9Var2.getFirstStateRecord();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i5 = i10;
                            lv9 lv9VarS2 = c.s(firstStateRecord, i2, bVar);
                            if (lv9VarS2 == null || (lv9VarS = c.s(firstStateRecord, d(), bVarF)) == null) {
                                bVar3 = bVarF;
                            } else {
                                bVar3 = bVarF;
                                if (lv9VarS.a != 1 && !lv9VarS2.equals(lv9VarS)) {
                                    lv9 lv9VarS3 = c.s(firstStateRecord, d(), e());
                                    if (lv9VarS3 == null) {
                                        c.r();
                                        throw null;
                                    }
                                    if (map == null || (lv9VarMergeRecords = (lv9) map.get(lv9VarS2)) == null) {
                                        lv9VarMergeRecords = jv9Var2.mergeRecords(lv9VarS, lv9VarS2, lv9VarS3);
                                    }
                                    if (lv9VarMergeRecords == null) {
                                        return new xo9();
                                    }
                                    if (!lv9VarMergeRecords.equals(lv9VarS3)) {
                                        if (lv9VarMergeRecords.equals(lv9VarS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new Pair(jv9Var2, lv9VarS2.b()));
                                            if (arrayListB0 == null) {
                                                arrayListB0 = new ArrayList();
                                            }
                                            arrayListB0.add(jv9Var2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!lv9VarMergeRecords.equals(lv9VarS) ? new Pair(jv9Var2, lv9VarMergeRecords) : new Pair(jv9Var2, lv9VarS.b()));
                                        }
                                    }
                                }
                            }
                        } else {
                            bVar3 = bVarF;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i5 = i10;
                            i6 = i8;
                        }
                        j >>= i6;
                        i10 = i5 + 1;
                        i8 = i6;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        bVarF = bVar3;
                    }
                    bVar2 = bVarF;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i9 != i8) {
                        break;
                    }
                } else {
                    bVar2 = bVarF;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i7 != length) {
                    i7++;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    bVarF = bVar2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListB0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i4 = 0; i4 < size2; i4++) {
                    Pair pair = (Pair) arrayList3.get(i4);
                    jv9Var = (jv9) pair.component1();
                    lv9Var = (lv9) pair.component2();
                    lv9Var.a = d();
                    synchronized (c.c) {
                        lv9Var.b = jv9Var.getFirstStateRecord();
                        jv9Var.prependStateRecord(lv9Var);
                        Unit unit = Unit.a;
                    }
                }
            }
            if (arrayListB0 != null) {
                size = arrayListB0.size();
                for (i3 = 0; i3 < size; i3++) {
                    ur6VarW.j((jv9) arrayListB0.get(i3));
                }
                arrayList4 = this.f4581i;
                if (arrayList4 != null) {
                    arrayListB0 = CollectionsKt.b0(arrayListB0, arrayList4);
                }
                this.f4581i = arrayListB0;
            }
            return yo9.f;
        }
        arrayList = null;
        arrayList2 = null;
        arrayList3 = arrayList2;
        arrayListB0 = arrayList;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i4 < size2) {
                Pair pair2 = (Pair) arrayList3.get(i4);
                jv9Var = (jv9) pair2.component1();
                lv9Var = (lv9) pair2.component2();
                lv9Var.a = d();
                synchronized (c.c) {
                    lv9Var.b = jv9Var.getFirstStateRecord();
                    jv9Var.prependStateRecord(lv9Var);
                    Unit unit2 = Unit.a;
                }
            }
        }
        if (arrayListB0 != null) {
            size = arrayListB0.size();
            while (i3 < size) {
                ur6VarW.j((jv9) arrayListB0.get(i3));
            }
            arrayList4 = this.f4581i;
            if (arrayList4 != null) {
                arrayListB0 = CollectionsKt.b0(arrayListB0, arrayList4);
            }
            this.f4581i = arrayListB0;
        }
        return yo9.f;
    }

    public final void z(int i2) {
        synchronized (c.c) {
            this.j = this.j.i(i2);
            Unit unit = Unit.a;
        }
    }
}
