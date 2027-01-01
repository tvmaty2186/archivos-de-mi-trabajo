package defpackage;

import android.os.Handler;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import javax.inject.Provider;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pq implements p5a, tj3, zub {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pq(WorkDatabase_Impl workDatabase_Impl, int i2) {
        switch (i2) {
            case 6:
                this.a = workDatabase_Impl;
                int i3 = 2;
                this.b = new r48(workDatabase_Impl, i3);
                this.c = new q5a(workDatabase_Impl, i3);
                this.d = new q5a(workDatabase_Impl, 3);
                break;
            default:
                this.a = workDatabase_Impl;
                int i4 = 1;
                this.b = new r48(workDatabase_Impl, i4);
                this.c = new q5a(workDatabase_Impl, 0);
                this.d = new q5a(workDatabase_Impl, i4);
                break;
        }
    }

    public void b(mu9 mu9Var) {
        Runnable runnable;
        mu9Var.getClass();
        synchronized (this.c) {
            runnable = (Runnable) ((LinkedHashMap) this.d).remove(mu9Var);
        }
        if (runnable != null) {
            ((Handler) ((aa4) this.a).b).removeCallbacks(runnable);
        }
    }

    public void c() {
        Object objH;
        aq aqVar = (aq) this.a;
        aqVar.d = true;
        aqVar.a.l.b(aqVar.g);
        ArrayList arrayList = aqVar.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zp zpVar = (zp) obj;
            try {
                px8 px8Var = Result.Companion;
                zpVar.close();
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m809exceptionOrNullimpl(objH) != null) {
                zpVar.getClass();
            }
        }
        arrayList.clear();
        jw4 jw4Var = (jw4) this.c;
        jw4Var.e = true;
        jw4Var.a.l.b(jw4Var.f3439h);
        ScheduledFuture scheduledFuture = jw4Var.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        gs gsVar = jw4Var.c;
        gsVar.n = true;
        gsVar.m = false;
        gsVar.c.l = null;
        ScheduledFuture scheduledFuture2 = gsVar.f2886i;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
        }
    }

    public void d() {
        ((kq) this.d).invoke();
        ArrayList arrayList = ((aq) this.a).c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((zp) obj).c();
        }
        ((jw4) this.c).c.g();
    }

    public void e(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = (q5a) this.c;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.t(1, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                c3aVarA.x();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                q5aVar.c(c3aVarA);
            } catch (Throwable th) {
                workDatabase_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            q5aVar.c(c3aVarA);
            throw th2;
        }
    }

    public xab f(c81 c81Var, String str) {
        xab xabVar;
        xab xabVarC;
        synchronized (((a4a) this.d)) {
            try {
                ebb ebbVar = (ebb) this.a;
                ebbVar.getClass();
                xabVar = (xab) ebbVar.a.get(str);
                if (c81Var.isInstance(xabVar)) {
                    bbb bbbVar = (bbb) this.b;
                    if (bbbVar instanceof r59) {
                        xabVar.getClass();
                        ((r59) bbbVar).e(xabVar);
                    }
                    xabVar.getClass();
                } else {
                    cr6 cr6Var = new cr6((cw1) this.c);
                    cr6Var.a.put(dbb.a, str);
                    bbb bbbVar2 = (bbb) this.b;
                    bbbVar2.getClass();
                    try {
                        try {
                            xabVarC = bbbVar2.b(c81Var, cr6Var);
                        } catch (AbstractMethodError unused) {
                            xabVarC = bbbVar2.c(rv.H(c81Var));
                        }
                    } catch (AbstractMethodError unused2) {
                        xabVarC = bbbVar2.a(rv.H(c81Var), cr6Var);
                    }
                    xabVar = xabVarC;
                    ebb ebbVar2 = (ebb) this.a;
                    ebbVar2.getClass();
                    xabVar.getClass();
                    xab xabVar2 = (xab) ebbVar2.a.put(str, xabVar);
                    if (xabVar2 != null) {
                        xabVar2.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xabVar;
    }

    public void g(o5a o5aVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((r48) this.b).e(o5aVar);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new pq((Executor) ((Provider) this.a).get(), (m29) ((Provider) this.b).get(), (jw) ((jw) this.c).get(), (m29) ((Provider) this.d).get());
    }

    public void h() {
        aq aqVar = (aq) this.a;
        vq vqVar = aqVar.a;
        List list = aqVar.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((zp) obj).a(vqVar.c.e)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            zp zpVar = (zp) obj2;
            zpVar.b(vqVar);
            aqVar.c.add(zpVar);
        }
        vqVar.l.a(aqVar.g);
        jw4 jw4Var = (jw4) this.c;
        jw4Var.a.l.a(jw4Var.f3439h);
    }

    public void i(mu9 mu9Var) {
        mu9Var.getClass();
        iw9 iw9Var = new iw9(10, this, mu9Var);
        synchronized (this.c) {
        }
        ((Handler) ((aa4) this.a).b).postDelayed(iw9Var, 5400000L);
    }

    public pq(aa4 aa4Var, py5 py5Var) {
        aa4Var.getClass();
        this.a = aa4Var;
        this.b = py5Var;
        this.c = new Object();
        this.d = new LinkedHashMap();
    }

    public /* synthetic */ pq(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public pq(ebb ebbVar, bbb bbbVar, cw1 cw1Var) {
        ebbVar.getClass();
        bbbVar.getClass();
        cw1Var.getClass();
        this.a = ebbVar;
        this.b = bbbVar;
        this.c = cw1Var;
        this.d = new a4a(0);
    }
}
