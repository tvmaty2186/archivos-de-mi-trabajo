package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.a;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yw3 implements Runnable {
    public static final String e = vy5.e("ForceStopRunnable");
    public static final long f = 315360000000L;
    public final Context a;
    public final a b;
    public final aa4 c;
    public int d = 0;

    public yw3(Context context, a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
        this.c = aVar.g;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i2 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
        long jCurrentTimeMillis = System.currentTimeMillis() + f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0229  */
    public final void a() throws Throwable {
        boolean z;
        WorkDatabase workDatabase;
        aa4 aa4Var = this.c;
        a aVar = this.b;
        WorkDatabase workDatabase2 = aVar.c;
        tm1 tm1Var = aVar.b;
        aa4 aa4Var2 = aVar.g;
        WorkDatabase workDatabase3 = aVar.c;
        String str = t5a.f;
        Context context = this.a;
        JobScheduler jobSchedulerB = ji5.b(context);
        ArrayList arrayListE = t5a.e(context, jobSchedulerB);
        pq pqVar = (pq) workDatabase2.systemIdInfoDao();
        pqVar.getClass();
        e09 e09VarA = e09.a(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) pqVar.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            e09VarA.release();
            HashSet hashSet = new HashSet(arrayListE != null ? arrayListE.size() : 0);
            if (arrayListE != null && !arrayListE.isEmpty()) {
                int size = arrayListE.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListE.get(i2);
                    i2++;
                    JobInfo jobInfo = (JobInfo) obj;
                    tub tubVarF = t5a.f(jobInfo);
                    if (tubVarF != null) {
                        hashSet.add(tubVarF.b());
                    } else {
                        t5a.c(jobSchedulerB, jobInfo.getId());
                    }
                }
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    z = false;
                    break;
                }
                Object obj2 = arrayList.get(i3);
                i3++;
                if (!hashSet.contains((String) obj2)) {
                    vy5.c().getClass();
                    z = true;
                    break;
                }
            }
            if (z) {
                workDatabase2.beginTransaction();
                try {
                    fvb fvbVarWorkSpecDao = workDatabase2.workSpecDao();
                    int size3 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        String str2 = (String) obj3;
                        workDatabase = workDatabase2;
                        try {
                            ((jvb) fvbVarWorkSpecDao).j(-1L, str2);
                            workDatabase2 = workDatabase;
                        } catch (Throwable th) {
                            th = th;
                            workDatabase.endTransaction();
                            throw th;
                        }
                    }
                    workDatabase = workDatabase2;
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                } catch (Throwable th2) {
                    th = th2;
                    workDatabase = workDatabase2;
                }
            }
            fvb fvbVarWorkSpecDao2 = workDatabase3.workSpecDao();
            zub zubVarWorkProgressDao = workDatabase3.workProgressDao();
            workDatabase3.beginTransaction();
            try {
                jvb jvbVar = (jvb) fvbVarWorkSpecDao2;
                ArrayList arrayListE2 = jvbVar.e();
                boolean zIsEmpty = arrayListE2.isEmpty();
                if (!zIsEmpty) {
                    int size4 = arrayListE2.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj4 = arrayListE2.get(i5);
                        i5++;
                        WorkInfo$State workInfo$State = WorkInfo$State.ENQUEUED;
                        String str3 = ((evb) obj4).a;
                        jvbVar.n(workInfo$State, str3);
                        jvbVar.o(-512, str3);
                        jvbVar.j(-1L, str3);
                        z = z;
                        zubVarWorkProgressDao = zubVarWorkProgressDao;
                    }
                }
                boolean z2 = z;
                pq pqVar2 = (pq) zubVarWorkProgressDao;
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) pqVar2.a;
                workDatabase_Impl2.assertNotSuspendingTransaction();
                q5a q5aVar = (q5a) pqVar2.d;
                c3a c3aVarA = q5aVar.a();
                try {
                    workDatabase_Impl2.beginTransaction();
                    try {
                        c3aVarA.x();
                        workDatabase_Impl2.setTransactionSuccessful();
                        workDatabase_Impl2.endTransaction();
                        q5aVar.c(c3aVarA);
                        workDatabase3.setTransactionSuccessful();
                        workDatabase3.endTransaction();
                        boolean z3 = !zIsEmpty || z2;
                        Long lZ = ((py5) ((WorkDatabase) aa4Var2.b).preferenceDao()).z("reschedule_needed");
                        if (lZ != null && lZ.longValue() == 1) {
                            vy5.c().getClass();
                            aVar.e();
                            aa4Var2.getClass();
                            ((py5) ((WorkDatabase) aa4Var2.b).preferenceDao()).C(new p48("reschedule_needed", 0L));
                            return;
                        }
                        try {
                            int i6 = Build.VERSION.SDK_INT;
                            int i7 = i6 >= 31 ? 570425344 : 536870912;
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                            intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i7);
                            if (i6 < 30) {
                                if (broadcast == null) {
                                    c(context);
                                    vy5.c().getClass();
                                    aVar.e();
                                    tm1Var.d.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    aa4Var.getClass();
                                    ((py5) ((WorkDatabase) aa4Var.b).preferenceDao()).C(new p48("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                    return;
                                }
                                if (z3) {
                                    vy5.c().getClass();
                                    m69.b(tm1Var, workDatabase3, aVar.e);
                                }
                            }
                            if (broadcast != null) {
                                broadcast.cancel();
                            }
                            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                                Long lZ2 = ((py5) ((WorkDatabase) aa4Var.b).preferenceDao()).z("last_force_stop_ms");
                                long jLongValue = lZ2 != null ? lZ2.longValue() : 0L;
                                for (int i8 = 0; i8 < historicalProcessExitReasons.size(); i8++) {
                                    ApplicationExitInfo applicationExitInfoD = ho3.d(historicalProcessExitReasons.get(i8));
                                    if (applicationExitInfoD.getReason() == 10 && applicationExitInfoD.getTimestamp() >= jLongValue) {
                                        vy5.c().getClass();
                                        aVar.e();
                                        tm1Var.d.getClass();
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        aa4Var.getClass();
                                        ((py5) ((WorkDatabase) aa4Var.b).preferenceDao()).C(new p48("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                        return;
                                    }
                                }
                            }
                            if (z3) {
                                vy5.c().getClass();
                                m69.b(tm1Var, workDatabase3, aVar.e);
                            }
                        } catch (IllegalArgumentException | SecurityException unused) {
                            vy5.c().getClass();
                        }
                    } catch (Throwable th3) {
                        workDatabase_Impl2.endTransaction();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    q5aVar.c(c3aVarA);
                    throw th4;
                }
            } catch (Throwable th5) {
                workDatabase3.endTransaction();
                throw th5;
            }
        } catch (Throwable th6) {
            cursorQuery.close();
            e09VarA.release();
            throw th6;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        String str = e;
        a aVar = this.b;
        try {
            tm1 tm1Var = aVar.b;
            tm1Var.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(null);
            Context context = this.a;
            if (zIsEmpty) {
                vy5.c().getClass();
                zA = true;
            } else {
                zA = u78.a(context, tm1Var);
                vy5.c().getClass();
            }
            if (!zA) {
                aVar.d();
                return;
            }
            while (true) {
                try {
                    r32.A(context);
                    vy5.c().getClass();
                    try {
                        a();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e2) {
                        int i2 = this.d + 1;
                        this.d = i2;
                        if (i2 >= 3) {
                            String str2 = yxa.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            vy5.c().b(str, str2, e2);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e2);
                            o2b o2bVar = aVar.b.f4211h;
                            if (o2bVar == null) {
                                throw illegalStateException;
                            }
                            vy5.c().getClass();
                            o2bVar.accept(illegalStateException);
                            break;
                        }
                        vy5.c().getClass();
                        try {
                            Thread.sleep(((long) this.d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e3) {
                    vy5.c().a(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e3);
                    o2b o2bVar2 = aVar.b.f4211h;
                    if (o2bVar2 == null) {
                        throw illegalStateException2;
                    }
                    o2bVar2.accept(illegalStateException2);
                }
            }
            aVar.d();
        } catch (Throwable th) {
            aVar.d();
            throw th;
        }
    }
}
