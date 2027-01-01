package kotlinx.coroutines.flow;

import defpackage.a01;
import defpackage.a3;
import defpackage.b3;
import defpackage.e94;
import defpackage.g54;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.lb0;
import defpackage.m55;
import defpackage.nz0;
import defpackage.px8;
import defpackage.ra2;
import defpackage.sj9;
import defpackage.tj9;
import defpackage.uj9;
import defpackage.wr6;
import defpackage.zz0;
import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class b0 extends a3 implements wr6, a01, g54 {
    public final int e;
    public final int f;
    public final BufferOverflow g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f3514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3515i;
    public long j;
    public int k;
    public int l;

    public b0(int i2, int i3, BufferOverflow bufferOverflow) {
        this.e = i2;
        this.f = i3;
        this.g = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (((kotlinx.coroutines.flow.g0) r9).a(r0) == r1) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object k(kotlinx.coroutines.flow.b0 r8, defpackage.ir3 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.b0.k(kotlinx.coroutines.flow.b0, ir3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.g54
    public final gr3 a(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return e94.u(this, coroutineContext, i2, bufferOverflow);
    }

    @Override // defpackage.a3
    public final b3 c() {
        uj9 uj9Var = new uj9();
        uj9Var.a = -1L;
        return uj9Var;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        return k(this, ir3Var, continuation);
    }

    @Override // defpackage.wr6
    public final void d() throws Throwable {
        b0 b0Var;
        synchronized (this) {
            try {
                b0Var = this;
                try {
                    b0Var.t(o() + ((long) this.k), this.j, o() + ((long) this.k), o() + ((long) this.k) + ((long) this.l));
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                b0Var = this;
            }
        }
    }

    @Override // defpackage.wr6
    public final boolean e(Object obj) {
        int i2;
        boolean z;
        Continuation[] continuationArrN = lb0.b;
        synchronized (this) {
            if (q(obj)) {
                continuationArrN = n(continuationArrN);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation continuation : continuationArrN) {
            if (continuation != null) {
                px8 px8Var = Result.Companion;
                continuation.resumeWith(Result.m806constructorimpl(Unit.a));
            }
        }
        return z;
    }

    @Override // defpackage.wr6, defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        b0 b0Var;
        Throwable th;
        Continuation[] continuationArrN;
        sj9 sj9Var;
        if (e(obj)) {
            return Unit.a;
        }
        int i2 = 1;
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        Continuation[] continuationArrN2 = lb0.b;
        synchronized (this) {
            try {
                if (q(obj)) {
                    try {
                        px8 px8Var = Result.Companion;
                        zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
                        continuationArrN = n(continuationArrN2);
                        sj9Var = null;
                        b0Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        b0Var = this;
                        throw th;
                    }
                } else {
                    try {
                        b0Var = this;
                        try {
                            sj9Var = new sj9(b0Var, o() + ((long) (this.k + this.l)), obj, zz0Var);
                            b0Var.m(sj9Var);
                            b0Var.l++;
                            if (b0Var.f == 0) {
                                continuationArrN2 = b0Var.n(continuationArrN2);
                            }
                            continuationArrN = continuationArrN2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        b0Var = this;
                        th = th4;
                        throw th;
                    }
                }
                if (sj9Var != null) {
                    zz0Var.z(new nz0(sj9Var, i2));
                }
                for (Continuation continuation2 : continuationArrN) {
                    if (continuation2 != null) {
                        px8 px8Var2 = Result.Companion;
                        continuation2.resumeWith(Result.m806constructorimpl(Unit.a));
                    }
                }
                Object objS = zz0Var.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
                return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
            } catch (Throwable th5) {
                th = th5;
                b0Var = this;
            }
        }
    }

    @Override // defpackage.a3
    public final b3[] f() {
        return new uj9[2];
    }

    public final Object i(uj9 uj9Var, Continuation continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        synchronized (this) {
            try {
                if (r(uj9Var) < 0) {
                    uj9Var.b = zz0Var;
                } else {
                    px8 px8Var = Result.Companion;
                    zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public final void j() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.f3514h;
            objArr.getClass();
            while (this.l > 0) {
                long jO = o();
                int i2 = this.k;
                int i3 = this.l;
                if (objArr[((int) ((jO + ((long) (i2 + i3))) - 1)) & (objArr.length - 1)] != e94.g) {
                    return;
                }
                this.l = i3 - 1;
                e94.h(objArr, o() + ((long) (this.k + this.l)), null);
            }
        }
    }

    public final void l() {
        b3[] b3VarArr;
        Object[] objArr = this.f3514h;
        objArr.getClass();
        e94.h(objArr, o(), null);
        this.k--;
        long jO = o() + 1;
        if (this.f3515i < jO) {
            this.f3515i = jO;
        }
        if (this.j < jO) {
            if (this.b != 0 && (b3VarArr = this.a) != null) {
                for (b3 b3Var : b3VarArr) {
                    if (b3Var != null) {
                        uj9 uj9Var = (uj9) b3Var;
                        long j = uj9Var.a;
                        if (j >= 0 && j < jO) {
                            uj9Var.a = jO;
                        }
                    }
                }
            }
            this.j = jO;
        }
    }

    public final void m(Object obj) {
        int i2 = this.k + this.l;
        Object[] objArrP = this.f3514h;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i2 >= objArrP.length) {
            objArrP = p(objArrP, i2, objArrP.length * 2);
        }
        e94.h(objArrP, o() + ((long) i2), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Continuation[] n(Continuation[] continuationArr) {
        b3[] b3VarArr;
        uj9 uj9Var;
        zz0 zz0Var;
        int length = continuationArr.length;
        if (this.b != 0 && (b3VarArr = this.a) != null) {
            int length2 = b3VarArr.length;
            int i2 = 0;
            while (i2 < length2) {
                b3 b3Var = b3VarArr[i2];
                if (b3Var == null || (zz0Var = (uj9Var = (uj9) b3Var).b) == null || r(uj9Var) < 0) {
                    continuationArr = continuationArr;
                } else {
                    if (length >= continuationArr.length) {
                        continuationArr = continuationArr;
                        continuationArr = continuationArr;
                        continuationArr = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                    }
                    continuationArr = continuationArr;
                    continuationArr = continuationArr;
                    ((Continuation[]) continuationArr)[length] = zz0Var;
                    uj9Var.b = null;
                    length++;
                }
                i2++;
                continuationArr = continuationArr;
            }
            continuationArr = continuationArr;
        }
        return (Continuation[]) continuationArr;
    }

    public final long o() {
        return Math.min(this.j, this.f3515i);
    }

    public final Object[] p(Object[] objArr, int i2, int i3) {
        if (i3 <= 0) {
            j2b.h("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i3];
        this.f3514h = objArr2;
        if (objArr != null) {
            long jO = o();
            for (int i4 = 0; i4 < i2; i4++) {
                long j = ((long) i4) + jO;
                e94.h(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    public final boolean q(Object obj) {
        int i2;
        long jO;
        long j;
        int i3 = this.b;
        int i4 = this.e;
        if (i3 != 0) {
            int i5 = this.k;
            int i6 = this.f;
            if (i5 < i6 || this.j > this.f3515i) {
                m(obj);
                i2 = this.k + 1;
                this.k = i2;
                if (i2 > i6) {
                    l();
                }
                jO = o() + ((long) this.k);
                j = this.f3515i;
                if (((int) (jO - j)) > i4) {
                    t(1 + j, this.j, o() + ((long) this.k), o() + ((long) this.k) + ((long) this.l));
                }
            } else {
                int i7 = tj9.$EnumSwitchMapping$0[this.g.ordinal()];
                if (i7 == 1) {
                    return false;
                }
                if (i7 != 2) {
                    if (i7 != 3) {
                        l2c.g();
                        return false;
                    }
                    m(obj);
                    i2 = this.k + 1;
                    this.k = i2;
                    if (i2 > i6) {
                        l();
                    }
                    jO = o() + ((long) this.k);
                    j = this.f3515i;
                    if (((int) (jO - j)) > i4) {
                        t(1 + j, this.j, o() + ((long) this.k), o() + ((long) this.k) + ((long) this.l));
                    }
                }
            }
        } else if (i4 != 0) {
            m(obj);
            int i8 = this.k + 1;
            this.k = i8;
            if (i8 > i4) {
                l();
            }
            this.j = o() + ((long) this.k);
            return true;
        }
        return true;
    }

    public final long r(uj9 uj9Var) {
        long j = uj9Var.a;
        if (j >= o() + ((long) this.k) && (this.f > 0 || j > o() || this.l == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object s(uj9 uj9Var) {
        Object obj;
        Continuation[] continuationArrU = lb0.b;
        synchronized (this) {
            try {
                long jR = r(uj9Var);
                if (jR < 0) {
                    obj = e94.g;
                } else {
                    long j = uj9Var.a;
                    Object[] objArr = this.f3514h;
                    objArr.getClass();
                    Object obj2 = objArr[((int) jR) & (objArr.length - 1)];
                    if (obj2 instanceof sj9) {
                        obj2 = ((sj9) obj2).c;
                    }
                    uj9Var.a = jR + 1;
                    Object obj3 = obj2;
                    continuationArrU = u(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrU) {
            if (continuation != null) {
                px8 px8Var = Result.Companion;
                continuation.resumeWith(Result.m806constructorimpl(Unit.a));
            }
        }
        return obj;
    }

    public final void t(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f3514h;
            objArr.getClass();
            e94.h(objArr, jO, null);
        }
        this.f3515i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
    }

    public final Continuation[] u(long j) {
        long j2;
        Continuation[] continuationArr;
        Continuation[] continuationArr2;
        b3[] b3VarArr;
        ra2 ra2Var = e94.g;
        Continuation[] continuationArr3 = lb0.b;
        if (j <= this.j) {
            long jO = o();
            long j3 = ((long) this.k) + jO;
            int i2 = this.f;
            if (i2 == 0 && this.l > 0) {
                j3++;
            }
            int i3 = 0;
            if (this.b != 0 && (b3VarArr = this.a) != null) {
                for (b3 b3Var : b3VarArr) {
                    if (b3Var != null) {
                        long j4 = ((uj9) b3Var).a;
                        if (j4 >= 0 && j4 < j3) {
                            j3 = j4;
                        }
                    }
                }
            }
            if (j3 > this.j) {
                long jO2 = o() + ((long) this.k);
                int i4 = this.b;
                int iMin = this.l;
                if (i4 > 0) {
                    iMin = Math.min(iMin, i2 - ((int) (jO2 - j3)));
                }
                long j5 = ((long) this.l) + jO2;
                if (iMin > 0) {
                    Object[] objArr = this.f3514h;
                    objArr.getClass();
                    Continuation[] continuationArr4 = new Continuation[iMin];
                    long j6 = jO2;
                    while (true) {
                        if (jO2 >= j5) {
                            continuationArr2 = continuationArr4;
                            j2 = j3;
                            break;
                        }
                        continuationArr2 = continuationArr4;
                        Object obj = objArr[((int) jO2) & (objArr.length - 1)];
                        if (obj != ra2Var) {
                            obj.getClass();
                            sj9 sj9Var = (sj9) obj;
                            j2 = j3;
                            int i5 = i3 + 1;
                            continuationArr2[i3] = sj9Var.d;
                            e94.h(objArr, jO2, ra2Var);
                            e94.h(objArr, j6, sj9Var.c);
                            j6++;
                            if (i5 >= iMin) {
                                break;
                            }
                            i3 = i5;
                        } else {
                            j2 = j3;
                        }
                        jO2++;
                        continuationArr4 = continuationArr2;
                        j3 = j2;
                    }
                    jO2 = j6;
                    continuationArr = continuationArr2;
                } else {
                    j2 = j3;
                    continuationArr = continuationArr3;
                }
                int i6 = (int) (jO2 - jO);
                long j7 = this.b == 0 ? jO2 : j2;
                long jMax = Math.max(this.f3515i, jO2 - ((long) Math.min(this.e, i6)));
                if (i2 == 0 && jMax < j5) {
                    Object[] objArr2 = this.f3514h;
                    objArr2.getClass();
                    if (Intrinsics.b(objArr2[((int) jMax) & (objArr2.length - 1)], ra2Var)) {
                        jO2++;
                        jMax++;
                    }
                }
                t(jMax, j7, jO2, j5);
                j();
                return continuationArr.length == 0 ? continuationArr : n(continuationArr);
            }
        }
        return continuationArr3;
    }
}
