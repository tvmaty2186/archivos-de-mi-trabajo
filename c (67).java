package androidx.work.impl;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.WorkManager$UpdateResult;
import com.crazymaple.common.base.AppConfig;
import defpackage.cvb;
import defpackage.dv9;
import defpackage.dvb;
import defpackage.evb;
import defpackage.f6a;
import defpackage.j2b;
import defpackage.js1;
import defpackage.jvb;
import defpackage.k69;
import defpackage.m69;
import defpackage.nub;
import defpackage.po7;
import defpackage.q93;
import defpackage.rv;
import defpackage.tm1;
import defpackage.vub;
import defpackage.w78;
import defpackage.xj6;
import defpackage.yz0;
import defpackage.zb9;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final xj6 a(final a aVar, final po7 po7Var) {
        po7Var.getClass();
        xj6 xj6Var = aVar.b.n;
        zb9 zb9Var = ((vub) aVar.d).a;
        zb9Var.getClass();
        final String str = AppConfig.TAG_BACK_TO_REPORT_WORKER;
        return rv.W(xj6Var, "enqueueUniquePeriodic_tag_back_to_report_worker", zb9Var, new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m167invoke() throws Throwable {
                final cvb cvbVar = po7Var;
                final a aVar2 = aVar;
                final String str2 = str;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$1$enqueueNew$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168invoke() {
                        q93.a(new nub(aVar2, str2, ExistingWorkPolicy.KEEP, kotlin.collections.a.b(cvbVar), 0));
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168invoke();
                        return Unit.a;
                    }
                };
                jvb jvbVar = (jvb) aVar.c.workSpecDao();
                ArrayList arrayListI = jvbVar.i(str);
                if (arrayListI.size() > 1) {
                    zg0.v("Can't apply UPDATE policy to the chains of work.");
                    return;
                }
                dvb dvbVar = (dvb) CollectionsKt.firstOrNull(arrayListI);
                if (dvbVar == null) {
                    function0.invoke();
                    return;
                }
                String str3 = dvbVar.a;
                evb evbVarH = jvbVar.h(str3);
                if (evbVarH == null) {
                    j2b.h(dv9.l(js1.o("WorkSpec with ", str3, ", that matches a name \""), str, "\", wasn't found"));
                    return;
                }
                if (!evbVarH.j()) {
                    zg0.v("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                    return;
                }
                if (dvbVar.b == WorkInfo$State.CANCELLED) {
                    jvbVar.a(str3);
                    function0.invoke();
                    return;
                }
                evb evbVarB = evb.b(po7Var.b, dvbVar.a, null, null, null, 0, 0L, 0, 0, 0L, 0, 16777214);
                w78 w78Var = aVar.f;
                w78Var.getClass();
                WorkDatabase workDatabase = aVar.c;
                workDatabase.getClass();
                tm1 tm1Var = aVar.b;
                tm1Var.getClass();
                List list = aVar.e;
                list.getClass();
                Set set = po7Var.c;
                String str4 = evbVarB.a;
                evb evbVarH2 = ((jvb) workDatabase.workSpecDao()).h(str4);
                if (evbVarH2 == null) {
                    zg0.p(yz0.h("Worker with ", str4, " doesn't exist"));
                    return;
                }
                if (evbVarH2.b.isFinished()) {
                    WorkManager$UpdateResult workManager$UpdateResult = WorkManager$UpdateResult.NOT_APPLIED;
                    return;
                }
                if (evbVarH2.j() ^ evbVarB.j()) {
                    WorkerUpdater$updateWorkImpl$type$1 workerUpdater$updateWorkImpl$type$1 = new Function1<evb, String>() { // from class: androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1
                        @Override // kotlin.jvm.functions.Function1
                        public final String invoke(evb evbVar) {
                            evbVar.getClass();
                            return evbVar.j() ? "Periodic" : "OneTime";
                        }
                    };
                    StringBuilder sb = new StringBuilder("Can't update ");
                    sb.append((String) workerUpdater$updateWorkImpl$type$1.invoke((Object) evbVarH2));
                    sb.append(" Worker to ");
                    zg0.v(dv9.l(sb, (String) workerUpdater$updateWorkImpl$type$1.invoke((Object) evbVarB), " Worker. Update operation must preserve worker's type."));
                    return;
                }
                boolean zE = w78Var.e(str4);
                if (!zE) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((k69) it.next()).d(str4);
                    }
                }
                workDatabase.runInTransaction(new f6a(workDatabase, evbVarH2, evbVarB, list, str4, set, zE));
                if (!zE) {
                    m69.b(tm1Var, workDatabase, list);
                }
                WorkManager$UpdateResult workManager$UpdateResult2 = WorkManager$UpdateResult.NOT_APPLIED;
                if (zE) {
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                m167invoke();
                return Unit.a;
            }
        });
    }
}
