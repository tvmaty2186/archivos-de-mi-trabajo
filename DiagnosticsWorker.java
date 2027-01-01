package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.e09;
import defpackage.evb;
import defpackage.fv5;
import defpackage.fvb;
import defpackage.jvb;
import defpackage.k07;
import defpackage.lu0;
import defpackage.lvb;
import defpackage.oo1;
import defpackage.p5a;
import defpackage.ri2;
import defpackage.rv;
import defpackage.vy5;
import defpackage.xub;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final fv5 doWork() throws Throwable {
        e09 e09Var;
        p5a p5aVar;
        xub xubVar;
        lvb lvbVar;
        androidx.work.impl.a aVarB = androidx.work.impl.a.b(getApplicationContext());
        aVarB.getClass();
        WorkDatabase workDatabase = aVarB.c;
        workDatabase.getClass();
        fvb fvbVarWorkSpecDao = workDatabase.workSpecDao();
        xub xubVarWorkNameDao = workDatabase.workNameDao();
        lvb lvbVarWorkTagDao = workDatabase.workTagDao();
        p5a p5aVarSystemIdInfoDao = workDatabase.systemIdInfoDao();
        aVarB.b.d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        jvb jvbVar = (jvb) fvbVarWorkSpecDao;
        jvbVar.getClass();
        e09 e09VarA = e09.a(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        e09VarA.e(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            int iG = rv.G(cursorQuery, "id");
            int iG2 = rv.G(cursorQuery, "state");
            int iG3 = rv.G(cursorQuery, "worker_class_name");
            int iG4 = rv.G(cursorQuery, "input_merger_class_name");
            int iG5 = rv.G(cursorQuery, "input");
            int iG6 = rv.G(cursorQuery, "output");
            int iG7 = rv.G(cursorQuery, "initial_delay");
            int iG8 = rv.G(cursorQuery, "interval_duration");
            int iG9 = rv.G(cursorQuery, "flex_duration");
            int iG10 = rv.G(cursorQuery, "run_attempt_count");
            int iG11 = rv.G(cursorQuery, "backoff_policy");
            e09Var = e09VarA;
            try {
                int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
                int iG13 = rv.G(cursorQuery, "last_enqueue_time");
                int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
                int iG15 = rv.G(cursorQuery, "schedule_requested_at");
                int iG16 = rv.G(cursorQuery, "run_in_foreground");
                int iG17 = rv.G(cursorQuery, "out_of_quota_policy");
                int iG18 = rv.G(cursorQuery, "period_count");
                int iG19 = rv.G(cursorQuery, "generation");
                int iG20 = rv.G(cursorQuery, "next_schedule_time_override");
                int iG21 = rv.G(cursorQuery, "next_schedule_time_override_generation");
                int iG22 = rv.G(cursorQuery, "stop_reason");
                int iG23 = rv.G(cursorQuery, "trace_tag");
                int iG24 = rv.G(cursorQuery, "required_network_type");
                int iG25 = rv.G(cursorQuery, "required_network_request");
                int iG26 = rv.G(cursorQuery, "requires_charging");
                int iG27 = rv.G(cursorQuery, "requires_device_idle");
                int iG28 = rv.G(cursorQuery, "requires_battery_not_low");
                int iG29 = rv.G(cursorQuery, "requires_storage_not_low");
                int iG30 = rv.G(cursorQuery, "trigger_content_update_delay");
                int iG31 = rv.G(cursorQuery, "trigger_max_content_delay");
                int iG32 = rv.G(cursorQuery, "content_uri_triggers");
                int i2 = iG14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iG);
                    WorkInfo$State workInfo$StateP = lu0.P(cursorQuery.getInt(iG2));
                    String string2 = cursorQuery.getString(iG3);
                    String string3 = cursorQuery.getString(iG4);
                    androidx.work.a aVarA = androidx.work.a.a(cursorQuery.getBlob(iG5));
                    androidx.work.a aVarA2 = androidx.work.a.a(cursorQuery.getBlob(iG6));
                    long j = cursorQuery.getLong(iG7);
                    long j2 = cursorQuery.getLong(iG8);
                    long j3 = cursorQuery.getLong(iG9);
                    int i3 = cursorQuery.getInt(iG10);
                    BackoffPolicy backoffPolicyM = lu0.M(cursorQuery.getInt(iG11));
                    long j4 = cursorQuery.getLong(iG12);
                    long j5 = cursorQuery.getLong(iG13);
                    int i4 = i2;
                    long j6 = cursorQuery.getLong(i4);
                    int i5 = iG;
                    int i6 = iG15;
                    long j7 = cursorQuery.getLong(i6);
                    iG15 = i6;
                    int i7 = iG16;
                    boolean z = cursorQuery.getInt(i7) != 0;
                    iG16 = i7;
                    int i8 = iG17;
                    OutOfQuotaPolicy outOfQuotaPolicyO = lu0.O(cursorQuery.getInt(i8));
                    iG17 = i8;
                    int i9 = iG18;
                    int i10 = cursorQuery.getInt(i9);
                    iG18 = i9;
                    int i11 = iG19;
                    int i12 = cursorQuery.getInt(i11);
                    iG19 = i11;
                    int i13 = iG20;
                    long j8 = cursorQuery.getLong(i13);
                    iG20 = i13;
                    int i14 = iG21;
                    int i15 = cursorQuery.getInt(i14);
                    iG21 = i14;
                    int i16 = iG22;
                    int i17 = cursorQuery.getInt(i16);
                    iG22 = i16;
                    int i18 = iG23;
                    String string4 = cursorQuery.isNull(i18) ? null : cursorQuery.getString(i18);
                    iG23 = i18;
                    int i19 = iG24;
                    NetworkType networkTypeN = lu0.N(cursorQuery.getInt(i19));
                    iG24 = i19;
                    int i20 = iG25;
                    k07 k07VarA0 = lu0.A0(cursorQuery.getBlob(i20));
                    iG25 = i20;
                    int i21 = iG26;
                    boolean z2 = cursorQuery.getInt(i21) != 0;
                    iG26 = i21;
                    int i22 = iG27;
                    boolean z3 = cursorQuery.getInt(i22) != 0;
                    iG27 = i22;
                    int i23 = iG28;
                    boolean z4 = cursorQuery.getInt(i23) != 0;
                    iG28 = i23;
                    int i24 = iG29;
                    boolean z5 = cursorQuery.getInt(i24) != 0;
                    iG29 = i24;
                    int i25 = iG30;
                    long j9 = cursorQuery.getLong(i25);
                    iG30 = i25;
                    int i26 = iG31;
                    long j10 = cursorQuery.getLong(i26);
                    iG31 = i26;
                    int i27 = iG32;
                    iG32 = i27;
                    arrayList.add(new evb(string, workInfo$StateP, string2, string3, aVarA, aVarA2, j, j2, j3, new oo1(k07VarA0, networkTypeN, z2, z3, z4, z5, j9, j10, lu0.m(cursorQuery.getBlob(i27))), i3, backoffPolicyM, j4, j5, j6, j7, z, outOfQuotaPolicyO, i10, i12, j8, i15, i17, string4));
                    iG = i5;
                    i2 = i4;
                }
                cursorQuery.close();
                e09Var.release();
                jvb jvbVar2 = (jvb) fvbVarWorkSpecDao;
                ArrayList arrayListE = jvbVar2.e();
                ArrayList arrayListB = jvbVar2.b();
                if (arrayList.isEmpty()) {
                    p5aVar = p5aVarSystemIdInfoDao;
                    xubVar = xubVarWorkNameDao;
                    lvbVar = lvbVarWorkTagDao;
                } else {
                    vy5 vy5VarC = vy5.c();
                    String str = ri2.a;
                    vy5VarC.d(str, "Recently completed work:\n\n");
                    p5aVar = p5aVarSystemIdInfoDao;
                    xubVar = xubVarWorkNameDao;
                    lvbVar = lvbVarWorkTagDao;
                    vy5.c().d(str, ri2.a(xubVar, lvbVar, p5aVar, arrayList));
                }
                if (!arrayListE.isEmpty()) {
                    vy5 vy5VarC2 = vy5.c();
                    String str2 = ri2.a;
                    vy5VarC2.d(str2, "Running work:\n\n");
                    vy5.c().d(str2, ri2.a(xubVar, lvbVar, p5aVar, arrayListE));
                }
                if (!arrayListB.isEmpty()) {
                    vy5 vy5VarC3 = vy5.c();
                    String str3 = ri2.a;
                    vy5VarC3.d(str3, "Enqueued work:\n\n");
                    vy5.c().d(str3, ri2.a(xubVar, lvbVar, p5aVar, arrayListB));
                }
                return fv5.a();
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                e09Var.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            e09Var = e09VarA;
        }
    }
}
