package kotlinx.coroutines;

import defpackage.aj1;
import defpackage.b67;
import defpackage.c61;
import defpackage.cy5;
import defpackage.d61;
import defpackage.do3;
import defpackage.dx2;
import defpackage.f83;
import defpackage.fi5;
import defpackage.fl7;
import defpackage.fo0;
import defpackage.fu5;
import defpackage.fw4;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.ki5;
import defpackage.li5;
import defpackage.m55;
import defpackage.mi5;
import defpackage.nd3;
import defpackage.nz0;
import defpackage.o52;
import defpackage.r32;
import defpackage.ra2;
import defpackage.rb9;
import defpackage.rl7;
import defpackage.sj1;
import defpackage.tx8;
import defpackage.u55;
import defpackage.ux8;
import defpackage.v55;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.xla;
import defpackage.yw4;
import defpackage.z57;
import defpackage.zw4;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.Sequence;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class d implements xh5, fl7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cy5.a;
        d = unsafe.objectFieldOffset(d.class.getDeclaredField("_state$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_parentHandle$volatile");
        c = unsafe.objectFieldOffset(d.class.getDeclaredField("_parentHandle$volatile"));
    }

    public d(boolean z) {
        this._state$volatile = z ? ki1.j : ki1.f3499i;
    }

    public static d61 j0(kotlinx.coroutines.internal.a aVar) {
        while (aVar.l()) {
            aVar = aVar.k();
        }
        while (true) {
            aVar = aVar.j();
            if (!aVar.l()) {
                if (aVar instanceof d61) {
                    return (d61) aVar;
                }
                if (aVar instanceof z57) {
                    return null;
                }
            }
        }
    }

    public static String s0(Object obj) {
        if (!(obj instanceof mi5)) {
            if (obj instanceof yw4) {
                return ((yw4) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof sj1 ? "Cancelled" : "Completed";
        }
        mi5 mi5Var = (mi5) obj;
        if (mi5Var.e()) {
            return "Cancelling";
        }
        return mi5.b.get(mi5Var) == 1 ? "Completing" : "Active";
    }

    public final Object A(Continuation continuation) {
        Object objV;
        do {
            objV = V();
            if (!(objV instanceof yw4)) {
                if (objV instanceof sj1) {
                    throw ((sj1) objV).a;
                }
                return ki1.R(objV);
            }
        } while (r0(objV) < 0);
        ki5 ki5Var = new ki5(this, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ki5Var.v();
        ki5Var.z(new nz0(c.g(this, new tx8(ki5Var)), 1));
        Object objS = ki5Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b A[PHI: r0
      0x003b: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v9 java.lang.Object) binds: [B:3:0x0007, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:33:0x0067, B:34:0x006b), top: B:75:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:33:0x0067, B:34:0x006b), top: B:75:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[Catch: all -> 0x005c, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:33:0x0067, B:34:0x006b), top: B:75:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0040, please report this as an issue */
    public final boolean D(Object obj) {
        Throwable thK;
        Object objV;
        Throwable thD;
        ra2 ra2Var;
        yw4 yw4Var;
        z57 z57VarS;
        Object objT0;
        Object objT1 = ki1.d;
        if (R()) {
            do {
                Object objV2 = V();
                if (objV2 instanceof yw4) {
                    if (objV2 instanceof mi5) {
                        if (mi5.b.get((mi5) objV2) == 1) {
                        }
                    }
                    objT1 = t0(objV2, new sj1(K(obj)));
                }
                objT1 = ki1.d;
                break;
            } while (objT1 == ki1.f);
            if (objT1 != ki1.e) {
                if (objT1 == ki1.d) {
                    thK = null;
                    while (true) {
                        objV = V();
                        if (objV instanceof mi5) {
                            synchronized (objV) {
                                if (((mi5) objV).c() == ki1.f3498h) {
                                    ra2Var = ki1.g;
                                } else {
                                    boolean zE = ((mi5) objV).e();
                                    if (thK == null) {
                                        thK = K(obj);
                                    }
                                    ((mi5) objV).a(thK);
                                    thD = zE ? null : ((mi5) objV).d();
                                    if (thD != null) {
                                        k0(((mi5) objV).a, thD);
                                    }
                                    ra2Var = ki1.d;
                                }
                            }
                        } else if (objV instanceof yw4) {
                            if (thK == null) {
                                thK = K(obj);
                            }
                            yw4Var = (yw4) objV;
                            if (yw4Var.isActive()) {
                                z57VarS = S(yw4Var);
                                if (z57VarS == null) {
                                    continue;
                                } else {
                                    if (!do3.z(a, this, yw4Var, new mi5(z57VarS, thK))) {
                                        k0(z57VarS, thK);
                                        ra2Var = ki1.d;
                                    }
                                }
                            } else {
                                objT0 = t0(objV, new sj1(thK));
                                if (objT0 != ki1.d) {
                                    o52.g(objV, "Cannot happen in ");
                                    return false;
                                }
                                if (objT0 != ki1.f) {
                                    objT1 = objT0;
                                    break;
                                }
                            }
                        } else {
                            ra2Var = ki1.g;
                        }
                        objT1 = ra2Var;
                        break;
                    }
                }
                if (objT1 != ki1.d && objT1 != ki1.e) {
                    if (objT1 == ki1.g) {
                        return false;
                    }
                    y(objT1);
                    return true;
                }
            }
        } else {
            if (objT1 == ki1.d) {
                thK = null;
                while (true) {
                    objV = V();
                    if (objV instanceof mi5) {
                        synchronized (objV) {
                            if (((mi5) objV).c() == ki1.f3498h) {
                                ra2Var = ki1.g;
                            } else {
                                boolean zE2 = ((mi5) objV).e();
                                if (thK == null) {
                                    thK = K(obj);
                                }
                                ((mi5) objV).a(thK);
                                if (zE2) {
                                }
                                if (thD != null) {
                                    k0(((mi5) objV).a, thD);
                                }
                                ra2Var = ki1.d;
                            }
                        }
                    } else if (objV instanceof yw4) {
                        if (thK == null) {
                            thK = K(obj);
                        }
                        yw4Var = (yw4) objV;
                        if (yw4Var.isActive()) {
                            z57VarS = S(yw4Var);
                            if (z57VarS == null) {
                                continue;
                            } else {
                                if (!do3.z(a, this, yw4Var, new mi5(z57VarS, thK))) {
                                    k0(z57VarS, thK);
                                    ra2Var = ki1.d;
                                }
                            }
                        } else {
                            objT0 = t0(objV, new sj1(thK));
                            if (objT0 != ki1.d) {
                                o52.g(objV, "Cannot happen in ");
                                return false;
                            }
                            if (objT0 != ki1.f) {
                                objT1 = objT0;
                                break;
                            }
                        }
                    } else {
                        ra2Var = ki1.g;
                    }
                    objT1 = ra2Var;
                    break;
                }
            }
            if (objT1 != ki1.d) {
                if (objT1 == ki1.g) {
                    return false;
                }
                y(objT1);
                return true;
            }
        }
        return true;
    }

    public void E(CancellationException cancellationException) {
        D(cancellationException);
    }

    public final boolean G(Throwable th) {
        if (c0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        c61 c61VarT = T();
        if (c61VarT == null || c61VarT == b67.a) {
            return z;
        }
        return c61VarT.a(th) || z;
    }

    public String H() {
        return "Job was cancelled";
    }

    public boolean I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return D(th) && P();
    }

    public final void J(yw4 yw4Var, Object obj) {
        c61 c61VarT = T();
        if (c61VarT != null) {
            c61VarT.dispose();
            q0(b67.a);
        }
        CompletionHandlerException completionHandlerException = null;
        sj1 sj1Var = obj instanceof sj1 ? (sj1) obj : null;
        Throwable th = sj1Var != null ? sj1Var.a : null;
        if (yw4Var instanceof fi5) {
            try {
                ((fi5) yw4Var).q(th);
                return;
            } catch (Throwable th2) {
                X(new CompletionHandlerException("Exception in completion handler " + yw4Var + " for " + this, th2));
                return;
            }
        }
        z57 z57VarB = yw4Var.b();
        if (z57VarB != null) {
            z57VarB.c(new fu5(1), 1);
            Object objI = z57VarB.i();
            objI.getClass();
            for (kotlinx.coroutines.internal.a aVarJ = (kotlinx.coroutines.internal.a) objI; !aVarJ.equals(z57VarB); aVarJ = aVarJ.j()) {
                if (aVarJ instanceof fi5) {
                    try {
                        ((fi5) aVarJ).q(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            nd3.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + aVarJ + " for " + this, th3);
                            Unit unit = Unit.a;
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                X(completionHandlerException);
            }
        }
    }

    public final Throwable K(Object obj) {
        Throwable thD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        d dVar = (d) ((fl7) obj);
        Object objV = dVar.V();
        if (objV instanceof mi5) {
            thD = ((mi5) objV).d();
        } else if (objV instanceof sj1) {
            thD = ((sj1) objV).a;
        } else {
            if (objV instanceof yw4) {
                o52.g(objV, "Cannot be cancelling child in this state: ");
                return null;
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(s0(objV)), thD, dVar) : cancellationException;
    }

    public final Object L(mi5 mi5Var, Object obj) {
        Throwable thO;
        sj1 sj1Var = obj instanceof sj1 ? (sj1) obj : null;
        Throwable th = sj1Var != null ? sj1Var.a : null;
        synchronized (mi5Var) {
            mi5Var.e();
            ArrayList arrayListF = mi5Var.f(th);
            thO = O(mi5Var, arrayListF);
            if (thO != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                int size = arrayListF.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayListF.get(i2);
                    i2++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thO && th2 != thO && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        nd3.a(thO, th2);
                    }
                }
            }
        }
        if (thO != null && thO != th) {
            obj = new sj1(thO);
        }
        if (thO != null && (G(thO) || W(thO))) {
            obj.getClass();
            ((sj1) obj).b();
        }
        l0(obj);
        do3.q(mi5Var, obj instanceof yw4 ? new zw4((yw4) obj) : obj, a, this);
        J(mi5Var, obj);
        return obj;
    }

    public final Object N() throws Throwable {
        Object objV = V();
        if (objV instanceof yw4) {
            j2b.h("This job has not completed yet");
            return null;
        }
        if (objV instanceof sj1) {
            throw ((sj1) objV).a;
        }
        return ki1.R(objV);
    }

    public final Throwable O(mi5 mi5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (mi5Var.e()) {
                return new JobCancellationException(H(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i3);
            i3++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj3 = arrayList.get(i2);
                i2++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean P() {
        return true;
    }

    public final rl7 Q() {
        JobSupport$onAwaitInternal$1 jobSupport$onAwaitInternal$1 = JobSupport$onAwaitInternal$1.INSTANCE;
        jobSupport$onAwaitInternal$1.getClass();
        xla.e(3, jobSupport$onAwaitInternal$1);
        JobSupport$onAwaitInternal$2 jobSupport$onAwaitInternal$2 = JobSupport$onAwaitInternal$2.INSTANCE;
        jobSupport$onAwaitInternal$2.getClass();
        xla.e(3, jobSupport$onAwaitInternal$2);
        return new rl7(this, 12, jobSupport$onAwaitInternal$1, jobSupport$onAwaitInternal$2);
    }

    public boolean R() {
        return this instanceof aj1;
    }

    public final z57 S(yw4 yw4Var) {
        z57 z57VarB = yw4Var.b();
        if (z57VarB != null) {
            return z57VarB;
        }
        if (yw4Var instanceof f83) {
            return new z57();
        }
        if (yw4Var instanceof fi5) {
            p0((fi5) yw4Var);
            return null;
        }
        o52.g(yw4Var, "State should have list: ");
        return null;
    }

    public final c61 T() {
        b.getClass();
        return (c61) cy5.a.getObjectVolatile(this, c);
    }

    @Override // defpackage.xh5
    public final Sequence U() {
        return rb9.b(new JobSupport$children$1(this, null));
    }

    public final Object V() {
        a.getClass();
        return cy5.a.getObjectVolatile(this, d);
    }

    public boolean W(Throwable th) {
        return false;
    }

    @Override // defpackage.xh5
    public final dx2 Y(boolean z, boolean z2, Function1 function1) {
        return b0(z2, z ? new u55(function1) : new v55(function1));
    }

    @Override // defpackage.xh5
    public final CancellationException Z() {
        CancellationException cancellationException;
        Object objV = V();
        if (objV instanceof mi5) {
            Throwable thD = ((mi5) objV).d();
            if (thD == null) {
                o52.g(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
            return cancellationException == null ? new JobCancellationException(strConcat, thD, this) : cancellationException;
        }
        if (objV instanceof yw4) {
            o52.g(this, "Job is still new or active: ");
            return null;
        }
        if (!(objV instanceof sj1)) {
            return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((sj1) objV).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new JobCancellationException(H(), th, this) : cancellationException;
    }

    public final void a0(xh5 xh5Var) {
        b67 b67Var = b67.a;
        if (xh5Var == null) {
            q0(b67Var);
            return;
        }
        xh5Var.start();
        c61 c61VarD0 = xh5Var.d0(this);
        q0(c61VarD0);
        if (g0()) {
            c61VarD0.dispose();
            q0(b67Var);
        }
    }

    public final dx2 b0(boolean z, fi5 fi5Var) {
        boolean zC;
        fi5Var.g = this;
        while (true) {
            Object objV = V();
            if (!(objV instanceof f83)) {
                boolean z2 = objV instanceof yw4;
                b67 b67Var = b67.a;
                if (z2) {
                    yw4 yw4Var = (yw4) objV;
                    z57 z57VarB = yw4Var.b();
                    if (z57VarB == null) {
                        p0((fi5) objV);
                    } else {
                        if (fi5Var.p()) {
                            mi5 mi5Var = yw4Var instanceof mi5 ? (mi5) yw4Var : null;
                            Throwable thD = mi5Var != null ? mi5Var.d() : null;
                            if (thD == null) {
                                zC = z57VarB.c(fi5Var, 5);
                            } else if (z) {
                                fi5Var.q(thD);
                                return b67Var;
                            }
                        } else {
                            zC = z57VarB.c(fi5Var, 1);
                        }
                        if (zC) {
                            break;
                        }
                    }
                } else if (z) {
                    Object objV2 = V();
                    sj1 sj1Var = objV2 instanceof sj1 ? (sj1) objV2 : null;
                    fi5Var.q(sj1Var != null ? sj1Var.a : null);
                }
                return b67Var;
            }
            f83 f83Var = (f83) objV;
            boolean z3 = f83Var.a;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            if (!z3) {
                z57 z57Var = new z57();
                yw4 fw4Var = z57Var;
                if (!z3) {
                    fw4Var = new fw4(z57Var);
                }
                do3.t(atomicReferenceFieldUpdater, this, f83Var, fw4Var);
            } else if (do3.y(atomicReferenceFieldUpdater, this, f83Var, fi5Var)) {
                break;
            }
        }
        return fi5Var;
    }

    public boolean c0() {
        return this instanceof fo0;
    }

    @Override // defpackage.xh5
    public final c61 d0(d dVar) {
        d61 d61Var = new d61(dVar);
        d61Var.g = this;
        while (true) {
            Object objV = V();
            if (objV instanceof f83) {
                f83 f83Var = (f83) objV;
                boolean z = f83Var.a;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                if (!z) {
                    z57 z57Var = new z57();
                    yw4 fw4Var = z57Var;
                    if (!z) {
                        fw4Var = new fw4(z57Var);
                    }
                    do3.t(atomicReferenceFieldUpdater, this, f83Var, fw4Var);
                } else if (do3.x(atomicReferenceFieldUpdater, this, f83Var, d61Var)) {
                    break;
                }
            } else {
                boolean z2 = objV instanceof yw4;
                b67 b67Var = b67.a;
                Throwable thD = null;
                if (!z2) {
                    Object objV2 = V();
                    sj1 sj1Var = objV2 instanceof sj1 ? (sj1) objV2 : null;
                    d61Var.q(sj1Var != null ? sj1Var.a : null);
                    return b67Var;
                }
                z57 z57VarB = ((yw4) objV).b();
                if (z57VarB != null) {
                    if (z57VarB.c(d61Var, 7)) {
                        break;
                    }
                    boolean zC = z57VarB.c(d61Var, 3);
                    Object objV3 = V();
                    if (objV3 instanceof mi5) {
                        thD = ((mi5) objV3).d();
                    } else {
                        sj1 sj1Var2 = objV3 instanceof sj1 ? (sj1) objV3 : null;
                        if (sj1Var2 != null) {
                            thD = sj1Var2.a;
                        }
                    }
                    d61Var.q(thD);
                    if (zC) {
                        break;
                    }
                    return b67Var;
                }
                p0((fi5) objV);
            }
        }
        return d61Var;
    }

    public final boolean e0(Object obj) {
        Object objT0;
        do {
            objT0 = t0(V(), obj);
            if (objT0 == ki1.d) {
                return false;
            }
            if (objT0 == ki1.e) {
                return true;
            }
        } while (objT0 == ki1.f);
        y(objT0);
        return true;
    }

    public final Object f0(Object obj) {
        Object objT0;
        do {
            objT0 = t0(V(), obj);
            if (objT0 == ki1.d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                sj1 sj1Var = obj instanceof sj1 ? (sj1) obj : null;
                throw new IllegalStateException(str, sj1Var != null ? sj1Var.a : null);
            }
        } while (objT0 == ki1.f);
        return objT0;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return f.fold(this, obj, function2);
    }

    @Override // defpackage.xh5
    public final boolean g0() {
        return !(V() instanceof yw4);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.get(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final g getKey() {
        return xj6.f4567h;
    }

    @Override // defpackage.xh5
    public void h(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(H(), null, this);
        }
        E(cancellationException);
    }

    public String i0() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.xh5
    public boolean isActive() {
        Object objV = V();
        return (objV instanceof yw4) && ((yw4) objV).isActive();
    }

    @Override // defpackage.xh5
    public final boolean isCancelled() {
        Object objV = V();
        if (objV instanceof sj1) {
            return true;
        }
        return (objV instanceof mi5) && ((mi5) objV).e();
    }

    public Object k() {
        return N();
    }

    public final void k0(z57 z57Var, Throwable th) {
        z57Var.c(new fu5(4), 4);
        Object objI = z57Var.i();
        objI.getClass();
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.a aVarJ = (kotlinx.coroutines.internal.a) objI; !aVarJ.equals(z57Var); aVarJ = aVarJ.j()) {
            if ((aVarJ instanceof fi5) && ((fi5) aVarJ).p()) {
                try {
                    ((fi5) aVarJ).q(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        nd3.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + aVarJ + " for " + this, th2);
                        Unit unit = Unit.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            X(completionHandlerException);
        }
        G(th);
    }

    @Override // defpackage.xh5
    public final Object m0(Continuation continuation) {
        Object objV;
        do {
            objV = V();
            if (!(objV instanceof yw4)) {
                c.e(continuation.getContext());
                return Unit.a;
            }
        } while (r0(objV) < 0);
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        zz0Var.z(new nz0(c.g(this, new ux8(zz0Var)), 1));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (objS != m55.getCOROUTINE_SUSPENDED()) {
            objS = Unit.a;
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.minusKey(this, gVar);
    }

    public final void p0(fi5 fi5Var) {
        fi5Var.e(new z57());
        do3.u(a, this, fi5Var, fi5Var.j());
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.plus(this, coroutineContext);
    }

    public final void q0(c61 c61Var) {
        b.getClass();
        cy5.a.putObjectVolatile(this, c, c61Var);
    }

    @Override // defpackage.xh5
    public final dx2 r(Function1 function1) {
        return b0(true, new v55(function1));
    }

    public final int r0(Object obj) {
        boolean z = obj instanceof f83;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (z) {
            if (((f83) obj).a) {
                return 0;
            }
            if (!do3.B(atomicReferenceFieldUpdater, this, obj)) {
                return -1;
            }
            o0();
            return 1;
        }
        if (!(obj instanceof fw4)) {
            return 0;
        }
        if (!do3.C(atomicReferenceFieldUpdater, this, obj, ((fw4) obj).b())) {
            return -1;
        }
        o0();
        return 1;
    }

    @Override // defpackage.xh5
    public final boolean start() {
        int iR0;
        do {
            iR0 = r0(V());
            if (iR0 == 0) {
                return false;
            }
        } while (iR0 != 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final Object t0(Object obj, Object obj2) {
        if (!(obj instanceof yw4)) {
            return ki1.d;
        }
        if (((obj instanceof f83) || (obj instanceof fi5)) && !(obj instanceof d61) && !(obj2 instanceof sj1)) {
            yw4 yw4Var = (yw4) obj;
            if (!do3.D(a, this, yw4Var, obj2 instanceof yw4 ? new zw4((yw4) obj2) : obj2)) {
                return ki1.f;
            }
            l0(obj2);
            J(yw4Var, obj2);
            return obj2;
        }
        yw4 yw4Var2 = (yw4) obj;
        z57 z57VarS = S(yw4Var2);
        if (z57VarS == null) {
            return ki1.f;
        }
        mi5 mi5Var = yw4Var2 instanceof mi5 ? (mi5) yw4Var2 : null;
        if (mi5Var == null) {
            mi5Var = new mi5(z57VarS, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (mi5Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = mi5.b;
            if (atomicIntegerFieldUpdater.get(mi5Var) == 1) {
                return ki1.d;
            }
            atomicIntegerFieldUpdater.set(mi5Var, 1);
            if (mi5Var != yw4Var2 && !do3.v(mi5Var, yw4Var2, a, this)) {
                return ki1.f;
            }
            boolean zE = mi5Var.e();
            sj1 sj1Var = obj2 instanceof sj1 ? (sj1) obj2 : null;
            if (sj1Var != null) {
                mi5Var.a(sj1Var.a);
            }
            ?? D = zE ? 0 : mi5Var.d();
            ref$ObjectRef.element = D;
            Unit unit = Unit.a;
            if (D != 0) {
                k0(z57VarS, D);
            }
            d61 d61VarJ0 = j0(z57VarS);
            if (d61VarJ0 != null && w0(mi5Var, d61VarJ0, obj2)) {
                return ki1.e;
            }
            z57VarS.c(new fu5(2), 2);
            d61 d61VarJ1 = j0(z57VarS);
            return (d61VarJ1 == null || !w0(mi5Var, d61VarJ1, obj2)) ? L(mi5Var, obj2) : ki1.e;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(i0() + '{' + s0(V()) + '}');
        sb.append('@');
        sb.append(r32.p(this));
        return sb.toString();
    }

    public final boolean w0(mi5 mi5Var, d61 d61Var, Object obj) {
        while (d61Var.f2592h.b0(false, new li5(this, mi5Var, d61Var, obj)) == b67.a) {
            d61Var = j0(d61Var);
            if (d61Var == null) {
                return false;
            }
        }
        return true;
    }

    public void z(Object obj) {
        y(obj);
    }

    public void o0() {
    }

    public void X(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public void l0(Object obj) {
    }

    public void y(Object obj) {
    }
}
