package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.a;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jvb implements fvb {
    public final WorkDatabase_Impl a;
    public final r48 b;
    public final q5a c;
    public final q5a d;
    public final q5a e;
    public final q5a f;
    public final q5a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q5a f3436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q5a f3437i;
    public final q5a j;
    public final q5a k;
    public final q5a l;
    public final q5a m;
    public final q5a n;
    public final q5a o;
    public final q5a p;

    public jvb(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        this.b = new r48(workDatabase_Impl, 3);
        this.c = new q5a(workDatabase_Impl, 12);
        this.d = new q5a(workDatabase_Impl, 13);
        this.e = new q5a(workDatabase_Impl, 14);
        this.f = new q5a(workDatabase_Impl, 15);
        this.g = new q5a(workDatabase_Impl, 16);
        this.f3436h = new q5a(workDatabase_Impl, 17);
        this.f3437i = new q5a(workDatabase_Impl, 18);
        this.j = new q5a(workDatabase_Impl, 19);
        this.k = new q5a(workDatabase_Impl, 4);
        new q5a(workDatabase_Impl, 5);
        this.l = new q5a(workDatabase_Impl, 6);
        this.m = new q5a(workDatabase_Impl, 7);
        this.n = new q5a(workDatabase_Impl, 8);
        this.o = new q5a(workDatabase_Impl, 9);
        new q5a(workDatabase_Impl, 10);
        this.p = new q5a(workDatabase_Impl, 11);
    }

    public final void a(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.d;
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

    public final ArrayList b() throws Throwable {
        e09 e09Var;
        e09 e09VarA = e09.a(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        e09VarA.e(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
            int iG13 = rv.G(cursorQuery, "last_enqueue_time");
            int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
            e09Var = e09VarA;
            try {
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
                    a aVarA = a.a(cursorQuery.getBlob(iG5));
                    a aVarA2 = a.a(cursorQuery.getBlob(iG6));
                    long j = cursorQuery.getLong(iG7);
                    long j2 = cursorQuery.getLong(iG8);
                    long j3 = cursorQuery.getLong(iG9);
                    int i3 = cursorQuery.getInt(iG10);
                    BackoffPolicy backoffPolicyM = lu0.M(cursorQuery.getInt(iG11));
                    long j4 = cursorQuery.getLong(iG12);
                    long j5 = cursorQuery.getLong(iG13);
                    int i4 = i2;
                    long j6 = cursorQuery.getLong(i4);
                    int i5 = iG13;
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
                    iG13 = i5;
                    i2 = i4;
                }
                cursorQuery.close();
                e09Var.release();
                return arrayList;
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

    public final ArrayList c(int i2) throws Throwable {
        e09 e09Var;
        e09 e09VarA = e09.a(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        e09VarA.e(1, i2);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
            int iG13 = rv.G(cursorQuery, "last_enqueue_time");
            int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
            e09Var = e09VarA;
            try {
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
                int i3 = iG14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iG);
                    WorkInfo$State workInfo$StateP = lu0.P(cursorQuery.getInt(iG2));
                    String string2 = cursorQuery.getString(iG3);
                    String string3 = cursorQuery.getString(iG4);
                    a aVarA = a.a(cursorQuery.getBlob(iG5));
                    a aVarA2 = a.a(cursorQuery.getBlob(iG6));
                    long j = cursorQuery.getLong(iG7);
                    long j2 = cursorQuery.getLong(iG8);
                    long j3 = cursorQuery.getLong(iG9);
                    int i4 = cursorQuery.getInt(iG10);
                    BackoffPolicy backoffPolicyM = lu0.M(cursorQuery.getInt(iG11));
                    long j4 = cursorQuery.getLong(iG12);
                    long j5 = cursorQuery.getLong(iG13);
                    int i5 = i3;
                    long j6 = cursorQuery.getLong(i5);
                    int i6 = iG13;
                    int i7 = iG15;
                    long j7 = cursorQuery.getLong(i7);
                    iG15 = i7;
                    int i8 = iG16;
                    boolean z = cursorQuery.getInt(i8) != 0;
                    iG16 = i8;
                    int i9 = iG17;
                    OutOfQuotaPolicy outOfQuotaPolicyO = lu0.O(cursorQuery.getInt(i9));
                    iG17 = i9;
                    int i10 = iG18;
                    int i11 = cursorQuery.getInt(i10);
                    iG18 = i10;
                    int i12 = iG19;
                    int i13 = cursorQuery.getInt(i12);
                    iG19 = i12;
                    int i14 = iG20;
                    long j8 = cursorQuery.getLong(i14);
                    iG20 = i14;
                    int i15 = iG21;
                    int i16 = cursorQuery.getInt(i15);
                    iG21 = i15;
                    int i17 = iG22;
                    int i18 = cursorQuery.getInt(i17);
                    iG22 = i17;
                    int i19 = iG23;
                    String string4 = cursorQuery.isNull(i19) ? null : cursorQuery.getString(i19);
                    iG23 = i19;
                    int i20 = iG24;
                    NetworkType networkTypeN = lu0.N(cursorQuery.getInt(i20));
                    iG24 = i20;
                    int i21 = iG25;
                    k07 k07VarA0 = lu0.A0(cursorQuery.getBlob(i21));
                    iG25 = i21;
                    int i22 = iG26;
                    boolean z2 = cursorQuery.getInt(i22) != 0;
                    iG26 = i22;
                    int i23 = iG27;
                    boolean z3 = cursorQuery.getInt(i23) != 0;
                    iG27 = i23;
                    int i24 = iG28;
                    boolean z4 = cursorQuery.getInt(i24) != 0;
                    iG28 = i24;
                    int i25 = iG29;
                    boolean z5 = cursorQuery.getInt(i25) != 0;
                    iG29 = i25;
                    int i26 = iG30;
                    long j9 = cursorQuery.getLong(i26);
                    iG30 = i26;
                    int i27 = iG31;
                    long j10 = cursorQuery.getLong(i27);
                    iG31 = i27;
                    int i28 = iG32;
                    iG32 = i28;
                    arrayList.add(new evb(string, workInfo$StateP, string2, string3, aVarA, aVarA2, j, j2, j3, new oo1(k07VarA0, networkTypeN, z2, z3, z4, z5, j9, j10, lu0.m(cursorQuery.getBlob(i28))), i4, backoffPolicyM, j4, j5, j6, j7, z, outOfQuotaPolicyO, i11, i13, j8, i16, i18, string4));
                    iG13 = i6;
                    i3 = i5;
                }
                cursorQuery.close();
                e09Var.release();
                return arrayList;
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

    public final ArrayList d() throws Throwable {
        e09 e09Var;
        e09 e09VarA = e09.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
            int iG13 = rv.G(cursorQuery, "last_enqueue_time");
            int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
            e09Var = e09VarA;
            try {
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
                    a aVarA = a.a(cursorQuery.getBlob(iG5));
                    a aVarA2 = a.a(cursorQuery.getBlob(iG6));
                    long j = cursorQuery.getLong(iG7);
                    long j2 = cursorQuery.getLong(iG8);
                    long j3 = cursorQuery.getLong(iG9);
                    int i3 = cursorQuery.getInt(iG10);
                    BackoffPolicy backoffPolicyM = lu0.M(cursorQuery.getInt(iG11));
                    long j4 = cursorQuery.getLong(iG12);
                    long j5 = cursorQuery.getLong(iG13);
                    int i4 = i2;
                    long j6 = cursorQuery.getLong(i4);
                    int i5 = iG13;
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
                    iG13 = i5;
                    i2 = i4;
                }
                cursorQuery.close();
                e09Var.release();
                return arrayList;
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

    public final ArrayList e() throws Throwable {
        e09 e09Var;
        e09 e09VarA = e09.a(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
            int iG13 = rv.G(cursorQuery, "last_enqueue_time");
            int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
            e09Var = e09VarA;
            try {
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
                    a aVarA = a.a(cursorQuery.getBlob(iG5));
                    a aVarA2 = a.a(cursorQuery.getBlob(iG6));
                    long j = cursorQuery.getLong(iG7);
                    long j2 = cursorQuery.getLong(iG8);
                    long j3 = cursorQuery.getLong(iG9);
                    int i3 = cursorQuery.getInt(iG10);
                    BackoffPolicy backoffPolicyM = lu0.M(cursorQuery.getInt(iG11));
                    long j4 = cursorQuery.getLong(iG12);
                    long j5 = cursorQuery.getLong(iG13);
                    int i4 = i2;
                    long j6 = cursorQuery.getLong(i4);
                    int i5 = iG13;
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
                    iG13 = i5;
                    i2 = i4;
                }
                cursorQuery.close();
                e09Var.release();
                return arrayList;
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

    public final ArrayList f() {
        e09 e09Var;
        e09 e09VarA = e09.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
            int iG13 = rv.G(cursorQuery, "last_enqueue_time");
            int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
            e09Var = e09VarA;
            try {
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
                    a aVarA = a.a(cursorQuery.getBlob(iG5));
                    a aVarA2 = a.a(cursorQuery.getBlob(iG6));
                    long j = cursorQuery.getLong(iG7);
                    long j2 = cursorQuery.getLong(iG8);
                    long j3 = cursorQuery.getLong(iG9);
                    int i3 = cursorQuery.getInt(iG10);
                    BackoffPolicy backoffPolicyM = lu0.M(cursorQuery.getInt(iG11));
                    long j4 = cursorQuery.getLong(iG12);
                    long j5 = cursorQuery.getLong(iG13);
                    int i4 = i2;
                    long j6 = cursorQuery.getLong(i4);
                    int i5 = iG13;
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
                    iG13 = i5;
                    i2 = i4;
                }
                cursorQuery.close();
                e09Var.release();
                return arrayList;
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

    public final WorkInfo$State g(String str) {
        e09 e09VarA = e09.a(1, "SELECT state FROM workspec WHERE id=?");
        e09VarA.t(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        WorkInfo$State workInfo$StateP = null;
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            if (cursorQuery.moveToFirst()) {
                Integer numValueOf = cursorQuery.isNull(0) ? null : Integer.valueOf(cursorQuery.getInt(0));
                if (numValueOf != null) {
                    workInfo$StateP = lu0.P(numValueOf.intValue());
                }
            }
            return workInfo$StateP;
        } finally {
            cursorQuery.close();
            e09VarA.release();
        }
    }

    public final evb h(String str) throws Throwable {
        e09 e09Var;
        evb evbVar;
        e09 e09VarA = e09.a(1, "SELECT * FROM workspec WHERE id=?");
        e09VarA.t(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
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
            int iG12 = rv.G(cursorQuery, "backoff_delay_duration");
            int iG13 = rv.G(cursorQuery, "last_enqueue_time");
            int iG14 = rv.G(cursorQuery, "minimum_retention_duration");
            e09Var = e09VarA;
            try {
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
                if (cursorQuery.moveToFirst()) {
                    evbVar = new evb(cursorQuery.getString(iG), lu0.P(cursorQuery.getInt(iG2)), cursorQuery.getString(iG3), cursorQuery.getString(iG4), a.a(cursorQuery.getBlob(iG5)), a.a(cursorQuery.getBlob(iG6)), cursorQuery.getLong(iG7), cursorQuery.getLong(iG8), cursorQuery.getLong(iG9), new oo1(lu0.A0(cursorQuery.getBlob(iG25)), lu0.N(cursorQuery.getInt(iG24)), cursorQuery.getInt(iG26) != 0, cursorQuery.getInt(iG27) != 0, cursorQuery.getInt(iG28) != 0, cursorQuery.getInt(iG29) != 0, cursorQuery.getLong(iG30), cursorQuery.getLong(iG31), lu0.m(cursorQuery.getBlob(iG32))), cursorQuery.getInt(iG10), lu0.M(cursorQuery.getInt(iG11)), cursorQuery.getLong(iG12), cursorQuery.getLong(iG13), cursorQuery.getLong(iG14), cursorQuery.getLong(iG15), cursorQuery.getInt(iG16) != 0, lu0.O(cursorQuery.getInt(iG17)), cursorQuery.getInt(iG18), cursorQuery.getInt(iG19), cursorQuery.getLong(iG20), cursorQuery.getInt(iG21), cursorQuery.getInt(iG22), cursorQuery.isNull(iG23) ? null : cursorQuery.getString(iG23));
                } else {
                    evbVar = null;
                }
                cursorQuery.close();
                e09Var.release();
                return evbVar;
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

    public final ArrayList i(String str) {
        e09 e09VarA = e09.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        e09VarA.t(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new dvb(lu0.P(cursorQuery.getInt(1)), cursorQuery.getString(0)));
            }
            cursorQuery.close();
            e09VarA.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            e09VarA.release();
            throw th;
        }
    }

    public final int j(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.m;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.e(1, j);
        c3aVarA.t(2, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                int iX = c3aVarA.x();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                q5aVar.c(c3aVarA);
                return iX;
            } catch (Throwable th) {
                workDatabase_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            q5aVar.c(c3aVarA);
            throw th2;
        }
    }

    public final void k(int i2, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.l;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.t(1, str);
        c3aVarA.e(2, i2);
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

    public final void l(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.f3437i;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.e(1, j);
        c3aVarA.t(2, str);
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

    public final void m(String str, a aVar) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.f3436h;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.f(1, a.d(aVar));
        c3aVarA.t(2, str);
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

    public final int n(WorkInfo$State workInfo$State, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.e;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.e(1, lu0.y0(workInfo$State));
        c3aVarA.t(2, str);
        try {
            workDatabase_Impl.beginTransaction();
            try {
                int iX = c3aVarA.x();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                q5aVar.c(c3aVarA);
                return iX;
            } catch (Throwable th) {
                workDatabase_Impl.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            q5aVar.c(c3aVarA);
            throw th2;
        }
    }

    public final void o(int i2, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = this.p;
        c3a c3aVarA = q5aVar.a();
        c3aVarA.e(1, i2);
        c3aVarA.t(2, str);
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
}
