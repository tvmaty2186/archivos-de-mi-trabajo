package androidx.work.impl;

import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.d;
import androidx.work.impl.e;
import defpackage.avb;
import defpackage.b4a;
import defpackage.c3a;
import defpackage.cd1;
import defpackage.cf2;
import defpackage.cv5;
import defpackage.dv9;
import defpackage.dy0;
import defpackage.e09;
import defpackage.evb;
import defpackage.f49;
import defpackage.fv5;
import defpackage.fvb;
import defpackage.gv5;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.js1;
import defpackage.jvb;
import defpackage.kc2;
import defpackage.ki1;
import defpackage.l55;
import defpackage.m55;
import defpackage.my4;
import defpackage.ns1;
import defpackage.ny4;
import defpackage.pa2;
import defpackage.py5;
import defpackage.q5a;
import defpackage.rl7;
import defpackage.rv;
import defpackage.ry0;
import defpackage.sub;
import defpackage.tm1;
import defpackage.tvb;
import defpackage.uvb;
import defpackage.vub;
import defpackage.vvb;
import defpackage.vy5;
import defpackage.w78;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.xz8;
import defpackage.yh5;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public final evb a;
    public final Context b;
    public final String c;
    public final rl7 d;
    public final vub e;
    public final tm1 f;
    public final b4a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w78 f283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WorkDatabase f284i;
    public final fvb j;
    public final cf2 k;
    public final ArrayList l;
    public final String m;
    public final yh5 n;

    public d(dy0 dy0Var) {
        evb evbVar = (evb) dy0Var.e;
        this.a = evbVar;
        this.b = (Context) dy0Var.g;
        String str = evbVar.a;
        this.c = str;
        this.d = (rl7) dy0Var.f2649h;
        this.e = (vub) dy0Var.b;
        tm1 tm1Var = (tm1) dy0Var.a;
        this.f = tm1Var;
        this.g = tm1Var.d;
        this.f283h = (w78) dy0Var.c;
        WorkDatabase workDatabase = (WorkDatabase) dy0Var.d;
        this.f284i = workDatabase;
        this.j = workDatabase.workSpecDao();
        this.k = workDatabase.dependencyDao();
        ArrayList arrayList = (ArrayList) dy0Var.f;
        this.l = arrayList;
        this.m = dv9.l(js1.o("Work [ id=", str, ", tags={ "), CollectionsKt.U(arrayList, ",", null, null, null, 62), " } ]");
        this.n = kotlinx.coroutines.c.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public static final Object a(d dVar, ContinuationImpl continuationImpl) {
        WorkerWrapper$runWorker$1 workerWrapper$runWorker$1;
        my4 my4Var;
        androidx.work.a aVarA;
        final d dVar2 = dVar;
        String str = dVar2.c;
        vub vubVar = dVar2.e;
        WorkDatabase workDatabase = dVar2.f284i;
        tm1 tm1Var = dVar2.f;
        xj6 xj6Var = tm1Var.n;
        evb evbVar = dVar2.a;
        if (continuationImpl instanceof WorkerWrapper$runWorker$1) {
            workerWrapper$runWorker$1 = (WorkerWrapper$runWorker$1) continuationImpl;
            int i2 = workerWrapper$runWorker$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workerWrapper$runWorker$1.label = i2 - Integer.MIN_VALUE;
            } else {
                workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(dVar2, continuationImpl);
            }
        } else {
            workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(dVar2, continuationImpl);
        }
        Object objS = workerWrapper$runWorker$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = workerWrapper$runWorker$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objS);
                kc2 kc2Var = tm1Var.e;
                xj6Var.getClass();
                final boolean zV = rv.V();
                final String str2 = evbVar.x;
                String str3 = evbVar.c;
                String str4 = evbVar.d;
                if (zV && str2 != null) {
                    int iHashCode = evbVar.hashCode();
                    xj6Var.getClass();
                    rv.e(iHashCode, str2);
                }
                final int i4 = 0;
                Boolean bool = (Boolean) workDatabase.runInTransaction(new Callable(dVar2) { // from class: svb
                    public final /* synthetic */ d b;

                    {
                        this.b = dVar2;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z;
                        int i5 = i4;
                        d dVar3 = this.b;
                        switch (i5) {
                            case 0:
                                evb evbVar2 = dVar3.a;
                                WorkInfo$State workInfo$State = evbVar2.b;
                                WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
                                if (workInfo$State != workInfo$State2) {
                                    String str5 = e.a;
                                    vy5.c().getClass();
                                    return Boolean.TRUE;
                                }
                                if (evbVar2.j() || (evbVar2.b == workInfo$State2 && evbVar2.k > 0)) {
                                    dVar3.g.getClass();
                                    if (System.currentTimeMillis() < evbVar2.a()) {
                                        vy5 vy5VarC = vy5.c();
                                        String str6 = e.a;
                                        vy5VarC.getClass();
                                        return Boolean.TRUE;
                                    }
                                }
                                return Boolean.FALSE;
                            default:
                                fvb fvbVar = dVar3.j;
                                String str7 = dVar3.c;
                                jvb jvbVar = (jvb) fvbVar;
                                if (jvbVar.g(str7) == WorkInfo$State.ENQUEUED) {
                                    jvbVar.n(WorkInfo$State.RUNNING, str7);
                                    WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                                    workDatabase_Impl.assertNotSuspendingTransaction();
                                    q5a q5aVar = jvbVar.j;
                                    c3a c3aVarA = q5aVar.a();
                                    z = true;
                                    c3aVarA.t(1, str7);
                                    try {
                                        workDatabase_Impl.beginTransaction();
                                        try {
                                            c3aVarA.x();
                                            workDatabase_Impl.setTransactionSuccessful();
                                            workDatabase_Impl.endTransaction();
                                            q5aVar.c(c3aVarA);
                                            jvbVar.o(-256, str7);
                                        } catch (Throwable th) {
                                            workDatabase_Impl.endTransaction();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        q5aVar.c(c3aVarA);
                                        throw th2;
                                    }
                                } else {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                });
                bool.getClass();
                if (bool.booleanValue()) {
                    return new vvb();
                }
                if (evbVar.j()) {
                    aVarA = evbVar.e;
                    coroutine_suspended = coroutine_suspended;
                } else {
                    tm1Var.f.getClass();
                    str4.getClass();
                    String str5 = ny4.a;
                    try {
                        Object objNewInstance = Class.forName(str4).getDeclaredConstructor(null).newInstance(null);
                        objNewInstance.getClass();
                        my4Var = (my4) objNewInstance;
                    } catch (Exception e) {
                        vy5.c().b(ny4.a, "Trouble instantiating ".concat(str4), e);
                        my4Var = null;
                    }
                    if (my4Var == null) {
                        vy5.c().a(e.a, "Could not create Input Merger ".concat(str4));
                        return new tvb();
                    }
                    List listB = kotlin.collections.a.b(evbVar.e);
                    jvb jvbVar = (jvb) dVar2.j;
                    jvbVar.getClass();
                    e09 e09VarA = e09.a(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    e09VarA.t(1, str);
                    WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                    workDatabase_Impl.assertNotSuspendingTransaction();
                    Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
                    try {
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(androidx.work.a.a(cursorQuery.getBlob(0)));
                        }
                        cursorQuery.close();
                        e09VarA.release();
                        aVarA = my4Var.a(CollectionsKt.b0(arrayList, listB));
                    } catch (Throwable th) {
                        cursorQuery.close();
                        e09VarA.release();
                        throw th;
                    }
                }
                UUID uuidFromString = UUID.fromString(str);
                ArrayList arrayList2 = dVar2.l;
                rl7 rl7Var = dVar2.d;
                int i5 = evbVar.k;
                ExecutorService executorService = tm1Var.a;
                pa2 pa2Var = tm1Var.b;
                WorkerWrapper$runWorker$1 workerWrapper$runWorker$2 = workerWrapper$runWorker$1;
                avb avbVar = new avb(workDatabase, vubVar);
                sub subVar = new sub(workDatabase, dVar2.f283h, vubVar);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.a = uuidFromString;
                workerParameters.b = aVarA;
                workerParameters.c = new HashSet(arrayList2);
                workerParameters.d = rl7Var;
                workerParameters.e = i5;
                workerParameters.f = executorService;
                workerParameters.g = pa2Var;
                workerParameters.f279h = vubVar;
                workerParameters.f280i = kc2Var;
                workerParameters.j = avbVar;
                workerParameters.k = subVar;
                try {
                    final gv5 gv5VarA = kc2Var.a(dVar2.b, str3, workerParameters);
                    gv5VarA.setUsed();
                    CoroutineContext.Element element = workerWrapper$runWorker$2.getContext().get(xj6.f4567h);
                    element.getClass();
                    xh5 xh5Var = (xh5) element;
                    xh5Var.r(new Function1<Throwable, Unit>() { // from class: androidx.work.impl.WorkerWrapper$runWorker$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(Throwable th2) {
                            String str6;
                            if (th2 instanceof WorkerStoppedException) {
                                gv5VarA.stop(((WorkerStoppedException) th2).getReason());
                            }
                            if (!zV || (str6 = str2) == null) {
                                return;
                            }
                            d dVar3 = dVar2;
                            xj6 xj6Var2 = dVar3.f.n;
                            int iHashCode2 = dVar3.a.hashCode();
                            xj6Var2.getClass();
                            rv.F(iHashCode2, str6);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Throwable) obj);
                            return Unit.a;
                        }
                    });
                    final int i6 = 1;
                    Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable(dVar2) { // from class: svb
                        public final /* synthetic */ d b;

                        {
                            this.b = dVar2;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            boolean z;
                            int i7 = i6;
                            d dVar3 = this.b;
                            switch (i7) {
                                case 0:
                                    evb evbVar2 = dVar3.a;
                                    WorkInfo$State workInfo$State = evbVar2.b;
                                    WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
                                    if (workInfo$State != workInfo$State2) {
                                        String str6 = e.a;
                                        vy5.c().getClass();
                                        return Boolean.TRUE;
                                    }
                                    if (evbVar2.j() || (evbVar2.b == workInfo$State2 && evbVar2.k > 0)) {
                                        dVar3.g.getClass();
                                        if (System.currentTimeMillis() < evbVar2.a()) {
                                            vy5 vy5VarC = vy5.c();
                                            String str7 = e.a;
                                            vy5VarC.getClass();
                                            return Boolean.TRUE;
                                        }
                                    }
                                    return Boolean.FALSE;
                                default:
                                    fvb fvbVar = dVar3.j;
                                    String str8 = dVar3.c;
                                    jvb jvbVar2 = (jvb) fvbVar;
                                    if (jvbVar2.g(str8) == WorkInfo$State.ENQUEUED) {
                                        jvbVar2.n(WorkInfo$State.RUNNING, str8);
                                        WorkDatabase_Impl workDatabase_Impl2 = jvbVar2.a;
                                        workDatabase_Impl2.assertNotSuspendingTransaction();
                                        q5a q5aVar = jvbVar2.j;
                                        c3a c3aVarA = q5aVar.a();
                                        z = true;
                                        c3aVarA.t(1, str8);
                                        try {
                                            workDatabase_Impl2.beginTransaction();
                                            try {
                                                c3aVarA.x();
                                                workDatabase_Impl2.setTransactionSuccessful();
                                                workDatabase_Impl2.endTransaction();
                                                q5aVar.c(c3aVarA);
                                                jvbVar2.o(-256, str8);
                                            } catch (Throwable th2) {
                                                workDatabase_Impl2.endTransaction();
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            q5aVar.c(c3aVarA);
                                            throw th3;
                                        }
                                    } else {
                                        z = false;
                                    }
                                    return Boolean.valueOf(z);
                            }
                        }
                    });
                    objRunInTransaction.getClass();
                    if (!((Boolean) objRunInTransaction).booleanValue()) {
                        return new vvb();
                    }
                    if (xh5Var.isCancelled()) {
                        return new vvb();
                    }
                    f49 f49Var = vubVar.d;
                    f49Var.getClass();
                    ns1 ns1VarB = xz8.B(f49Var);
                    WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1 = new WorkerWrapper$runWorker$result$1(dVar2, gv5VarA, subVar, null);
                    workerWrapper$runWorker$2.L$0 = dVar2;
                    workerWrapper$runWorker$2.L$1 = workerParameters;
                    workerWrapper$runWorker$2.label = 1;
                    objS = ki1.S(ns1VarB, workerWrapper$runWorker$result$1, workerWrapper$runWorker$2);
                    Object obj = coroutine_suspended;
                    if (objS == obj) {
                        return obj;
                    }
                } catch (Throwable unused) {
                    String str6 = e.a;
                    vy5.c().a(str6, "Could not create Worker " + str3);
                    return new tvb();
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dVar2 = (d) workerWrapper$runWorker$1.L$0;
                kotlin.b.b(objS);
            }
            fv5 fv5Var = (fv5) objS;
            fv5Var.getClass();
            return new uvb(fv5Var);
        } catch (CancellationException e2) {
            String str7 = e.a;
            vy5 vy5VarC = vy5.c();
            String strL = dv9.l(new StringBuilder(), dVar2.m, " was cancelled");
            if (vy5VarC.a <= 4) {
                Log.i(str7, strL, e2);
            }
            throw e2;
        } catch (Throwable th2) {
            vy5.c().b(e.a, dv9.l(new StringBuilder(), dVar2.m, " failed because it threw an exception/error"), th2);
            return new tvb();
        }
    }

    public final void b(int i2) {
        this.n.E(new WorkerStoppedException(i2));
    }

    public final ry0 c() {
        return l55.R(this.e.b.plus(kotlinx.coroutines.c.a()), new WorkerWrapper$launch$1(this, null));
    }

    public final void d(int i2) {
        WorkInfo$State workInfo$State = WorkInfo$State.ENQUEUED;
        jvb jvbVar = (jvb) this.j;
        String str = this.c;
        jvbVar.n(workInfo$State, str);
        this.g.getClass();
        jvbVar.l(System.currentTimeMillis(), str);
        jvbVar.k(this.a.v, str);
        jvbVar.j(-1L, str);
        jvbVar.o(i2, str);
    }

    public final void e() {
        this.g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        jvb jvbVar = (jvb) this.j;
        String str = this.c;
        jvbVar.l(jCurrentTimeMillis, str);
        jvbVar.n(WorkInfo$State.ENQUEUED, str);
        WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = jvbVar.k;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.t(1, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                c3aVarA.x();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                q5aVar.c(c3aVarA);
                jvbVar.k(this.a.v, str);
                WorkDatabase_Impl workDatabase_Impl2 = jvbVar.a;
                workDatabase_Impl2.assertNotSuspendingTransaction();
                q5a q5aVar2 = jvbVar.g;
                c3a c3aVarA2 = q5aVar2.a();
                c3aVarA2.t(1, str);
                try {
                    workDatabase_Impl2.beginTransaction();
                    try {
                        c3aVarA2.x();
                        workDatabase_Impl2.setTransactionSuccessful();
                        workDatabase_Impl2.endTransaction();
                        q5aVar2.c(c3aVarA2);
                        jvbVar.j(-1L, str);
                    } catch (Throwable th) {
                        workDatabase_Impl2.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    q5aVar2.c(c3aVarA2);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase_Impl.endTransaction();
                throw th3;
            }
        } catch (Throwable th4) {
            q5aVar.c(c3aVarA);
            throw th4;
        }
    }

    public final void f(fv5 fv5Var) {
        fv5Var.getClass();
        String str = this.c;
        ArrayList arrayListK = cd1.k(str);
        while (true) {
            boolean zIsEmpty = arrayListK.isEmpty();
            fvb fvbVar = this.j;
            if (zIsEmpty) {
                androidx.work.a aVar = ((cv5) fv5Var).a;
                aVar.getClass();
                jvb jvbVar = (jvb) fvbVar;
                jvbVar.k(this.a.v, str);
                jvbVar.m(str, aVar);
                return;
            }
            String str2 = (String) hd1.x(arrayListK);
            jvb jvbVar2 = (jvb) fvbVar;
            if (jvbVar2.g(str2) != WorkInfo$State.CANCELLED) {
                jvbVar2.n(WorkInfo$State.FAILED, str2);
            }
            arrayListK.addAll(((py5) this.k).y(str2));
        }
    }
}
