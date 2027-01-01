package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import com.newleaf.app.android.victor.VictorApplication;
import defpackage.aa4;
import defpackage.abc;
import defpackage.bs3;
import defpackage.ct3;
import defpackage.e09;
import defpackage.e8a;
import defpackage.eqb;
import defpackage.ivb;
import defpackage.j2b;
import defpackage.jvb;
import defpackage.m69;
import defpackage.mra;
import defpackage.ns1;
import defpackage.o2b;
import defpackage.op0;
import defpackage.rv;
import defpackage.sha;
import defpackage.sm1;
import defpackage.tm1;
import defpackage.u78;
import defpackage.uq1;
import defpackage.uub;
import defpackage.vd3;
import defpackage.vub;
import defpackage.vy5;
import defpackage.w78;
import defpackage.xj6;
import defpackage.yw3;
import defpackage.zb9;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.flow.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends uub {
    public static a k;
    public static a l;
    public static final Object m;
    public final Context a;
    public final tm1 b;
    public final WorkDatabase c;
    public final e8a d;
    public final List e;
    public final w78 f;
    public final aa4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f281h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f282i;
    public final sha j;

    static {
        vy5.e("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public a(Context context, final tm1 tm1Var, e8a e8aVar, final WorkDatabase workDatabase, final List list, w78 w78Var, sha shaVar) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            j2b.h("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        vy5 vy5Var = new vy5(tm1Var.f4212i);
        synchronized (vy5.b) {
            try {
                if (vy5.c == null) {
                    vy5.c = vy5Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a = applicationContext;
        this.d = e8aVar;
        this.c = workDatabase;
        this.f = w78Var;
        this.j = shaVar;
        this.b = tm1Var;
        this.e = list;
        vub vubVar = (vub) e8aVar;
        ns1 ns1Var = vubVar.b;
        ns1Var.getClass();
        uq1 uq1VarB = abc.b(ns1Var);
        this.g = new aa4(workDatabase, 22);
        final zb9 zb9Var = vubVar.a;
        int i2 = m69.a;
        w78Var.a(new vd3() { // from class: l69
            @Override // defpackage.vd3
            public final void c(tub tubVar, boolean z) {
                zb9Var.execute(new m91(list, tubVar, tm1Var, workDatabase, 18));
            }
        });
        e8aVar.a(new yw3(applicationContext, this));
        String str = mra.a;
        if (u78.a(applicationContext, tm1Var)) {
            jvb jvbVar = (jvb) workDatabase.workSpecDao();
            jvbVar.getClass();
            e09 e09VarA = e09.a(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
            kotlinx.coroutines.flow.e.o(new bs3(kotlinx.coroutines.flow.e.g(kotlinx.coroutines.flow.e.c(new l(new ct3(kotlinx.coroutines.flow.e.c(workDatabase_Impl.getInvalidationTracker().a((String[]) Arrays.copyOf(new String[]{"workspec"}, 1)), -1), workDatabase_Impl, new op0(new ivb(jvbVar, e09VarA), 20)), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(null)), -1)), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2(applicationContext, null), 1), uq1VarB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a b(Context context) {
        a aVarB;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        aVarB = k;
                        if (aVarB == null) {
                            aVarB = l;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return aVarB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVarB == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof sm1)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            ((VictorApplication) ((sm1) applicationContext)).getClass();
            aa4 aa4Var = new aa4(8, false);
            aa4Var.b = new o2b();
            c(applicationContext, new tm1(aa4Var));
            aVarB = b(applicationContext);
        }
        return aVarB;
    }

    public static void c(Context context, tm1 tm1Var) {
        synchronized (m) {
            try {
                a aVar = k;
                if (aVar != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (aVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (l == null) {
                        l = b.a(applicationContext, tm1Var);
                    }
                    k = l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (m) {
            try {
                this.f281h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f282i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f282i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        xj6 xj6Var = this.b.n;
        eqb eqbVar = new eqb(this, 2);
        xj6Var.getClass();
        boolean zV = rv.V();
        if (zV) {
            try {
                Trace.beginSection(rv.r0("ReschedulingWork"));
            } finally {
                if (zV) {
                    Trace.endSection();
                }
            }
        }
        eqbVar.invoke();
    }
}
