package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.channels.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class et0 implements elb {
    public Object a = ft0.p;
    public zz0 b;
    public final /* synthetic */ a c;

    public et0(a aVar) {
        this.c = aVar;
    }

    public static final void a(et0 et0Var) {
        zz0 zz0Var = et0Var.b;
        zz0Var.getClass();
        et0Var.b = null;
        et0Var.a = ft0.l;
        Throwable thS = et0Var.c.s();
        if (thS == null) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(Boolean.FALSE));
        } else {
            px8 px8Var2 = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(thS)));
        }
    }

    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        u41 u41VarQ;
        Object obj = this.a;
        boolean z = true;
        if (obj == ft0.p || obj == ft0.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a.g;
            a aVar = this.c;
            u41 u41Var = (u41) atomicReferenceFieldUpdater.get(aVar);
            while (true) {
                if (aVar.t()) {
                    this.a = ft0.l;
                    Throwable thS = aVar.s();
                    if (thS == null) {
                        z = false;
                        break;
                    }
                    int i2 = tt9.a;
                    throw thS;
                }
                long andIncrement = a.c.getAndIncrement(aVar);
                long j = ft0.b;
                long j2 = andIncrement / j;
                int i3 = (int) (andIncrement % j);
                if (u41Var.e != j2) {
                    u41VarQ = aVar.q(j2, u41Var);
                    if (u41VarQ == null) {
                        continue;
                    }
                } else {
                    u41VarQ = u41Var;
                }
                Object objP = aVar.P(u41VarQ, i3, andIncrement, null);
                ra2 ra2Var = ft0.m;
                if (objP == ra2Var) {
                    j2b.h("unreachable");
                    return null;
                }
                ra2 ra2Var2 = ft0.o;
                if (objP != ra2Var2) {
                    if (objP != ft0.n) {
                        u41VarQ.b();
                        this.a = objP;
                        break;
                    }
                    a aVar2 = this.c;
                    zz0 zz0VarZ = abc.z(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
                    try {
                        this.b = zz0VarZ;
                        Object objP2 = aVar2.P(u41VarQ, i3, andIncrement, this);
                        if (objP2 != ra2Var) {
                            if (objP2 == ra2Var2) {
                                if (andIncrement < aVar2.y()) {
                                    u41VarQ.b();
                                }
                                u41 u41Var2 = (u41) a.g.get(aVar2);
                                while (true) {
                                    if (aVar2.t()) {
                                        a(this);
                                        break;
                                    }
                                    long andIncrement2 = a.c.getAndIncrement(aVar2);
                                    long j3 = ft0.b;
                                    long j4 = andIncrement2 / j3;
                                    int i4 = (int) (andIncrement2 % j3);
                                    if (u41Var2.e != j4) {
                                        u41 u41VarQ2 = aVar2.q(j4, u41Var2);
                                        if (u41VarQ2 != null) {
                                            u41Var2 = u41VarQ2;
                                        }
                                    }
                                    Object objP3 = aVar2.P(u41Var2, i4, andIncrement2, this);
                                    if (objP3 == ft0.m) {
                                        c(u41Var2, i4);
                                        break;
                                    }
                                    if (objP3 == ft0.o) {
                                        if (andIncrement2 < aVar2.y()) {
                                            u41Var2.b();
                                        }
                                    } else {
                                        if (objP3 == ft0.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        u41Var2.b();
                                        this.a = objP3;
                                        this.b = null;
                                    }
                                }
                            } else {
                                u41VarQ.b();
                                this.a = objP2;
                                this.b = null;
                            }
                            zz0VarZ.w(Boxing.boxBoolean(true), null);
                            break;
                        }
                        c(u41VarQ, i3);
                        Object objS = zz0VarZ.s();
                        if (objS == m55.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
                        }
                        return objS;
                    } catch (Throwable th) {
                        zz0VarZ.D();
                        throw th;
                    }
                }
                if (andIncrement < aVar.y()) {
                    u41VarQ.b();
                }
                u41Var = u41VarQ;
            }
        }
        return Boxing.boxBoolean(z);
    }

    @Override // defpackage.elb
    public final void c(ca9 ca9Var, int i2) {
        zz0 zz0Var = this.b;
        if (zz0Var != null) {
            zz0Var.c(ca9Var, i2);
        }
    }

    public final Object d() throws Throwable {
        Object obj = this.a;
        ra2 ra2Var = ft0.p;
        if (obj == ra2Var) {
            j2b.h("`hasNext()` has not been invoked");
            return null;
        }
        this.a = ra2Var;
        if (obj != ft0.l) {
            return obj;
        }
        Throwable thU = this.c.u();
        int i2 = tt9.a;
        throw thU;
    }
}
