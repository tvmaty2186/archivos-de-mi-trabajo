package androidx.work.impl.utils;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.d;
import defpackage.c3a;
import defpackage.cd1;
import defpackage.cf2;
import defpackage.fvb;
import defpackage.hd1;
import defpackage.im0;
import defpackage.jvb;
import defpackage.k69;
import defpackage.m69;
import defpackage.py5;
import defpackage.pz0;
import defpackage.q5a;
import defpackage.rv;
import defpackage.vub;
import defpackage.vy5;
import defpackage.w78;
import defpackage.xj6;
import defpackage.zb9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(androidx.work.impl.a aVar, String str) {
        d dVarB;
        WorkDatabase workDatabase = aVar.c;
        workDatabase.getClass();
        fvb fvbVarWorkSpecDao = workDatabase.workSpecDao();
        cf2 cf2VarDependencyDao = workDatabase.dependencyDao();
        ArrayList arrayListK = cd1.k(str);
        while (!arrayListK.isEmpty()) {
            String str2 = (String) hd1.x(arrayListK);
            jvb jvbVar = (jvb) fvbVarWorkSpecDao;
            WorkInfo$State workInfo$StateG = jvbVar.g(str2);
            if (workInfo$StateG != WorkInfo$State.SUCCEEDED && workInfo$StateG != WorkInfo$State.FAILED) {
                WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                q5a q5aVar = jvbVar.f;
                c3a c3aVarA = q5aVar.a();
                c3aVarA.t(1, str2);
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
            arrayListK.addAll(((py5) cf2VarDependencyDao).y(str2));
        }
        w78 w78Var = aVar.f;
        w78Var.getClass();
        synchronized (w78Var.k) {
            vy5.c().getClass();
            w78Var.f4464i.add(str);
            dVarB = w78Var.b(str);
        }
        w78.d(dVarB, 1);
        Iterator it = aVar.e.iterator();
        while (it.hasNext()) {
            ((k69) it.next()).d(str);
        }
    }

    public static final xj6 b(final androidx.work.impl.a aVar, final UUID uuid) {
        uuid.getClass();
        aVar.getClass();
        xj6 xj6Var = aVar.b.n;
        zb9 zb9Var = ((vub) aVar.d).a;
        zb9Var.getClass();
        return rv.W(xj6Var, "CancelWorkById", zb9Var, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m171invoke() {
                WorkDatabase workDatabase = aVar.c;
                workDatabase.getClass();
                workDatabase.runInTransaction(new im0(5, aVar, uuid));
                androidx.work.impl.a aVar2 = aVar;
                m69.b(aVar2.b, aVar2.c, aVar2.e);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m171invoke();
                return Unit.a;
            }
        });
    }

    public static final xj6 c(final androidx.work.impl.a aVar, final String str) {
        xj6 xj6Var = aVar.b.n;
        String strConcat = "CancelWorkByName_".concat(str);
        zb9 zb9Var = ((vub) aVar.d).a;
        zb9Var.getClass();
        return rv.W(xj6Var, strConcat, zb9Var, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m172invoke() {
                String str2 = str;
                androidx.work.impl.a aVar2 = aVar;
                str2.getClass();
                aVar2.getClass();
                WorkDatabase workDatabase = aVar2.c;
                workDatabase.getClass();
                workDatabase.runInTransaction(new pz0(workDatabase, str2, aVar2, 0));
                androidx.work.impl.a aVar3 = aVar;
                m69.b(aVar3.b, aVar3.c, aVar3.e);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m172invoke();
                return Unit.a;
            }
        });
    }

    public static final xj6 d(final androidx.work.impl.a aVar, final String str) {
        xj6 xj6Var = aVar.b.n;
        String strConcat = "CancelWorkByTag_".concat(str);
        zb9 zb9Var = ((vub) aVar.d).a;
        zb9Var.getClass();
        return rv.W(xj6Var, strConcat, zb9Var, new Function0<Unit>() { // from class: androidx.work.impl.utils.CancelWorkRunnable$forTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m173invoke() {
                WorkDatabase workDatabase = aVar.c;
                workDatabase.getClass();
                workDatabase.runInTransaction(new pz0(workDatabase, str, aVar, 1));
                androidx.work.impl.a aVar2 = aVar;
                m69.b(aVar2.b, aVar2.c, aVar2.e);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m173invoke();
                return Unit.a;
            }
        });
    }
}
