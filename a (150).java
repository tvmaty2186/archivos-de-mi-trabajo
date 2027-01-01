package androidx.room.coroutines;

import defpackage.c33;
import defpackage.cn1;
import defpackage.d33;
import defpackage.dn1;
import defpackage.fn1;
import defpackage.hn1;
import defpackage.j2b;
import defpackage.j8c;
import defpackage.ki1;
import defpackage.kn1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.nd3;
import defpackage.qd0;
import defpackage.rv;
import defpackage.wba;
import defpackage.zg0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements fn1 {
    public final e a;
    public final e b;
    public final dn1 c;
    public final ThreadLocal d;
    public final AtomicBoolean e;
    public final long f;
    public final int g;

    public a(final j8c j8cVar, final String str, int i2) {
        str.getClass();
        this.c = new dn1();
        this.d = new ThreadLocal();
        final int i3 = 0;
        this.e = new AtomicBoolean(false);
        c33 c33Var = d33.b;
        this.f = rv.p0(30, DurationUnit.SECONDS);
        this.g = 2;
        if (i2 <= 0) {
            zg0.p("Maximum number of readers must be greater than 0");
            throw null;
        }
        this.a = new e(i2, new Function0() { // from class: gn1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                String str2 = str;
                j8c j8cVar2 = j8cVar;
                switch (i4) {
                    case 0:
                        g29 g29VarOpen = j8cVar2.open(str2);
                        l8c.h("PRAGMA query_only = 1", g29VarOpen);
                        return g29VarOpen;
                    default:
                        return j8cVar2.open(str2);
                }
            }
        });
        final int i4 = 1;
        this.b = new e(1, new Function0() { // from class: gn1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                String str2 = str;
                j8c j8cVar2 = j8cVar;
                switch (i5) {
                    case 0:
                        g29 g29VarOpen = j8cVar2.open(str2);
                        l8c.h("PRAGMA query_only = 1", g29VarOpen);
                        return g29VarOpen;
                    default:
                        return j8cVar2.open(str2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #4 {all -> 0x007e, blocks: (B:23:0x0077, B:64:0x0131, B:69:0x0149, B:71:0x0154, B:84:0x01ad, B:85:0x01b4), top: B:113:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185  */
    /* JADX WARN: Code duplicated, block: B:77:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0199  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #4 {all -> 0x007e, blocks: (B:23:0x0077, B:64:0x0131, B:69:0x0149, B:71:0x0154, B:84:0x01ad, B:85:0x01b4), top: B:113:0x0077 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, androidx.room.coroutines.f] */
    @Override // defpackage.fn1
    public final Object X(boolean z, Function2 function2, Continuation continuation) throws Throwable {
        ConnectionPoolImpl$useConnection$1 connectionPoolImpl$useConnection$1;
        Throwable th;
        e eVar;
        Ref$ObjectRef ref$ObjectRef;
        ThreadLocal threadLocal;
        e eVar2;
        boolean z2;
        CoroutineContext coroutineContext;
        dn1 dn1Var;
        Function2 function3;
        Ref$ObjectRef ref$ObjectRef2;
        boolean z3;
        T t;
        Ref$ObjectRef ref$ObjectRef3;
        f fVar;
        kn1 kn1Var;
        if (continuation instanceof ConnectionPoolImpl$useConnection$1) {
            connectionPoolImpl$useConnection$1 = (ConnectionPoolImpl$useConnection$1) continuation;
            int i2 = connectionPoolImpl$useConnection$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                connectionPoolImpl$useConnection$1.label = i2 - Integer.MIN_VALUE;
            } else {
                connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, continuation);
            }
        } else {
            connectionPoolImpl$useConnection$1 = new ConnectionPoolImpl$useConnection$1(this, continuation);
        }
        Object objS = connectionPoolImpl$useConnection$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = connectionPoolImpl$useConnection$1.label;
        ThreadLocal threadLocal2 = this.d;
        e eVar3 = this.b;
        e eVar4 = this.a;
        dn1 dn1Var2 = this.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            if (this.e.get()) {
                l8c.x(21, "Connection pool is closed");
                throw null;
            }
            f fVar2 = (f) threadLocal2.get();
            if (fVar2 == null) {
                cn1 cn1Var = (cn1) connectionPoolImpl$useConnection$1.getContext().get(dn1Var2);
                fVar2 = cn1Var != null ? cn1Var.b : null;
            }
            if (fVar2 == null) {
                e eVar5 = z ? eVar4 : eVar3;
                Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                try {
                    CoroutineContext context = connectionPoolImpl$useConnection$1.getContext();
                    long j = this.f;
                    threadLocal = threadLocal2;
                    hn1 hn1Var = new hn1(this, z, 0);
                    connectionPoolImpl$useConnection$1.L$0 = function2;
                    connectionPoolImpl$useConnection$1.L$1 = eVar5;
                    connectionPoolImpl$useConnection$1.L$2 = ref$ObjectRef4;
                    connectionPoolImpl$useConnection$1.L$3 = context;
                    connectionPoolImpl$useConnection$1.L$4 = ref$ObjectRef4;
                    connectionPoolImpl$useConnection$1.L$5 = dn1Var2;
                    connectionPoolImpl$useConnection$1.Z$0 = z;
                    connectionPoolImpl$useConnection$1.label = 3;
                    Object objB = eVar5.b(j, hn1Var, connectionPoolImpl$useConnection$1);
                    if (objB != coroutine_suspended) {
                        eVar2 = eVar5;
                        ref$ObjectRef = ref$ObjectRef4;
                        objS = objB;
                        z2 = z;
                        coroutineContext = context;
                        dn1Var = dn1Var2;
                        function3 = function2;
                        ref$ObjectRef2 = ref$ObjectRef;
                        kn1 kn1Var2 = (kn1) objS;
                        kn1Var2.getClass();
                        coroutineContext.getClass();
                        kn1Var2.c = coroutineContext;
                        kn1Var2.d = new Throwable();
                        if (eVar4 == eVar3) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        ref$ObjectRef2.element = new f(dn1Var, kn1Var2, z3);
                        t = ref$ObjectRef.element;
                        if (t != 0) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        f fVar3 = (f) t;
                        cn1 cn1Var2 = new cn1(dn1Var2, fVar3);
                        threadLocal.getClass();
                        CoroutineContext coroutineContextPlus = kotlin.coroutines.f.plus(cn1Var2, new wba(fVar3, threadLocal));
                        ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$4 = new ConnectionPoolImpl$useConnection$4(function3, ref$ObjectRef, null);
                        connectionPoolImpl$useConnection$1.L$0 = eVar2;
                        connectionPoolImpl$useConnection$1.L$1 = ref$ObjectRef;
                        connectionPoolImpl$useConnection$1.L$2 = null;
                        connectionPoolImpl$useConnection$1.L$3 = null;
                        connectionPoolImpl$useConnection$1.L$4 = null;
                        connectionPoolImpl$useConnection$1.L$5 = null;
                        connectionPoolImpl$useConnection$1.label = 4;
                        objS = ki1.S(coroutineContextPlus, connectionPoolImpl$useConnection$4, connectionPoolImpl$useConnection$1);
                        if (objS != coroutine_suspended) {
                            ref$ObjectRef3 = ref$ObjectRef;
                            eVar = eVar2;
                            fVar = (f) ref$ObjectRef3.element;
                            if (fVar != null) {
                                kn1Var = fVar.b;
                                if (fVar.e.compareAndSet(false, true)) {
                                    l8c.h("ROLLBACK TRANSACTION", kn1Var);
                                }
                                kn1Var.c = null;
                                kn1Var.d = null;
                                eVar.e(kn1Var);
                            }
                            return objS;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    eVar = eVar5;
                    ref$ObjectRef = ref$ObjectRef4;
                }
            } else {
                if (!z && fVar2.c) {
                    l8c.x(1, "Cannot upgrade connection from reader to writer");
                    throw null;
                }
                if (connectionPoolImpl$useConnection$1.getContext().get(dn1Var2) == null) {
                    cn1 cn1Var3 = new cn1(dn1Var2, fVar2);
                    threadLocal2.getClass();
                    CoroutineContext coroutineContextPlus2 = kotlin.coroutines.f.plus(cn1Var3, new wba(fVar2, threadLocal2));
                    ConnectionPoolImpl$useConnection$2 connectionPoolImpl$useConnection$2 = new ConnectionPoolImpl$useConnection$2(function2, fVar2, null);
                    connectionPoolImpl$useConnection$1.label = 1;
                    Object objS2 = ki1.S(coroutineContextPlus2, connectionPoolImpl$useConnection$2, connectionPoolImpl$useConnection$1);
                    if (objS2 != coroutine_suspended) {
                        return objS2;
                    }
                } else {
                    connectionPoolImpl$useConnection$1.label = 2;
                    Object objInvoke = function2.invoke(fVar2, connectionPoolImpl$useConnection$1);
                    if (objInvoke != coroutine_suspended) {
                        return objInvoke;
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            kotlin.b.b(objS);
            return objS;
        }
        if (i3 == 2) {
            kotlin.b.b(objS);
            return objS;
        }
        if (i3 == 3) {
            z2 = connectionPoolImpl$useConnection$1.Z$0;
            dn1Var = (dn1) connectionPoolImpl$useConnection$1.L$5;
            ref$ObjectRef2 = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.L$4;
            coroutineContext = (CoroutineContext) connectionPoolImpl$useConnection$1.L$3;
            ref$ObjectRef = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.L$2;
            eVar2 = (e) connectionPoolImpl$useConnection$1.L$1;
            function3 = (Function2) connectionPoolImpl$useConnection$1.L$0;
            try {
                kotlin.b.b(objS);
                threadLocal = threadLocal2;
                kn1 kn1Var3 = (kn1) objS;
                kn1Var3.getClass();
                coroutineContext.getClass();
                kn1Var3.c = coroutineContext;
                kn1Var3.d = new Throwable();
                if (eVar4 == eVar3 && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ref$ObjectRef2.element = new f(dn1Var, kn1Var3, z3);
                t = ref$ObjectRef.element;
                if (t != 0) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                f fVar4 = (f) t;
                cn1 cn1Var4 = new cn1(dn1Var2, fVar4);
                threadLocal.getClass();
                CoroutineContext coroutineContextPlus3 = kotlin.coroutines.f.plus(cn1Var4, new wba(fVar4, threadLocal));
                ConnectionPoolImpl$useConnection$4 connectionPoolImpl$useConnection$5 = new ConnectionPoolImpl$useConnection$4(function3, ref$ObjectRef, null);
                connectionPoolImpl$useConnection$1.L$0 = eVar2;
                connectionPoolImpl$useConnection$1.L$1 = ref$ObjectRef;
                connectionPoolImpl$useConnection$1.L$2 = null;
                connectionPoolImpl$useConnection$1.L$3 = null;
                connectionPoolImpl$useConnection$1.L$4 = null;
                connectionPoolImpl$useConnection$1.L$5 = null;
                connectionPoolImpl$useConnection$1.label = 4;
                objS = ki1.S(coroutineContextPlus3, connectionPoolImpl$useConnection$5, connectionPoolImpl$useConnection$1);
                if (objS != coroutine_suspended) {
                    ref$ObjectRef3 = ref$ObjectRef;
                    eVar = eVar2;
                    fVar = (f) ref$ObjectRef3.element;
                    if (fVar != null) {
                        kn1Var = fVar.b;
                        if (fVar.e.compareAndSet(false, true)) {
                            l8c.h("ROLLBACK TRANSACTION", kn1Var);
                        }
                        kn1Var.c = null;
                        kn1Var.d = null;
                        eVar.e(kn1Var);
                    }
                    return objS;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                eVar = eVar2;
            }
        } else {
            if (i3 != 4) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef3 = (Ref$ObjectRef) connectionPoolImpl$useConnection$1.L$1;
            eVar = (e) connectionPoolImpl$useConnection$1.L$0;
            try {
                kotlin.b.b(objS);
                fVar = (f) ref$ObjectRef3.element;
                if (fVar != null) {
                    kn1Var = fVar.b;
                    if (fVar.e.compareAndSet(false, true) && kn1Var.a.u()) {
                        l8c.h("ROLLBACK TRANSACTION", kn1Var);
                    }
                    kn1Var.c = null;
                    kn1Var.d = null;
                    eVar.e(kn1Var);
                }
                return objS;
            } catch (Throwable th4) {
                ref$ObjectRef = ref$ObjectRef3;
                th = th4;
            }
        }
        try {
            throw th;
        } catch (Throwable th5) {
            try {
                f fVar5 = (f) ref$ObjectRef.element;
                if (fVar5 == null) {
                    throw th5;
                }
                kn1 kn1Var4 = fVar5.b;
                if (fVar5.e.compareAndSet(false, true) && kn1Var4.a.u()) {
                    l8c.h("ROLLBACK TRANSACTION", kn1Var4);
                }
                kn1 kn1Var5 = fVar5.b;
                kn1Var5.c = null;
                kn1Var5.d = null;
                eVar.e(kn1Var5);
                throw th5;
            } catch (Throwable th6) {
                nd3.a(th, th6);
                throw th5;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.e.compareAndSet(false, true)) {
            this.a.c();
            this.b.c();
        }
    }

    public a(j8c j8cVar) {
        this.c = new dn1();
        this.d = new ThreadLocal();
        this.e = new AtomicBoolean(false);
        c33 c33Var = d33.b;
        this.f = rv.p0(30, DurationUnit.SECONDS);
        this.g = 2;
        e eVar = new e(1, new qd0(j8cVar, 23));
        this.a = eVar;
        this.b = eVar;
    }
}
