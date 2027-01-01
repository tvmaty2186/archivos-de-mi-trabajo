package kotlinx.coroutines.selects;

import defpackage.c94;
import defpackage.ca9;
import defpackage.cy5;
import defpackage.elb;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.l57;
import defpackage.m55;
import defpackage.o52;
import defpackage.oa9;
import defpackage.oz0;
import defpackage.pa9;
import defpackage.ra2;
import defpackage.xz0;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.d;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements oz0, pa9, elb {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "state$volatile");
    public static final /* synthetic */ long g = cy5.a.objectFieldOffset(a.class.getDeclaredField("state$volatile"));
    public final CoroutineContext a;
    public Object c;
    private volatile /* synthetic */ Object state$volatile = c94.f419i;
    public ArrayList b = new ArrayList(2);
    public int d = -1;
    public Object e = c94.l;

    public a(CoroutineContext coroutineContext) {
        this.a = coroutineContext;
    }

    @Override // defpackage.oz0
    public final void a(Throwable th) {
        a aVar;
        while (true) {
            f.getClass();
            Unsafe unsafe = cy5.a;
            long j = g;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == c94.j) {
                return;
            }
            ra2 ra2Var = c94.k;
            while (true) {
                Unsafe unsafe2 = cy5.a;
                aVar = this;
                if (unsafe2.compareAndSwapObject(aVar, g, objectVolatile, ra2Var)) {
                    ArrayList arrayList = aVar.b;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((oa9) obj).a();
                    }
                    aVar.e = c94.l;
                    aVar.b = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(aVar, j) != objectVolatile) {
                    break;
                } else {
                    this = aVar;
                }
            }
            this = aVar;
        }
    }

    public final void b(oa9 oa9Var) {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            oa9 oa9Var2 = (oa9) obj;
            if (oa9Var2 != oa9Var) {
                oa9Var2.a();
            }
        }
        ra2 ra2Var = c94.j;
        f.getClass();
        cy5.a.putObjectVolatile(this, g, ra2Var);
        this.e = c94.l;
        this.b = null;
    }

    @Override // defpackage.elb
    public final void c(ca9 ca9Var, int i2) {
        this.c = ca9Var;
        this.d = i2;
    }

    public final Object d(ContinuationImpl continuationImpl) {
        f.getClass();
        Object objectVolatile = cy5.a.getObjectVolatile(this, g);
        objectVolatile.getClass();
        oa9 oa9Var = (oa9) objectVolatile;
        Object obj = this.e;
        b(oa9Var);
        return ((Function2) oa9Var.d).invoke(oa9Var.c.invoke(oa9Var.a, null, obj), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i2 = selectImplementation$doSelectSuspend$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i2 - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object obj = selectImplementation$doSelectSuspend$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = selectImplementation$doSelectSuspend$1.label;
        if (i3 == 0) {
            b.b(obj);
            selectImplementation$doSelectSuspend$1.L$0 = this;
            selectImplementation$doSelectSuspend$1.label = 1;
            if (l(selectImplementation$doSelectSuspend$1) != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = (a) selectImplementation$doSelectSuspend$1.L$0;
        b.b(obj);
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        Object objD = this.d(selectImplementation$doSelectSuspend$1);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }

    public final oa9 f(Object obj) {
        Object obj2;
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i2);
            i2++;
        } while (((oa9) obj2).a != obj);
        oa9 oa9Var = (oa9) obj2;
        if (oa9Var != null) {
            return oa9Var;
        }
        o52.h("Clause with object ", obj, " is not found");
        return null;
    }

    public final boolean g() {
        f.getClass();
        return cy5.a.getObjectVolatile(this, g) instanceof oa9;
    }

    public final void h(oa9 oa9Var, boolean z) {
        d dVar = oa9Var.a;
        f.getClass();
        Unsafe unsafe = cy5.a;
        long j = g;
        if (unsafe.getObjectVolatile(this, j) instanceof oa9) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.b;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((oa9) obj).a == dVar) {
                        l57.q(dVar, "Cannot use select clauses on the same object: ");
                        return;
                    }
                }
            }
        }
        oa9Var.b.invoke(dVar, this, null);
        if (this.e != c94.l) {
            cy5.a.putObjectVolatile(this, j, oa9Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.b;
            arrayList2.getClass();
            arrayList2.add(oa9Var);
        }
        oa9Var.e = this.c;
        oa9Var.f = this.d;
        this.c = null;
        this.d = -1;
    }

    public final boolean i(Object obj, Object obj2) {
        return k(obj, obj2) == 0;
    }

    public final TrySelectDetailedResult j(kotlinx.coroutines.channels.a aVar, Unit unit) {
        int iK = k(aVar, unit);
        if (iK == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (iK == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (iK == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (iK == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        gx8.e(iK, "Unexpected internal result: ");
        return null;
    }

    public final int k(Object obj, Object obj2) {
        a aVar;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            f.getClass();
            Unsafe unsafe3 = cy5.a;
            long j = g;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof xz0) {
                oa9 oa9VarF = this.f(obj);
                if (oa9VarF == null) {
                    continue;
                } else {
                    while (true) {
                        Unsafe unsafe4 = cy5.a;
                        aVar = this;
                        if (unsafe4.compareAndSwapObject(aVar, g, objectVolatile, oa9VarF)) {
                            xz0 xz0Var = (xz0) objectVolatile;
                            aVar.e = obj2;
                            ra2 ra2VarU = xz0Var.u(Unit.a, null);
                            if (ra2VarU == null) {
                                aVar.e = c94.l;
                                return 2;
                            }
                            xz0Var.q(ra2VarU);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(aVar, j) != objectVolatile) {
                            break;
                        }
                        this = aVar;
                    }
                }
            } else {
                aVar = this;
                if (Intrinsics.b(objectVolatile, c94.j) || (objectVolatile instanceof oa9)) {
                    return 3;
                }
                if (Intrinsics.b(objectVolatile, c94.k)) {
                    return 2;
                }
                if (Intrinsics.b(objectVolatile, c94.f419i)) {
                    List listB = kotlin.collections.a.b(obj);
                    do {
                        unsafe2 = cy5.a;
                        if (unsafe2.compareAndSwapObject(aVar, g, objectVolatile, listB)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(aVar, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        o52.g(objectVolatile, "Unexpected state: ");
                        return 0;
                    }
                    ArrayList arrayListC0 = CollectionsKt.c0((Collection) objectVolatile, obj);
                    do {
                        unsafe = cy5.a;
                        if (unsafe.compareAndSwapObject(aVar, g, objectVolatile, arrayListC0)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(aVar, j) == objectVolatile);
                }
            }
            this = aVar;
        }
    }

    public final Object l(Continuation continuation) throws DispatchException {
        zz0 zz0Var;
        Unsafe unsafe;
        zz0 zz0Var2 = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var2.v();
        loop0: while (true) {
            f.getClass();
            Unsafe unsafe2 = cy5.a;
            long j = g;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            zz0 zz0Var3 = zz0Var2;
            ra2 ra2Var = c94.f419i;
            if (objectVolatile == ra2Var) {
                zz0 zz0Var4 = zz0Var3;
                while (true) {
                    Unsafe unsafe3 = cy5.a;
                    zz0Var = zz0Var4;
                    if (unsafe3.compareAndSwapObject(this, g, objectVolatile, zz0Var4)) {
                        zz0Var.z(this);
                        break loop0;
                    }
                    if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                        break;
                    }
                    zz0Var4 = zz0Var;
                }
                zz0Var2 = zz0Var;
            } else {
                zz0Var = zz0Var3;
                if (!(objectVolatile instanceof List)) {
                    if (objectVolatile instanceof oa9) {
                        zz0Var.w(Unit.a, null);
                        break;
                    }
                    o52.g(objectVolatile, "unexpected state: ");
                    return null;
                }
                do {
                    unsafe = cy5.a;
                    if (unsafe.compareAndSwapObject(this, g, objectVolatile, ra2Var)) {
                        Iterator it = ((Iterable) objectVolatile).iterator();
                        while (it.hasNext()) {
                            oa9 oa9VarF = f(it.next());
                            oa9VarF.getClass();
                            oa9VarF.e = null;
                            oa9VarF.f = -1;
                            h(oa9VarF, true);
                        }
                        break;
                    }
                } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                zz0Var2 = zz0Var;
            }
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}
