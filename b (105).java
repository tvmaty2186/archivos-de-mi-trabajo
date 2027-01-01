package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.c3a;
import defpackage.e8a;
import defpackage.jvb;
import defpackage.q5a;
import defpackage.rv;
import defpackage.tm1;
import defpackage.vub;
import defpackage.xj6;
import defpackage.zb9;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final xj6 a(final WorkDatabase workDatabase, tm1 tm1Var, e8a e8aVar) {
        workDatabase.getClass();
        tm1Var.getClass();
        e8aVar.getClass();
        xj6 xj6Var = tm1Var.n;
        zb9 zb9Var = ((vub) e8aVar).a;
        zb9Var.getClass();
        return rv.W(xj6Var, "PruneWork", zb9Var, new Function0<Unit>() { // from class: androidx.work.impl.utils.PruneWorkRunnableKt$pruneWork$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m174invoke() {
                jvb jvbVar = (jvb) workDatabase.workSpecDao();
                WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                q5a q5aVar = jvbVar.o;
                c3a c3aVarA = q5aVar.a();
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

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m174invoke();
                return Unit.a;
            }
        });
    }
}
