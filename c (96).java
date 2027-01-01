package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import defpackage.ao1;
import defpackage.jv9;
import defpackage.kv9;
import defpackage.lv9;
import defpackage.lz;
import defpackage.pmb;
import defpackage.rl7;
import defpackage.ur6;
import defpackage.wj1;
import defpackage.wo9;
import defpackage.xr6;
import defpackage.yja;
import defpackage.zg0;
import defpackage.zja;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final Function1 a = new Function1<b, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((b) obj);
            return Unit.a;
        }

        public final void invoke(@NotNull b bVar) {
        }
    };
    public static final rl7 b = new rl7((byte) 0, 15);
    public static final Object c = new Object();
    public static b d;
    public static int e;
    public static final ao1 f;
    public static final wj1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static List f122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static List f123i;
    public static final AtomicReference j;
    public static final wo9 k;
    public static final AtomicInt l;

    static {
        b bVar = b.e;
        d = bVar;
        e = 2;
        ao1 ao1Var = new ao1();
        ao1Var.c = new int[16];
        ao1Var.d = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        ao1Var.e = iArr;
        f = ao1Var;
        wj1 wj1Var = new wj1(11);
        wj1Var.c = new int[16];
        wj1Var.d = new pmb[16];
        g = wj1Var;
        EmptyList emptyList = EmptyList.INSTANCE;
        f122h = emptyList;
        f123i = emptyList;
        int i4 = e;
        e = i4 + 1;
        a aVar = new a(i4, bVar);
        d = d.i(aVar.b);
        AtomicReference atomicReference = new AtomicReference(aVar);
        j = atomicReference;
        k = (wo9) atomicReference.get();
        l = new AtomicInt(0);
    }

    public static final void a() {
        f(new Function1<b, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$advanceGlobalSnapshot$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b) obj);
                return Unit.a;
            }

            public final void invoke(@NotNull b bVar) {
            }
        });
    }

    public static final Function1 b(final Function1 function1, final Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedWriteObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m68invoke(@NotNull Object obj) {
                function1.invoke(obj);
                function2.invoke(obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m68invoke(obj);
                return Unit.a;
            }
        };
    }

    public static final HashMap c(xr6 xr6Var, xr6 xr6Var2, b bVar) {
        long[] jArr;
        int i2;
        b bVar2;
        long[] jArr2;
        int i3;
        ur6 ur6VarW = xr6Var2.w();
        int iD = xr6Var.d();
        if (ur6VarW != null) {
            b bVarF = xr6Var2.e().i(xr6Var2.d()).f(xr6Var2.j);
            Object[] objArr = ur6VarW.b;
            long[] jArr3 = ur6VarW.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                jArr = jArr3;
                                i2 = iD;
                                bVar2 = bVarF;
                                if (i6 == i5) {
                                    break;
                                }
                                return map;
                            }
                            if ((255 & j2) < 128) {
                                jv9 jv9Var = (jv9) objArr[(i4 << 3) + i7];
                                lv9 firstStateRecord = jv9Var.getFirstStateRecord();
                                i3 = i5;
                                lv9 lv9VarS = s(firstStateRecord, iD, bVar);
                                if (lv9VarS == null) {
                                    jArr2 = jArr3;
                                } else {
                                    jArr2 = jArr3;
                                    lv9 lv9VarS2 = s(firstStateRecord, iD, bVarF);
                                    if (lv9VarS2 != null && !lv9VarS.equals(lv9VarS2)) {
                                        lv9 lv9VarS3 = s(firstStateRecord, xr6Var2.d(), xr6Var2.e());
                                        if (lv9VarS3 == null) {
                                            r();
                                            throw null;
                                        }
                                        lv9 lv9VarMergeRecords = jv9Var.mergeRecords(lv9VarS2, lv9VarS, lv9VarS3);
                                        if (lv9VarMergeRecords == null) {
                                            return null;
                                        }
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(lv9VarS, lv9VarMergeRecords);
                                        map = map;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                i3 = i5;
                            }
                            j2 >>= i3;
                            i7++;
                            i5 = i3;
                            jArr3 = jArr2;
                            iD = iD;
                            bVarF = bVarF;
                        }
                    } else {
                        jArr = jArr3;
                        i2 = iD;
                        bVar2 = bVarF;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    iD = i2;
                    bVarF = bVar2;
                }
            }
        }
        return null;
    }

    public static final void d(wo9 wo9Var) {
        int i2;
        if (d.e(wo9Var.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(wo9Var.d());
        sb.append(", disposed=");
        sb.append(wo9Var.c);
        sb.append(", applied=");
        xr6 xr6Var = wo9Var instanceof xr6 ? (xr6) wo9Var : null;
        sb.append(xr6Var != null ? Boolean.valueOf(xr6Var.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (c) {
            ao1 ao1Var = f;
            i2 = ao1Var.a > 0 ? ((int[]) ao1Var.c)[0] : -1;
        }
        zg0.l(i2, sb);
    }

    public static final b e(b bVar, int i2, int i3) {
        while (i2 < i3) {
            bVar = bVar.i(i2);
            i2++;
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[Catch: all -> 0x0097, LOOP:1: B:30:0x0067->B:42:0x00a1, LOOP_END, TryCatch #0 {all -> 0x0097, blocks: (B:25:0x0058, B:27:0x005d, B:30:0x0067, B:32:0x0077, B:34:0x0083, B:36:0x008c, B:39:0x0099, B:42:0x00a1, B:43:0x00a4), top: B:50:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[EDGE_INSN: B:58:0x00a4->B:43:0x00a4 BREAK  A[LOOP:1: B:30:0x0067->B:42:0x00a1], SYNTHETIC] */
    public static final Object f(Function1 function1) {
        Object obj;
        ur6 ur6Var;
        Object objV;
        wo9 wo9Var = k;
        wo9Var.getClass();
        synchronized (c) {
            try {
                obj = j.get();
                ur6Var = ((a) obj).f4580h;
                if (ur6Var != null) {
                    l.add(1);
                }
                objV = v((wo9) obj, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ur6Var != null) {
            try {
                List list = f122h;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Function2) list.get(i2)).invoke(new androidx.compose.runtime.collection.a(ur6Var), obj);
                }
                l.add(-1);
            } catch (Throwable th2) {
                l.add(-1);
                throw th2;
            }
        }
        synchronized (c) {
            try {
                g();
                if (ur6Var != null) {
                    Object[] objArr = ur6Var.b;
                    long[] jArr = ur6Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i3 = 0;
                        while (true) {
                            long j2 = jArr[i3];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i3 != length) {
                                    break;
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if ((255 & j2) < 128) {
                                        q((jv9) objArr[(i3 << 3) + i5]);
                                    }
                                    j2 >>= 8;
                                }
                                if (i4 != 8) {
                                    break;
                                }
                                if (i3 != length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    Unit unit = Unit.a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return objV;
    }

    public static final void g() {
        wj1 wj1Var = g;
        int i2 = wj1Var.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            pmb pmbVar = ((pmb[]) wj1Var.d)[i3];
            Object obj = pmbVar != null ? pmbVar.get() : null;
            if (obj != null && p((jv9) obj)) {
                if (i4 != i3) {
                    ((pmb[]) wj1Var.d)[i4] = pmbVar;
                    int[] iArr = (int[]) wj1Var.c;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((pmb[]) wj1Var.d)[i5] = null;
            ((int[]) wj1Var.c)[i5] = 0;
        }
        if (i4 != i2) {
            wj1Var.b = i4;
        }
    }

    public static final wo9 h(wo9 wo9Var, Function1 function1, boolean z) {
        boolean z2 = wo9Var instanceof xr6;
        if (z2 || wo9Var == null) {
            return new yja(z2 ? (xr6) wo9Var : null, function1, null, false, z);
        }
        return new zja(wo9Var, function1, z);
    }

    public static final lv9 i(lv9 lv9Var) {
        lv9 lv9VarS;
        wo9 wo9VarK = k();
        lv9 lv9VarS2 = s(lv9Var, wo9VarK.d(), wo9VarK.e());
        if (lv9VarS2 != null) {
            return lv9VarS2;
        }
        synchronized (c) {
            wo9 wo9VarK2 = k();
            lv9VarS = s(lv9Var, wo9VarK2.d(), wo9VarK2.e());
        }
        if (lv9VarS != null) {
            return lv9VarS;
        }
        r();
        throw null;
    }

    public static final lv9 j(lv9 lv9Var, wo9 wo9Var) {
        lv9 lv9VarS = s(lv9Var, wo9Var.d(), wo9Var.e());
        if (lv9VarS != null) {
            return lv9VarS;
        }
        r();
        throw null;
    }

    public static final wo9 k() {
        wo9 wo9Var = (wo9) b.Y();
        return wo9Var == null ? (wo9) j.get() : wo9Var;
    }

    public static final Function1 l(final Function1 function1, final Function1 function2, boolean z) {
        if (!z) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotKt$mergedReadObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m67invoke(@NotNull Object obj) {
                function1.invoke(obj);
                function2.invoke(obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m67invoke(obj);
                return Unit.a;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:33:0x005a BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0057]] */
    /* JADX WARN: Code duplicated, block: B:41:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.lv9 m(defpackage.lv9 r12, defpackage.jv9 r13) {
        /*
            lv9 r0 = r13.getFirstStateRecord()
            int r1 = androidx.compose.runtime.snapshots.c.e
            ao1 r2 = androidx.compose.runtime.snapshots.c.f
            int r3 = r2.a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L5a
            int r6 = r0.a
            if (r6 != 0) goto L1e
            goto L53
        L1e:
            if (r6 == 0) goto L57
            if (r6 > r1) goto L57
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L38
            if (r6 >= r11) goto L38
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
        L34:
            r6 = r2
            goto L47
        L36:
            r6 = r4
            goto L47
        L38:
            if (r6 < r11) goto L36
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L36
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L36
            goto L34
        L47:
            if (r6 != 0) goto L57
            if (r5 != 0) goto L4d
            r5 = r0
            goto L57
        L4d:
            int r1 = r0.a
            int r2 = r5.a
            if (r1 >= r2) goto L55
        L53:
            r3 = r0
            goto L5a
        L55:
            r3 = r5
            goto L5a
        L57:
            lv9 r0 = r0.b
            goto L17
        L5a:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L62
            r3.a = r0
            return r3
        L62:
            lv9 r12 = r12.b()
            r12.a = r0
            lv9 r0 = r13.getFirstStateRecord()
            r12.b = r0
            r13.prependStateRecord(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.c.m(lv9, jv9):lv9");
    }

    public static final void n(wo9 wo9Var, jv9 jv9Var) {
        wo9Var.s(wo9Var.h() + 1);
        Function1 function1I = wo9Var.i();
        if (function1I != null) {
            function1I.invoke(jv9Var);
        }
    }

    public static final lv9 o(lv9 lv9Var, kv9 kv9Var, wo9 wo9Var, lv9 lv9Var2) {
        lv9 lv9VarM;
        if (wo9Var.g()) {
            wo9Var.n(kv9Var);
        }
        int iD = wo9Var.d();
        if (lv9Var2.a == iD) {
            return lv9Var2;
        }
        synchronized (c) {
            lv9VarM = m(lv9Var, kv9Var);
        }
        lv9VarM.a = iD;
        if (lv9Var2.a != 1) {
            wo9Var.n(kv9Var);
        }
        return lv9VarM;
    }

    public static final boolean p(jv9 jv9Var) {
        lv9 lv9Var;
        int i2 = e;
        ao1 ao1Var = f;
        if (ao1Var.a > 0) {
            i2 = ((int[]) ao1Var.c)[0];
        }
        lv9 lv9Var2 = null;
        lv9 firstStateRecord = null;
        int i3 = 0;
        for (lv9 firstStateRecord2 = jv9Var.getFirstStateRecord(); firstStateRecord2 != null; firstStateRecord2 = firstStateRecord2.b) {
            int i4 = firstStateRecord2.a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (lv9Var2 == null) {
                    i3++;
                    lv9Var2 = firstStateRecord2;
                } else {
                    if (i4 < lv9Var2.a) {
                        lv9Var = lv9Var2;
                        lv9Var2 = firstStateRecord2;
                    } else {
                        lv9Var = firstStateRecord2;
                    }
                    if (firstStateRecord == null) {
                        firstStateRecord = jv9Var.getFirstStateRecord();
                        lv9 lv9Var3 = firstStateRecord;
                        while (true) {
                            if (firstStateRecord == null) {
                                firstStateRecord = lv9Var3;
                                break;
                            }
                            int i5 = firstStateRecord.a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (lv9Var3.a < i5) {
                                lv9Var3 = firstStateRecord;
                            }
                            firstStateRecord = firstStateRecord.b;
                        }
                    }
                    lv9Var2.a = 0;
                    lv9Var2.a(firstStateRecord);
                    lv9Var2 = lv9Var;
                }
            }
        }
        return i3 > 1;
    }

    public static final void q(jv9 jv9Var) {
        if (p(jv9Var)) {
            wj1 wj1Var = g;
            int i2 = wj1Var.b;
            int iIdentityHashCode = System.identityHashCode(jv9Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = wj1Var.b - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) wj1Var.c)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        pmb pmbVar = ((pmb[]) wj1Var.d)[i6];
                        if (jv9Var == (pmbVar != null ? pmbVar.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) wj1Var.c)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = wj1Var.b;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(wj1Var.b + 1);
                                        break;
                                    }
                                    if (((int[]) wj1Var.c)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    pmb pmbVar2 = ((pmb[]) wj1Var.d)[i6];
                                    if ((pmbVar2 != null ? pmbVar2.get() : null) == jv9Var) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                pmb pmbVar3 = ((pmb[]) wj1Var.d)[i8];
                                if ((pmbVar3 != null ? pmbVar3.get() : null) == jv9Var) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            pmb[] pmbVarArr = (pmb[]) wj1Var.d;
            int length = pmbVarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                pmb[] pmbVarArr2 = new pmb[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                lz.g(pmbVarArr, i12, pmbVarArr2, i10, i2);
                lz.i((pmb[]) wj1Var.d, 0, pmbVarArr2, i10, 6);
                lz.f(i12, i10, i2, (int[]) wj1Var.c, iArr);
                lz.h(i10, 6, (int[]) wj1Var.c, iArr);
                wj1Var.d = pmbVarArr2;
                wj1Var.c = iArr;
            } else {
                int i13 = i10 + 1;
                lz.g(pmbVarArr, i13, pmbVarArr, i10, i2);
                int[] iArr2 = (int[]) wj1Var.c;
                lz.f(i13, i10, i2, iArr2, iArr2);
            }
            ((pmb[]) wj1Var.d)[i10] = new pmb(jv9Var);
            ((int[]) wj1Var.c)[i10] = iIdentityHashCode;
            wj1Var.b++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final lv9 s(lv9 lv9Var, int i2, b bVar) {
        lv9 lv9Var2 = null;
        while (lv9Var != null) {
            int i3 = lv9Var.a;
            if (i3 != 0 && i3 <= i2 && !bVar.e(i3) && (lv9Var2 == null || lv9Var2.a < lv9Var.a)) {
                lv9Var2 = lv9Var;
            }
            lv9Var = lv9Var.b;
        }
        if (lv9Var2 != null) {
            return lv9Var2;
        }
        return null;
    }

    public static final lv9 t(lv9 lv9Var, jv9 jv9Var) {
        lv9 lv9VarS;
        wo9 wo9VarK = k();
        Function1 function1F = wo9VarK.f();
        if (function1F != null) {
            function1F.invoke(jv9Var);
        }
        lv9 lv9VarS2 = s(lv9Var, wo9VarK.d(), wo9VarK.e());
        if (lv9VarS2 != null) {
            return lv9VarS2;
        }
        synchronized (c) {
            wo9 wo9VarK2 = k();
            lv9 firstStateRecord = jv9Var.getFirstStateRecord();
            firstStateRecord.getClass();
            lv9VarS = s(firstStateRecord, wo9VarK2.d(), wo9VarK2.e());
            if (lv9VarS == null) {
                r();
                throw null;
            }
        }
        return lv9VarS;
    }

    public static final void u(int i2) {
        int i3;
        ao1 ao1Var = f;
        int i4 = ((int[]) ao1Var.e)[i2];
        ao1Var.c(i4, ao1Var.a - 1);
        ao1Var.a--;
        int[] iArr = (int[]) ao1Var.c;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            ao1Var.c(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = (int[]) ao1Var.c;
        int i8 = ao1Var.a >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < ao1Var.a && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                ao1Var.c(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                ao1Var.c(i10, i4);
                i4 = i10;
            }
        }
        ((int[]) ao1Var.e)[i2] = ao1Var.b;
        ao1Var.b = i2;
    }

    public static final Object v(wo9 wo9Var, Function1 function1) {
        Object objInvoke = function1.invoke(d.c(wo9Var.d()));
        synchronized (c) {
            int i2 = e;
            e = i2 + 1;
            b bVarC = d.c(wo9Var.d());
            d = bVarC;
            j.set(new a(i2, bVarC));
            wo9Var.c();
            d = d.i(i2);
            Unit unit = Unit.a;
        }
        return objInvoke;
    }

    public static final lv9 w(lv9 lv9Var, jv9 jv9Var, wo9 wo9Var) {
        lv9 lv9VarS;
        if (wo9Var.g()) {
            wo9Var.n(jv9Var);
        }
        int iD = wo9Var.d();
        lv9 lv9VarS2 = s(lv9Var, iD, wo9Var.e());
        if (lv9VarS2 == null) {
            r();
            throw null;
        }
        if (lv9VarS2.a == wo9Var.d()) {
            return lv9VarS2;
        }
        synchronized (c) {
            lv9VarS = s(jv9Var.getFirstStateRecord(), iD, wo9Var.e());
            if (lv9VarS == null) {
                r();
                throw null;
            }
            if (lv9VarS.a != iD) {
                lv9 lv9VarM = m(lv9VarS, jv9Var);
                lv9VarM.a(lv9VarS);
                lv9VarM.a = wo9Var.d();
                lv9VarS = lv9VarM;
            }
        }
        if (lv9VarS2.a != 1) {
            wo9Var.n(jv9Var);
        }
        return lv9VarS;
    }
}
