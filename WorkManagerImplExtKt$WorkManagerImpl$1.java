package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import defpackage.cd1;
import defpackage.e8a;
import defpackage.k69;
import defpackage.m69;
import defpackage.py5;
import defpackage.sha;
import defpackage.t5a;
import defpackage.tm1;
import defpackage.ui7;
import defpackage.vy5;
import defpackage.w78;
import defpackage.wb4;
import defpackage.z44;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class WorkManagerImplExtKt$WorkManagerImpl$1 extends FunctionReferenceImpl implements z44 {
    public static final WorkManagerImplExtKt$WorkManagerImpl$1 INSTANCE = new WorkManagerImplExtKt$WorkManagerImpl$1();

    public WorkManagerImplExtKt$WorkManagerImpl$1() {
        super(6, b.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    @Override // defpackage.z44
    public final List<k69> invoke(Context context, tm1 tm1Var, e8a e8aVar, WorkDatabase workDatabase, sha shaVar, w78 w78Var) {
        context.getClass();
        tm1Var.getClass();
        e8aVar.getClass();
        workDatabase.getClass();
        shaVar.getClass();
        w78Var.getClass();
        int i2 = m69.a;
        t5a t5aVar = new t5a(context, workDatabase, tm1Var);
        ui7.a(context, SystemJobService.class, true);
        vy5.c().getClass();
        return cd1.i(t5aVar, new wb4(context, tm1Var, shaVar, w78Var, new py5(w78Var, e8aVar), e8aVar));
    }
}
