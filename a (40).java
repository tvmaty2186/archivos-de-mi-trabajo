package kotlinx.coroutines.channels;

import defpackage.abc;
import defpackage.ca9;
import defpackage.cd1;
import defpackage.cy5;
import defpackage.dv9;
import defpackage.elb;
import defpackage.et0;
import defpackage.ez9;
import defpackage.flb;
import defpackage.ft0;
import defpackage.gha;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m41;
import defpackage.m55;
import defpackage.nm1;
import defpackage.o52;
import defpackage.pa9;
import defpackage.px8;
import defpackage.r41;
import defpackage.ra2;
import defpackage.s41;
import defpackage.sn8;
import defpackage.t41;
import defpackage.tt9;
import defpackage.u41;
import defpackage.v10;
import defpackage.xla;
import defpackage.xz0;
import defpackage.yz0;
import defpackage.zg0;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class a implements m41 {
    public static final /* synthetic */ AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(a.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(a.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(a.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3513i;
    public static final /* synthetic */ AtomicReferenceFieldUpdater j;
    public static final /* synthetic */ long k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long o;
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = cy5.a;
        o = unsafe.objectFieldOffset(a.class.getDeclaredField("sendSegment$volatile"));
        g = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "receiveSegment$volatile");
        n = unsafe.objectFieldOffset(a.class.getDeclaredField("receiveSegment$volatile"));
        f3512h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "bufferEndSegment$volatile");
        l = unsafe.objectFieldOffset(a.class.getDeclaredField("bufferEndSegment$volatile"));
        f3513i = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_closeCause$volatile");
        k = unsafe.objectFieldOffset(a.class.getDeclaredField("_closeCause$volatile"));
        j = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "closeHandler$volatile");
        m = unsafe.objectFieldOffset(a.class.getDeclaredField("closeHandler$volatile"));
    }

    public a(int i2) {
        this.a = i2;
        if (i2 < 0) {
            gha.i(ij6.k(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        u41 u41Var = ft0.a;
        this.bufferEnd$volatile = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = d.get(this);
        u41 u41Var2 = new u41(0L, null, this, 3);
        this.sendSegment$volatile = u41Var2;
        this.receiveSegment$volatile = u41Var2;
        if (E()) {
            u41Var2 = ft0.a;
            u41Var2.getClass();
        }
        this.bufferEndSegment$volatile = u41Var2;
        this._closeCause$volatile = ft0.s;
    }

    public static void A(a aVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        if ((atomicLongFieldUpdater.addAndGet(aVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(aVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static Object H(a aVar, ContinuationImpl continuationImpl) throws Throwable {
        u41 u41Var;
        Throwable th;
        u41 u41Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        atomicReferenceFieldUpdater.getClass();
        v10.v(aVar);
        u41 u41Var3 = (u41) cy5.a.getObjectVolatile(aVar, n);
        while (!aVar.t()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(aVar);
            long j2 = ft0.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (u41Var3.e != j3) {
                u41 u41VarQ = aVar.q(j3, u41Var3);
                if (u41VarQ == null) {
                    continue;
                } else {
                    u41Var = u41VarQ;
                }
            } else {
                u41Var = u41Var3;
            }
            a aVar2 = aVar;
            Object objP = aVar2.P(u41Var, i2, andIncrement, null);
            ra2 ra2Var = ft0.m;
            if (objP == ra2Var) {
                j2b.h("unexpected");
                return null;
            }
            ra2 ra2Var2 = ft0.o;
            if (objP == ra2Var2) {
                if (andIncrement < aVar2.y()) {
                    u41Var.b();
                }
                aVar = aVar2;
                u41Var3 = u41Var;
            } else {
                if (objP != ft0.n) {
                    u41Var.b();
                    return objP;
                }
                zz0 zz0VarZ = abc.z(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
                try {
                    Object objP2 = aVar2.P(u41Var, i2, andIncrement, zz0VarZ);
                    if (objP2 != ra2Var) {
                        if (objP2 == ra2Var2) {
                            if (andIncrement < aVar2.y()) {
                                u41Var.b();
                            }
                            u41 u41Var4 = (u41) atomicReferenceFieldUpdater.get(aVar2);
                            while (true) {
                                if (aVar2.t()) {
                                    px8 px8Var = Result.Companion;
                                    zz0VarZ.resumeWith(Result.m806constructorimpl(new Result.Failure(aVar2.u())));
                                    break;
                                }
                                zz0 zz0Var = zz0VarZ;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(aVar2);
                                    long j4 = ft0.b;
                                    long j5 = andIncrement2 / j4;
                                    int i3 = (int) (andIncrement2 % j4);
                                    if (u41Var4.e != j5) {
                                        try {
                                            u41 u41VarQ2 = aVar2.q(j5, u41Var4);
                                            if (u41VarQ2 == null) {
                                                zz0VarZ = zz0Var;
                                            } else {
                                                u41Var2 = u41VarQ2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            zz0VarZ = zz0Var;
                                            zz0VarZ.D();
                                            throw th;
                                        }
                                    } else {
                                        u41Var2 = u41Var4;
                                    }
                                    a aVar3 = aVar2;
                                    objP2 = aVar3.P(u41Var2, i3, andIncrement2, zz0Var);
                                    aVar2 = aVar3;
                                    u41 u41Var5 = u41Var2;
                                    zz0VarZ = zz0Var;
                                    if (objP2 == ft0.m) {
                                        zz0VarZ.c(u41Var5, i3);
                                        break;
                                    }
                                    if (objP2 == ft0.o) {
                                        if (andIncrement2 < aVar2.y()) {
                                            u41Var5.b();
                                        }
                                        u41Var4 = u41Var5;
                                    } else {
                                        if (objP2 == ft0.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        u41Var5.b();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    zz0VarZ = zz0Var;
                                    th = th;
                                    zz0VarZ.D();
                                    throw th;
                                }
                            }
                        } else {
                            u41Var.b();
                        }
                        zz0VarZ.w(objP2, null);
                        break;
                    }
                    zz0VarZ.c(u41Var, i2);
                    Object objS = zz0VarZ.s();
                    if (objS == m55.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuationImpl);
                    }
                    return objS;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thU = aVar.u();
        int i4 = tt9.a;
        throw thU;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object I(a aVar, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        u41 u41Var;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i2 = bufferedChannel$receiveCatching$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(aVar, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(aVar, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bufferedChannel$receiveCatching$2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.b.b(obj);
                return ((t41) obj).a;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        g.getClass();
        v10.v(aVar);
        u41 u41Var2 = (u41) cy5.a.getObjectVolatile(aVar, n);
        while (!aVar.t()) {
            long andIncrement = c.getAndIncrement(aVar);
            long j2 = ft0.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (u41Var2.e != j3) {
                u41 u41VarQ = aVar.q(j3, u41Var2);
                if (u41VarQ == null) {
                    continue;
                } else {
                    u41Var = u41VarQ;
                }
            } else {
                u41Var = u41Var2;
            }
            a aVar2 = aVar;
            Object objP = aVar2.P(u41Var, i4, andIncrement, null);
            if (objP == ft0.m) {
                j2b.h("unexpected");
                return null;
            }
            if (objP != ft0.o) {
                if (objP != ft0.n) {
                    u41Var.b();
                    return objP;
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objJ = aVar2.J(u41Var, i4, andIncrement, bufferedChannel$receiveCatching$2);
                return objJ == coroutine_suspended ? coroutine_suspended : objJ;
            }
            if (andIncrement < aVar2.y()) {
                u41Var.b();
            }
            aVar = aVar2;
            u41Var2 = u41Var;
        }
        return new r41(aVar.s());
    }

    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x0181 A[RETURN] */
    public static Object L(a aVar, Object obj, Continuation continuation) {
        Unit unit;
        Object objS;
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        atomicReferenceFieldUpdater.getClass();
        u41 u41Var = (u41) cy5.a.getObjectVolatile(aVar, o);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(aVar);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zC = aVar.C(andIncrement, false);
            int i2 = ft0.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (u41Var.e != j4) {
                u41 u41VarR = aVar.r(j4, u41Var);
                if (u41VarR != null) {
                    u41Var = u41VarR;
                } else if (zC) {
                    Object objG = aVar.G(obj, continuation);
                    if (objG != m55.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objG;
                }
            }
            int iB = b(aVar, u41Var, i3, obj, j2, null, zC);
            if (iB == 0) {
                u41Var.b();
                break;
            }
            if (iB != 1) {
                if (iB == 2) {
                    if (!zC) {
                        break;
                    }
                    u41Var.l();
                    Object objG2 = aVar.G(obj, continuation);
                    if (objG2 != m55.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objG2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c;
                if (iB == 3) {
                    zz0 zz0VarZ = abc.z(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
                    try {
                        int iB2 = b(aVar, u41Var, i3, obj, j2, zz0VarZ, false);
                        if (iB2 == 0) {
                            u41Var.b();
                            px8 px8Var = Result.Companion;
                            unit = Unit.a;
                        } else {
                            if (iB2 != 1) {
                                if (iB2 != 2) {
                                    if (iB2 != 4) {
                                        String str = "unexpected";
                                        if (iB2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        u41Var.b();
                                        u41 u41Var2 = (u41) atomicReferenceFieldUpdater.get(aVar);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(aVar);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zC2 = aVar.C(andIncrement2, false);
                                            int i4 = ft0.b;
                                            str = str;
                                            long j6 = i4;
                                            long j7 = j5 / j6;
                                            int i5 = (int) (j5 % j6);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (u41Var2.e != j7) {
                                                u41 u41VarR2 = aVar.r(j7, u41Var2);
                                                if (u41VarR2 != null) {
                                                    u41Var2 = u41VarR2;
                                                } else if (zC2) {
                                                    a(aVar, obj, zz0VarZ);
                                                    break;
                                                }
                                            }
                                            obj2 = obj;
                                            int iB3 = b(aVar, u41Var2, i5, obj2, j5, zz0VarZ, zC2);
                                            if (iB3 == 0) {
                                                u41Var2.b();
                                                px8 px8Var2 = Result.Companion;
                                                unit = Unit.a;
                                            } else if (iB3 == 1) {
                                                px8 px8Var3 = Result.Companion;
                                                unit = Unit.a;
                                            } else if (iB3 == 2) {
                                                if (!zC2) {
                                                    zz0VarZ.c(u41Var2, i5 + i4);
                                                    break;
                                                }
                                                u41Var2.l();
                                            } else {
                                                if (iB3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iB3 != 4) {
                                                    if (iB3 == 5) {
                                                        u41Var2.b();
                                                    }
                                                } else if (j5 < atomicLongFieldUpdater2.get(aVar)) {
                                                    u41Var2.b();
                                                }
                                            }
                                        }
                                    } else {
                                        obj2 = obj;
                                        if (j2 < atomicLongFieldUpdater2.get(aVar)) {
                                            u41Var.b();
                                        }
                                    }
                                    a(aVar, obj2, zz0VarZ);
                                    break;
                                } else {
                                    zz0VarZ.c(u41Var, i3 + i2);
                                }
                                objS = zz0VarZ.s();
                                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                                    DebugProbesKt.probeCoroutineSuspended(continuation);
                                }
                                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                                    objS = Unit.a;
                                }
                                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                                    break;
                                }
                                return objS;
                            }
                            px8 px8Var4 = Result.Companion;
                            unit = Unit.a;
                        }
                        zz0VarZ.resumeWith(Result.m806constructorimpl(unit));
                        objS = zz0VarZ.s();
                        if (objS == m55.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuation);
                        }
                        if (objS != m55.getCOROUTINE_SUSPENDED()) {
                            objS = Unit.a;
                        }
                        if (objS == m55.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        return objS;
                    } catch (Throwable th) {
                        zz0VarZ.D();
                        throw th;
                    }
                }
                if (iB == 4) {
                    if (j2 < atomicLongFieldUpdater2.get(aVar)) {
                        u41Var.b();
                    }
                    Object objG3 = aVar.G(obj, continuation);
                    if (objG3 != m55.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objG3;
                }
                if (iB == 5) {
                    u41Var.b();
                }
            } else {
                break;
            }
        }
        return Unit.a;
    }

    public static final void a(a aVar, Object obj, zz0 zz0Var) {
        Throwable thW = aVar.w();
        px8 px8Var = Result.Companion;
        zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(thW)));
    }

    public static final int b(a aVar, u41 u41Var, int i2, Object obj, long j2, Object obj2, boolean z) {
        u41Var.q(i2, obj);
        if (z) {
            return aVar.Q(u41Var, i2, obj, j2, obj2, z);
        }
        Object objO = u41Var.o(i2);
        if (objO == null) {
            if (aVar.c(j2)) {
                if (u41Var.n(i2, null, ft0.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (u41Var.n(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objO instanceof elb) {
            u41Var.q(i2, null);
            if (aVar.M(objO, obj)) {
                u41Var.r(i2, ft0.f2797i);
                return 0;
            }
            ra2 ra2Var = ft0.k;
            if (u41Var.f4257h.getAndSet((i2 * 2) + 1, ra2Var) == ra2Var) {
                return 5;
            }
            u41Var.p(i2, true);
            return 5;
        }
        return aVar.Q(u41Var, i2, obj, j2, obj2, z);
    }

    public final void B() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        do {
            atomicReferenceFieldUpdater = j;
            atomicReferenceFieldUpdater.getClass();
            objectVolatile = cy5.a.getObjectVolatile(this, m);
        } while (!v10.A(atomicReferenceFieldUpdater, this, objectVolatile, objectVolatile == null ? ft0.q : ft0.r));
        if (objectVolatile == null) {
            return;
        }
        xla.e(1, objectVolatile);
        ((Function1) objectVolatile).invoke(s());
    }

    public final boolean C(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                k(j2 & 1152921504606846975L);
                if (!z || !z()) {
                }
            } else {
                if (i2 != 3) {
                    zg0.u(dv9.h("unexpected close status: ", i2));
                    return false;
                }
                u41 u41VarK = k(j2 & 1152921504606846975L);
                Object objF = null;
                loop0: do {
                    int i3 = ft0.b - 1;
                    while (true) {
                        if (-1 < i3) {
                            long j3 = (u41VarK.e * ((long) ft0.b)) + ((long) i3);
                            while (true) {
                                Object objO = u41VarK.o(i3);
                                if (objO == ft0.f2797i) {
                                    break loop0;
                                }
                                ra2 ra2Var = ft0.d;
                                AtomicLongFieldUpdater atomicLongFieldUpdater = c;
                                if (objO != ra2Var) {
                                    if (objO != ft0.e && objO != null) {
                                        if (!(objO instanceof elb) && !(objO instanceof flb)) {
                                            ra2 ra2Var2 = ft0.g;
                                            if (objO == ra2Var2 || objO == ft0.f) {
                                                break loop0;
                                            }
                                            if (objO != ra2Var2) {
                                                break;
                                            }
                                        } else {
                                            if (j3 < atomicLongFieldUpdater.get(this)) {
                                                break loop0;
                                            }
                                            elb elbVar = objO instanceof flb ? ((flb) objO).a : (elb) objO;
                                            if (u41VarK.n(i3, objO, ft0.l)) {
                                                objF = ki1.F(objF, elbVar);
                                                u41VarK.q(i3, null);
                                                u41VarK.l();
                                                break;
                                            }
                                        }
                                    } else {
                                        if (u41VarK.n(i3, objO, ft0.l)) {
                                            u41VarK.l();
                                            break;
                                        }
                                    }
                                } else {
                                    if (j3 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    if (u41VarK.n(i3, objO, ft0.l)) {
                                        u41VarK.q(i3, null);
                                        u41VarK.l();
                                        break;
                                    }
                                }
                            }
                            i3--;
                        }
                    }
                    u41VarK = (u41) u41VarK.f();
                } while (u41VarK != null);
                if (objF != null) {
                    if (objF instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objF;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            K((elb) arrayList.get(size), false);
                        }
                    } else {
                        K((elb) objF, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public boolean D() {
        return false;
    }

    public final boolean E() {
        long j2 = d.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void F(long j2, u41 u41Var) {
        u41 u41Var2;
        u41 u41Var3;
        while (u41Var.e < j2 && (u41Var3 = (u41) u41Var.d()) != null) {
            u41Var = u41Var3;
        }
        while (true) {
            if (!u41Var.g() || (u41Var2 = (u41) u41Var.d()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3512h;
                    atomicReferenceFieldUpdater.getClass();
                    ca9 ca9Var = (ca9) cy5.a.getObjectVolatile(this, l);
                    if (ca9Var.e >= u41Var.e) {
                        return;
                    }
                    if (!u41Var.m()) {
                        break;
                    }
                    if (v10.y(atomicReferenceFieldUpdater, this, ca9Var, u41Var)) {
                        if (ca9Var.i()) {
                            ca9Var.h();
                            return;
                        }
                        return;
                    } else if (u41Var.i()) {
                        u41Var.h();
                    }
                }
            } else {
                u41Var = u41Var2;
            }
        }
    }

    public final Object G(Object obj, Continuation continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        Throwable thW = w();
        px8 px8Var = Result.Companion;
        zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(thW)));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(u41 u41Var, int i2, long j2, ContinuationImpl continuationImpl) {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        t41 t41Var;
        u41 u41Var2;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i3 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objS = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i4 == 0) {
            kotlin.b.b(objS);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = u41Var;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            zz0 zz0VarZ = abc.z(IntrinsicsKt__IntrinsicsJvmKt.intercepted(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                sn8 sn8Var = new sn8(zz0VarZ);
                Object objP = P(u41Var, i2, j2, sn8Var);
                if (objP != ft0.m) {
                    if (objP == ft0.o) {
                        if (j2 < y()) {
                            u41Var.b();
                        }
                        u41 u41Var3 = (u41) g.get(this);
                        while (true) {
                            if (t()) {
                                px8 px8Var = Result.Companion;
                                zz0VarZ.resumeWith(Result.m806constructorimpl(new t41(new r41(s()))));
                                break;
                            }
                            long andIncrement = c.getAndIncrement(this);
                            long j3 = ft0.b;
                            long j4 = andIncrement / j3;
                            int i5 = (int) (andIncrement % j3);
                            if (u41Var3.e != j4) {
                                u41 u41VarQ = q(j4, u41Var3);
                                if (u41VarQ != null) {
                                    u41Var2 = u41VarQ;
                                }
                            } else {
                                u41Var2 = u41Var3;
                            }
                            Object objP2 = P(u41Var2, i5, andIncrement, sn8Var);
                            u41 u41Var4 = u41Var2;
                            if (objP2 == ft0.m) {
                                sn8Var.c(u41Var4, i5);
                                break;
                            }
                            if (objP2 == ft0.o) {
                                if (andIncrement < y()) {
                                    u41Var4.b();
                                }
                                u41Var3 = u41Var4;
                            } else {
                                if (objP2 == ft0.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                u41Var4.b();
                                t41Var = new t41(objP2);
                            }
                        }
                    } else {
                        u41Var.b();
                        t41Var = new t41(objP);
                    }
                    zz0VarZ.w(t41Var, null);
                    break;
                }
                sn8Var.c(u41Var, i2);
                objS = zz0VarZ.s();
                if (objS == m55.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1);
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th) {
                zz0VarZ.D();
                throw th;
            }
        } else {
            if (i4 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((t41) objS).a;
    }

    public final void K(elb elbVar, boolean z) {
        if (elbVar instanceof xz0) {
            Continuation continuation = (Continuation) elbVar;
            px8 px8Var = Result.Companion;
            continuation.resumeWith(Result.m806constructorimpl(new Result.Failure(z ? u() : w())));
            return;
        }
        if (elbVar instanceof sn8) {
            zz0 zz0Var = ((sn8) elbVar).a;
            px8 px8Var2 = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(new t41(new r41(s()))));
            return;
        }
        if (!(elbVar instanceof et0)) {
            if (elbVar instanceof pa9) {
                ((kotlinx.coroutines.selects.a) ((pa9) elbVar)).i(this, ft0.l);
                return;
            } else {
                o52.g(elbVar, "Unexpected waiter: ");
                return;
            }
        }
        et0 et0Var = (et0) elbVar;
        zz0 zz0Var2 = et0Var.b;
        zz0Var2.getClass();
        et0Var.b = null;
        et0Var.a = ft0.l;
        Throwable thS = et0Var.c.s();
        if (thS == null) {
            px8 px8Var3 = Result.Companion;
            zz0Var2.resumeWith(Result.m806constructorimpl(Boolean.FALSE));
        } else {
            px8 px8Var4 = Result.Companion;
            zz0Var2.resumeWith(Result.m806constructorimpl(new Result.Failure(thS)));
        }
    }

    public final boolean M(Object obj, Object obj2) {
        if (obj instanceof pa9) {
            return ((kotlinx.coroutines.selects.a) ((pa9) obj)).i(this, obj2);
        }
        if (obj instanceof sn8) {
            return ft0.a(((sn8) obj).a, new t41(obj2), null);
        }
        if (!(obj instanceof et0)) {
            if (obj instanceof xz0) {
                return ft0.a((xz0) obj, obj2, null);
            }
            o52.g(obj, "Unexpected receiver type: ");
            return false;
        }
        et0 et0Var = (et0) obj;
        zz0 zz0Var = et0Var.b;
        zz0Var.getClass();
        et0Var.b = null;
        et0Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        et0Var.c.getClass();
        return ft0.a(zz0Var, bool, null);
    }

    public final boolean N(Object obj, u41 u41Var, int i2) {
        if (obj instanceof xz0) {
            return ft0.a((xz0) obj, Unit.a, null);
        }
        if (!(obj instanceof pa9)) {
            o52.g(obj, "Unexpected waiter: ");
            return false;
        }
        TrySelectDetailedResult trySelectDetailedResultJ = ((kotlinx.coroutines.selects.a) obj).j(this, Unit.a);
        if (trySelectDetailedResultJ == TrySelectDetailedResult.REREGISTER) {
            u41Var.q(i2, null);
        }
        return trySelectDetailedResultJ == TrySelectDetailedResult.SUCCESSFUL;
    }

    public final Object O(Object obj) {
        u41 u41VarR;
        Object obj2 = ft0.d;
        f.getClass();
        u41 u41Var = (u41) cy5.a.getObjectVolatile(this, o);
        while (true) {
            long andIncrement = b.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zC = this.C(andIncrement, false);
            int i2 = ft0.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (u41Var.e != j4) {
                u41VarR = this.r(j4, u41Var);
                if (u41VarR == null) {
                    if (zC) {
                        return new r41(this.w());
                    }
                }
            } else {
                u41VarR = u41Var;
            }
            Object obj3 = obj;
            int iB = b(this, u41VarR, i3, obj3, j2, obj2, zC);
            a aVar = this;
            u41Var = u41VarR;
            if (iB == 0) {
                u41Var.b();
                return Unit.a;
            }
            if (iB == 1) {
                return Unit.a;
            }
            if (iB == 2) {
                if (zC) {
                    u41Var.l();
                    return new r41(aVar.w());
                }
                elb elbVar = obj2 instanceof elb ? (elb) obj2 : null;
                if (elbVar != null) {
                    elbVar.c(u41Var, i3 + i2);
                }
                aVar.m((u41Var.e * j3) + ((long) i3));
                return Unit.a;
            }
            if (iB == 3) {
                j2b.h("unexpected");
                return null;
            }
            if (iB == 4) {
                if (j2 < c.get(aVar)) {
                    u41Var.b();
                }
                return new r41(aVar.w());
            }
            if (iB == 5) {
                u41Var.b();
            }
            this = aVar;
            obj = obj3;
        }
    }

    public final Object P(u41 u41Var, int i2, long j2, Object obj) {
        Object objO = u41Var.o(i2);
        AtomicReferenceArray atomicReferenceArray = u41Var.f4257h;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b;
        if (objO == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return ft0.n;
                }
                if (u41Var.n(i2, objO, obj)) {
                    n();
                    return ft0.m;
                }
            }
        } else if (objO == ft0.d && u41Var.n(i2, objO, ft0.f2797i)) {
            n();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            u41Var.q(i2, null);
            return obj2;
        }
        while (true) {
            Object objO2 = u41Var.o(i2);
            if (objO2 == null || objO2 == ft0.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (u41Var.n(i2, objO2, ft0.f2796h)) {
                        n();
                        return ft0.o;
                    }
                } else {
                    if (obj == null) {
                        return ft0.n;
                    }
                    if (u41Var.n(i2, objO2, obj)) {
                        n();
                        return ft0.m;
                    }
                }
            } else if (objO2 != ft0.d) {
                ra2 ra2Var = ft0.j;
                if (objO2 == ra2Var) {
                    return ft0.o;
                }
                if (objO2 == ft0.f2796h) {
                    return ft0.o;
                }
                if (objO2 == ft0.l) {
                    n();
                    return ft0.o;
                }
                if (objO2 != ft0.g && u41Var.n(i2, objO2, ft0.f)) {
                    boolean z = objO2 instanceof flb;
                    if (z) {
                        objO2 = ((flb) objO2).a;
                    }
                    if (N(objO2, u41Var, i2)) {
                        u41Var.r(i2, ft0.f2797i);
                        n();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        u41Var.q(i2, null);
                        return obj3;
                    }
                    u41Var.r(i2, ra2Var);
                    u41Var.l();
                    if (z) {
                        n();
                    }
                    return ft0.o;
                }
            } else if (u41Var.n(i2, objO2, ft0.f2797i)) {
                n();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                u41Var.q(i2, null);
                return obj4;
            }
        }
    }

    public final int Q(u41 u41Var, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objO = u41Var.o(i2);
            if (objO == null) {
                if (!c(j2) || z) {
                    if (z) {
                        if (u41Var.n(i2, null, ft0.j)) {
                            u41Var.l();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (u41Var.n(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (u41Var.n(i2, null, ft0.d)) {
                    break;
                }
            } else {
                if (objO != ft0.e) {
                    ra2 ra2Var = ft0.k;
                    if (objO == ra2Var) {
                        u41Var.q(i2, null);
                        return 5;
                    }
                    if (objO == ft0.f2796h) {
                        u41Var.q(i2, null);
                        return 5;
                    }
                    if (objO == ft0.l) {
                        u41Var.q(i2, null);
                        g();
                        return 4;
                    }
                    u41Var.q(i2, null);
                    if (objO instanceof flb) {
                        objO = ((flb) objO).a;
                    }
                    if (M(objO, obj)) {
                        u41Var.r(i2, ft0.f2797i);
                        return 0;
                    }
                    if (u41Var.f4257h.getAndSet((i2 * 2) + 1, ra2Var) != ra2Var) {
                        u41Var.p(i2, true);
                    }
                    return 5;
                }
                if (u41Var.n(i2, objO, ft0.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void R(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        a aVar = this;
        if (aVar.E()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = d;
            if (atomicLongFieldUpdater.get(aVar) > j2) {
                break;
            } else {
                aVar = this;
            }
        }
        int i2 = ft0.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = e;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(aVar);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(aVar)) && j3 == atomicLongFieldUpdater.get(aVar)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(aVar);
                    if (atomicLongFieldUpdater2.compareAndSet(aVar, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        aVar = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(aVar);
                    long j6 = atomicLongFieldUpdater2.get(aVar);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(aVar)) {
                        break;
                    }
                    if (z) {
                        aVar = this;
                    } else {
                        aVar = this;
                        atomicLongFieldUpdater2.compareAndSet(aVar, j6, 4611686018427387904L + j7);
                    }
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(aVar);
                    if (atomicLongFieldUpdater2.compareAndSet(aVar, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        aVar = this;
                    }
                }
            }
        }
    }

    public final boolean c(long j2) {
        return j2 < d.get(this) || j2 < c.get(this) + ((long) this.a);
    }

    public final u41 d() {
        f3512h.getClass();
        Unsafe unsafe = cy5.a;
        Object objectVolatile = unsafe.getObjectVolatile(this, l);
        f.getClass();
        u41 u41Var = (u41) unsafe.getObjectVolatile(this, o);
        if (u41Var.e > ((u41) objectVolatile).e) {
            objectVolatile = u41Var;
        }
        g.getClass();
        u41 u41Var2 = (u41) unsafe.getObjectVolatile(this, n);
        if (u41Var2.e > ((u41) objectVolatile).e) {
            objectVolatile = u41Var2;
        }
        nm1 nm1Var = (nm1) objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = nm1.a;
            Object objE = nm1Var.e();
            if (objE == l8c.b) {
                break;
            }
            nm1 nm1Var2 = (nm1) objE;
            if (nm1Var2 != null) {
                nm1Var = nm1Var2;
            } else if (yz0.A(nm1.a, nm1Var)) {
                break;
            }
        }
        return (u41) nm1Var;
    }

    @Override // defpackage.fb9
    public final void e(Function1 function1) {
        ra2 ra2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        if (v10.D(atomicReferenceFieldUpdater, this, function1)) {
            return;
        }
        do {
            Object objectVolatile = cy5.a.getObjectVolatile(this, m);
            ra2Var = ft0.q;
            if (objectVolatile != ra2Var) {
                if (objectVolatile == ft0.r) {
                    j2b.h("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    o52.g(objectVolatile, "Another handler is already registered: ");
                    return;
                }
            }
        } while (!v10.B(atomicReferenceFieldUpdater, this, ra2Var, ft0.r));
        function1.invoke(s());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0070, please report this as an issue */
    @Override // defpackage.fb9
    public Object f(Object obj) {
        int iB;
        elb elbVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j3 = 1152921504606846975L;
        boolean z2 = C(j2, false) ? false : !c(j2 & 1152921504606846975L);
        s41 s41Var = t41.b;
        if (z2) {
            return s41Var;
        }
        Object obj2 = ft0.j;
        f.getClass();
        u41 u41Var = (u41) cy5.a.getObjectVolatile(this, o);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & j3;
            boolean zC = C(andIncrement, z);
            int i2 = ft0.b;
            long j5 = i2;
            long j6 = j4 / j5;
            int i3 = (int) (j4 % j5);
            if (u41Var.e == j6) {
                iB = b(this, u41Var, i3, obj, j4, obj2, zC);
                if (iB != 0) {
                    u41Var.b();
                    return Unit.a;
                }
                if (iB != 1) {
                    return Unit.a;
                }
                if (iB != 2) {
                    if (zC) {
                        u41Var.l();
                        return new r41(w());
                    }
                    elbVar = obj2 instanceof elb ? (elb) obj2 : null;
                    if (elbVar != null) {
                        elbVar.c(u41Var, i3 + i2);
                    }
                    u41Var.l();
                    return s41Var;
                }
                if (iB != 3) {
                    j2b.h("unexpected");
                    return null;
                }
                if (iB != 4) {
                    if (j4 < c.get(this)) {
                        u41Var.b();
                    }
                    return new r41(w());
                }
                if (iB == 5) {
                    u41Var.b();
                }
                z = false;
            } else {
                u41 u41VarR = r(j6, u41Var);
                if (u41VarR != null) {
                    u41Var = u41VarR;
                    iB = b(this, u41Var, i3, obj, j4, obj2, zC);
                    if (iB != 0) {
                        u41Var.b();
                        return Unit.a;
                    }
                    if (iB != 1) {
                        return Unit.a;
                    }
                    if (iB != 2) {
                        if (zC) {
                            u41Var.l();
                            return new r41(w());
                        }
                        if (obj2 instanceof elb) {
                        }
                        if (elbVar != null) {
                            elbVar.c(u41Var, i3 + i2);
                        }
                        u41Var.l();
                        return s41Var;
                    }
                    if (iB != 3) {
                        j2b.h("unexpected");
                        return null;
                    }
                    if (iB != 4) {
                        if (j4 < c.get(this)) {
                            u41Var.b();
                        }
                        return new r41(w());
                    }
                    if (iB == 5) {
                        u41Var.b();
                    }
                    z = false;
                } else {
                    if (zC) {
                        return new r41(w());
                    }
                    z = false;
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    @Override // defpackage.fb9
    public final boolean g() {
        return C(b.get(this), false);
    }

    @Override // defpackage.m41
    public final void h(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(true, cancellationException);
    }

    public final boolean i(boolean z, Throwable th) {
        a aVar;
        long j2;
        long j3;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b;
        if (!z) {
            aVar = this;
            break;
        }
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            if (((int) (j5 >> 60)) != 0) {
                aVar = this;
                break;
            }
            u41 u41Var = ft0.a;
            aVar = this;
            if (atomicLongFieldUpdater.compareAndSet(aVar, j5, (j5 & 1152921504606846975L) + 1152921504606846976L)) {
                break;
            }
            this = aVar;
        }
        boolean zC = v10.C(f3513i, aVar, ft0.s, th);
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(aVar);
            } while (!atomicLongFieldUpdater.compareAndSet(aVar, j4, 3458764513820540928L + (j4 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(aVar);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = (j2 & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (j2 & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(aVar, j2, j3));
        }
        aVar.g();
        if (zC) {
            aVar.B();
        }
        return zC;
    }

    @Override // defpackage.m41
    public final et0 iterator() {
        return new et0(this);
    }

    @Override // defpackage.m41
    public final Object j(ContinuationImpl continuationImpl) {
        return H(this, continuationImpl);
    }

    public final u41 k(long j2) {
        long j3;
        u41 u41VarD = d();
        if (D()) {
            u41 u41Var = u41VarD;
            loop0: while (true) {
                int i2 = ft0.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (u41Var.e * ((long) ft0.b)) + ((long) i2);
                        if (j3 >= c.get(this)) {
                            while (true) {
                                Object objO = u41Var.o(i2);
                                if (objO != null && objO != ft0.e) {
                                    if (objO != ft0.d) {
                                        break;
                                    }
                                    break loop0;
                                }
                                if (u41Var.n(i2, objO, ft0.l)) {
                                    u41Var.l();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        u41Var = (u41) u41Var.f();
                        if (u41Var == null) {
                        }
                    }
                    j3 = -1;
                    break loop0;
                }
            }
            if (j3 != -1) {
                m(j3);
            }
        }
        Object objF = null;
        loop3: for (u41 u41Var2 = u41VarD; u41Var2 != null; u41Var2 = (u41) u41Var2.f()) {
            for (int i3 = ft0.b - 1; -1 < i3; i3--) {
                if ((u41Var2.e * ((long) ft0.b)) + ((long) i3) < j2) {
                    break loop3;
                }
                while (true) {
                    Object objO2 = u41Var2.o(i3);
                    if (objO2 != null && objO2 != ft0.e) {
                        if (!(objO2 instanceof flb)) {
                            if (!(objO2 instanceof elb)) {
                                break;
                            }
                            if (u41Var2.n(i3, objO2, ft0.l)) {
                                objF = ki1.F(objF, objO2);
                                u41Var2.p(i3, true);
                                break;
                            }
                        } else {
                            if (u41Var2.n(i3, objO2, ft0.l)) {
                                objF = ki1.F(objF, ((flb) objO2).a);
                                u41Var2.p(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (u41Var2.n(i3, objO2, ft0.l)) {
                            u41Var2.l();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (!(objF instanceof ArrayList)) {
                K((elb) objF, true);
                return u41VarD;
            }
            ArrayList arrayList = (ArrayList) objF;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                K((elb) arrayList.get(size), true);
            }
        }
        return u41VarD;
    }

    @Override // defpackage.m41
    public final Object l() {
        u41 u41Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = b.get(this);
        if (C(j3, true)) {
            return new r41(s());
        }
        long j4 = j3 & 1152921504606846975L;
        s41 s41Var = t41.b;
        if (j2 >= j4) {
            return s41Var;
        }
        Object obj = ft0.k;
        g.getClass();
        u41 u41Var2 = (u41) cy5.a.getObjectVolatile(this, n);
        while (!this.t()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = ft0.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (u41Var2.e != j6) {
                u41 u41VarQ = this.q(j6, u41Var2);
                if (u41VarQ == null) {
                    continue;
                } else {
                    u41Var = u41VarQ;
                }
            } else {
                u41Var = u41Var2;
            }
            a aVar = this;
            Object objP = aVar.P(u41Var, i2, andIncrement, obj);
            u41Var2 = u41Var;
            if (objP == ft0.m) {
                elb elbVar = obj instanceof elb ? (elb) obj : null;
                if (elbVar != null) {
                    elbVar.c(u41Var2, i2);
                }
                aVar.R(andIncrement);
                u41Var2.l();
                return s41Var;
            }
            if (objP != ft0.o) {
                if (objP != ft0.n) {
                    u41Var2.b();
                    return objP;
                }
                j2b.h("unexpected");
                return null;
            }
            if (andIncrement < aVar.y()) {
                u41Var2.b();
            }
            this = aVar;
        }
        return new r41(this.s());
    }

    public final void m(long j2) {
        g.getClass();
        u41 u41Var = (u41) cy5.a.getObjectVolatile(this, n);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.a) + j3, d.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j4 = ft0.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (u41Var.e != j5) {
                    u41 u41VarQ = this.q(j5, u41Var);
                    if (u41VarQ != null) {
                        u41Var = u41VarQ;
                    }
                }
                u41 u41Var2 = u41Var;
                if (this.P(u41Var2, i2, j3, null) != ft0.o || j3 < this.y()) {
                    u41Var2.b();
                }
                u41Var = u41Var2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[EDGE_INSN: B:43:0x00b3->B:46:0x00c0 BREAK  A[LOOP:1: B:31:0x0080->B:92:0x0080]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00c0 A[EDGE_INSN: B:89:0x00c0->B:46:0x00c0 BREAK  A[LOOP:1: B:31:0x0080->B:92:0x0080], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    public final void n() {
        int i2;
        boolean z;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        Object objO;
        if (E()) {
            return;
        }
        f3512h.getClass();
        u41 u41Var = (u41) cy5.a.getObjectVolatile(this, l);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = ft0.b;
            long j3 = andIncrement / j2;
            if (this.y() <= andIncrement) {
                if (u41Var.e < j3 && u41Var.d() != null) {
                    this.F(j3, u41Var);
                }
                A(this);
                return;
            }
            a aVar = this;
            if (u41Var.e == j3) {
                i2 = (int) (andIncrement % j2);
                Object objO2 = u41Var.o(i2);
                z = objO2 instanceof elb;
                atomicLongFieldUpdater = c;
                if (z || andIncrement < atomicLongFieldUpdater.get(aVar) || !u41Var.n(i2, objO2, ft0.g)) {
                    while (true) {
                        objO = u41Var.o(i2);
                        if (objO instanceof elb) {
                            if (andIncrement < atomicLongFieldUpdater.get(aVar)) {
                                if (u41Var.n(i2, objO, new flb((elb) objO))) {
                                    A(aVar);
                                    return;
                                }
                            } else if (u41Var.n(i2, objO, ft0.g)) {
                                if (!aVar.N(objO, u41Var, i2)) {
                                    u41Var.r(i2, ft0.j);
                                    u41Var.l();
                                    break;
                                } else {
                                    u41Var.r(i2, ft0.d);
                                    A(aVar);
                                    return;
                                }
                            }
                        } else {
                            if (objO == ft0.j) {
                                break;
                            }
                            if (objO == null) {
                                if (u41Var.n(i2, objO, ft0.e)) {
                                    A(aVar);
                                    return;
                                }
                            } else if (objO != ft0.d || objO == ft0.f2796h || objO == ft0.f2797i || objO == ft0.k || objO == ft0.l) {
                                A(aVar);
                                return;
                            } else if (objO != ft0.f) {
                                o52.g(objO, "Unexpected cell state: ");
                                return;
                            }
                        }
                    }
                    A(aVar);
                } else if (aVar.N(objO2, u41Var, i2)) {
                    u41Var.r(i2, ft0.d);
                    A(aVar);
                    return;
                } else {
                    u41Var.r(i2, ft0.j);
                    u41Var.l();
                    A(aVar);
                }
            } else {
                u41 u41VarP = aVar.p(j3, u41Var, andIncrement);
                if (u41VarP == null) {
                    continue;
                } else {
                    u41Var = u41VarP;
                    i2 = (int) (andIncrement % j2);
                    Object objO3 = u41Var.o(i2);
                    z = objO3 instanceof elb;
                    atomicLongFieldUpdater = c;
                    if (z) {
                        while (true) {
                            objO = u41Var.o(i2);
                            if (objO instanceof elb) {
                                if (andIncrement < atomicLongFieldUpdater.get(aVar)) {
                                    if (u41Var.n(i2, objO, new flb((elb) objO))) {
                                        A(aVar);
                                        return;
                                    }
                                } else if (u41Var.n(i2, objO, ft0.g)) {
                                    if (!aVar.N(objO, u41Var, i2)) {
                                        u41Var.r(i2, ft0.j);
                                        u41Var.l();
                                        break;
                                    } else {
                                        u41Var.r(i2, ft0.d);
                                        A(aVar);
                                        return;
                                    }
                                }
                            } else {
                                if (objO == ft0.j) {
                                    break;
                                    break;
                                }
                                if (objO == null) {
                                    if (objO != ft0.d) {
                                        if (objO != ft0.f) {
                                            o52.g(objO, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    A(aVar);
                                    return;
                                }
                                if (u41Var.n(i2, objO, ft0.e)) {
                                    A(aVar);
                                    return;
                                }
                            }
                        }
                        A(aVar);
                    } else {
                        while (true) {
                            objO = u41Var.o(i2);
                            if (objO instanceof elb) {
                                if (andIncrement < atomicLongFieldUpdater.get(aVar)) {
                                    if (u41Var.n(i2, objO, new flb((elb) objO))) {
                                        A(aVar);
                                        return;
                                    }
                                } else if (u41Var.n(i2, objO, ft0.g)) {
                                    if (!aVar.N(objO, u41Var, i2)) {
                                        u41Var.r(i2, ft0.j);
                                        u41Var.l();
                                        break;
                                    } else {
                                        u41Var.r(i2, ft0.d);
                                        A(aVar);
                                        return;
                                    }
                                }
                            } else {
                                if (objO == ft0.j) {
                                    break;
                                    break;
                                }
                                if (objO == null) {
                                    if (objO != ft0.d) {
                                        if (objO != ft0.f) {
                                            o52.g(objO, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    A(aVar);
                                    return;
                                }
                                if (u41Var.n(i2, objO, ft0.e)) {
                                    A(aVar);
                                    return;
                                }
                            }
                        }
                        A(aVar);
                    }
                }
            }
            this = aVar;
        }
    }

    @Override // defpackage.m41
    public final Object o(Continuation continuation) {
        return I(this, (ContinuationImpl) continuation);
    }

    public final u41 p(long j2, u41 u41Var, long j3) {
        Object objI;
        u41 u41Var2 = ft0.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objI = l8c.i(u41Var, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!l8c.o(objI)) {
                ca9 ca9VarN = l8c.n(objI);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3512h;
                    atomicReferenceFieldUpdater.getClass();
                    ca9 ca9Var = (ca9) cy5.a.getObjectVolatile(this, l);
                    if (ca9Var.e >= ca9VarN.e) {
                        break loop0;
                    }
                    if (!ca9VarN.m()) {
                        break;
                    }
                    if (v10.z(atomicReferenceFieldUpdater, this, ca9Var, ca9VarN)) {
                        if (!ca9Var.i()) {
                            break loop0;
                        }
                        ca9Var.h();
                        break loop0;
                    }
                    if (ca9VarN.i()) {
                        ca9VarN.h();
                    }
                }
            } else {
                break;
            }
        }
        if (l8c.o(objI)) {
            g();
            F(j2, u41Var);
            A(this);
            return null;
        }
        u41 u41Var3 = (u41) l8c.n(objI);
        long j4 = u41Var3.e;
        if (j4 <= j2) {
            return u41Var3;
        }
        long j5 = j4 * ((long) ft0.b);
        if (!d.compareAndSet(this, j3 + 1, j5)) {
            A(this);
            return null;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        if ((atomicLongFieldUpdater.addAndGet(this, j5 - j3) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
            }
        }
        return null;
    }

    public final u41 q(long j2, u41 u41Var) {
        Object objI;
        a aVar;
        u41 u41Var2 = ft0.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objI = l8c.i(u41Var, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!l8c.o(objI)) {
                ca9 ca9VarN = l8c.n(objI);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                    atomicReferenceFieldUpdater.getClass();
                    ca9 ca9Var = (ca9) cy5.a.getObjectVolatile(this, n);
                    if (ca9Var.e >= ca9VarN.e) {
                        break loop0;
                    }
                    if (!ca9VarN.m()) {
                        break;
                    }
                    if (v10.z(atomicReferenceFieldUpdater, this, ca9Var, ca9VarN)) {
                        if (!ca9Var.i()) {
                            break loop0;
                        }
                        ca9Var.h();
                        break loop0;
                    }
                    if (ca9VarN.i()) {
                        ca9VarN.h();
                    }
                }
            } else {
                break;
            }
        }
        if (l8c.o(objI)) {
            g();
            if (u41Var.e * ((long) ft0.b) < y()) {
                u41Var.b();
                return null;
            }
        } else {
            u41 u41Var3 = (u41) l8c.n(objI);
            long j3 = u41Var3.e;
            if (!E() && j2 <= d.get(this) / ((long) ft0.b)) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3512h;
                    atomicReferenceFieldUpdater2.getClass();
                    ca9 ca9Var2 = (ca9) cy5.a.getObjectVolatile(this, l);
                    if (ca9Var2.e >= j3 || !u41Var3.m()) {
                        break;
                    }
                    if (v10.y(atomicReferenceFieldUpdater2, this, ca9Var2, u41Var3)) {
                        if (!ca9Var2.i()) {
                            break;
                        }
                        ca9Var2.h();
                        break;
                    }
                    if (u41Var3.i()) {
                        u41Var3.h();
                    }
                }
            }
            if (j3 <= j2) {
                return u41Var3;
            }
            long j4 = j3 * ((long) ft0.b);
            while (true) {
                long j5 = c.get(this);
                if (j5 >= j4) {
                    aVar = this;
                    break;
                }
                aVar = this;
                if (c.compareAndSet(aVar, j5, j4)) {
                    break;
                }
                this = aVar;
            }
            if (j3 * ((long) ft0.b) < aVar.y()) {
                u41Var3.b();
            }
        }
        return null;
    }

    public final u41 r(long j2, u41 u41Var) {
        Object objI;
        a aVar;
        u41 u41Var2 = ft0.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objI = l8c.i(u41Var, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!l8c.o(objI)) {
                ca9 ca9VarN = l8c.n(objI);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                    atomicReferenceFieldUpdater.getClass();
                    ca9 ca9Var = (ca9) cy5.a.getObjectVolatile(this, o);
                    if (ca9Var.e >= ca9VarN.e) {
                        break loop0;
                    }
                    if (!ca9VarN.m()) {
                        break;
                    }
                    if (v10.z(atomicReferenceFieldUpdater, this, ca9Var, ca9VarN)) {
                        if (!ca9Var.i()) {
                            break loop0;
                        }
                        ca9Var.h();
                        break loop0;
                    }
                    if (ca9VarN.i()) {
                        ca9VarN.h();
                    }
                }
            } else {
                break;
            }
        }
        boolean zO = l8c.o(objI);
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        if (zO) {
            g();
            if (u41Var.e * ((long) ft0.b) < atomicLongFieldUpdater.get(this)) {
                u41Var.b();
                return null;
            }
        } else {
            u41 u41Var3 = (u41) l8c.n(objI);
            long j3 = u41Var3.e;
            if (j3 <= j2) {
                return u41Var3;
            }
            long j4 = ((long) ft0.b) * j3;
            while (true) {
                long j5 = b.get(this);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    aVar = this;
                    break;
                }
                aVar = this;
                if (b.compareAndSet(aVar, j5, (((long) ((int) (j5 >> 60))) << 60) + j6)) {
                    break;
                }
                this = aVar;
            }
            if (j3 * ((long) ft0.b) < atomicLongFieldUpdater.get(aVar)) {
                u41Var3.b();
            }
        }
        return null;
    }

    public final Throwable s() {
        f3513i.getClass();
        return (Throwable) cy5.a.getObjectVolatile(this, k);
    }

    @Override // defpackage.m41
    public final boolean t() {
        return C(b.get(this), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        int i2;
        String string;
        StringBuilder sb = new StringBuilder();
        int i3 = (int) (b.get(this) >> 60);
        if (i3 == 2) {
            sb.append("closed,");
        } else if (i3 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        g.getClass();
        Unsafe unsafe = cy5.a;
        int i4 = 0;
        f.getClass();
        Object objectVolatile = unsafe.getObjectVolatile(this, o);
        int i5 = 1;
        f3512h.getClass();
        List listI = cd1.i(unsafe.getObjectVolatile(this, n), objectVolatile, unsafe.getObjectVolatile(this, l));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (((u41) obj) != ft0.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            gha.e();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((u41) next).e;
            do {
                Object next2 = it.next();
                long j3 = ((u41) next2).e;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        u41 u41Var = (u41) next;
        long j4 = c.get(this);
        long jY = y();
        loop2: while (true) {
            int i6 = ft0.b;
            int i7 = i4;
            while (true) {
                if (i7 < i6) {
                    i2 = i5;
                    long j5 = (u41Var.e * ((long) ft0.b)) + ((long) i7);
                    if (j5 >= jY && j5 >= j4) {
                        break loop2;
                    }
                    Object objO = u41Var.o(i7);
                    Object obj2 = u41Var.f4257h.get(i7 * 2);
                    if (objO instanceof xz0) {
                        string = (j5 >= j4 || j5 < jY) ? (j5 >= jY || j5 < j4) ? "cont" : "send" : "receive";
                    } else if (objO instanceof pa9) {
                        string = (j5 >= j4 || j5 < jY) ? (j5 >= jY || j5 < j4) ? "select" : "onSend" : "onReceive";
                    } else if (objO instanceof sn8) {
                        string = "receiveCatching";
                    } else if (objO instanceof flb) {
                        string = "EB(" + objO + ')';
                    } else if (Intrinsics.b(objO, ft0.f) || Intrinsics.b(objO, ft0.g)) {
                        string = "resuming_sender";
                    } else {
                        if (objO != null && !objO.equals(ft0.e) && !objO.equals(ft0.f2797i) && !objO.equals(ft0.f2796h) && !objO.equals(ft0.k) && !objO.equals(ft0.j) && !objO.equals(ft0.l)) {
                            string = objO.toString();
                        }
                        i7++;
                        i5 = i2;
                    }
                    if (obj2 != null) {
                        sb.append("(" + string + ',' + obj2 + "),");
                    } else {
                        sb.append(string + ',');
                    }
                    i7++;
                    i5 = i2;
                }
            }
            i2 = i5;
            u41Var = (u41) u41Var.d();
            if (u41Var == null) {
                break;
            }
            i5 = i2;
            i4 = 0;
        }
        if (ez9.I(sb) == ',') {
            sb.deleteCharAt(sb.length() - i2).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final Throwable u() {
        Throwable thS = s();
        return thS == null ? new ClosedReceiveChannelException("Channel was closed") : thS;
    }

    @Override // defpackage.fb9
    public final boolean v(Throwable th) {
        return i(false, th);
    }

    public final Throwable w() {
        Throwable thS = s();
        return thS == null ? new ClosedSendChannelException("Channel was closed") : thS;
    }

    @Override // defpackage.fb9
    public Object x(Object obj, Continuation continuation) {
        return L(this, obj, continuation);
    }

    public final long y() {
        return b.get(this) & 1152921504606846975L;
    }

    public final boolean z() {
        while (true) {
            g.getClass();
            Unsafe unsafe = cy5.a;
            long j2 = n;
            u41 u41VarQ = (u41) unsafe.getObjectVolatile(this, j2);
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long j3 = atomicLongFieldUpdater.get(this);
            if (y() <= j3) {
                return false;
            }
            long j4 = ft0.b;
            long j5 = j3 / j4;
            if (u41VarQ.e == j5 || (u41VarQ = q(j5, u41VarQ)) != null) {
                u41VarQ.b();
                int i2 = (int) (j3 % j4);
                while (true) {
                    Object objO = u41VarQ.o(i2);
                    if (objO != null && objO != ft0.e) {
                        if (objO != ft0.d) {
                            if (objO != ft0.j && objO != ft0.l && objO != ft0.f2797i && objO != ft0.f2796h) {
                                if (objO != ft0.g) {
                                    if (objO == ft0.f || j3 != atomicLongFieldUpdater.get(this)) {
                                        break;
                                        break;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        return true;
                    }
                    if (u41VarQ.n(i2, objO, ft0.f2796h)) {
                        n();
                        break;
                    }
                }
                c.compareAndSet(this, j3, j3 + 1);
            } else if (((u41) unsafe.getObjectVolatile(this, j2)).e < j5) {
                return false;
            }
        }
    }
}
