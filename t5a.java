package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t5a implements k69 {
    public static final String f = vy5.e("SystemJobScheduler");
    public final Context a;
    public final JobScheduler b;
    public final s5a c;
    public final WorkDatabase d;
    public final tm1 e;

    public t5a(Context context, WorkDatabase workDatabase, tm1 tm1Var) {
        JobScheduler jobSchedulerB = ji5.b(context);
        s5a s5aVar = new s5a(context, tm1Var.d, tm1Var.m);
        this.a = context;
        this.b = jobSchedulerB;
        this.c = s5aVar;
        this.d = workDatabase;
        this.e = tm1Var;
    }

    public static void c(JobScheduler jobScheduler, int i2) {
        try {
            jobScheduler.cancel(i2);
        } catch (Throwable th) {
            vy5.c().b(f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i2)), th);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listA = ji5.a(jobScheduler);
        if (listA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listA.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listA) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static tub f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new tub(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.k69
    public final void a(evb... evbVarArr) {
        int iY;
        tm1 tm1Var = this.e;
        WorkDatabase workDatabase = this.d;
        fo4 fo4Var = new fo4(workDatabase);
        for (evb evbVar : evbVarArr) {
            workDatabase.beginTransaction();
            try {
                evb evbVarH = ((jvb) workDatabase.workSpecDao()).h(evbVar.a);
                if (evbVarH != null && evbVarH.b == WorkInfo$State.ENQUEUED) {
                    tub tubVarK = jr0.k(evbVar);
                    o5a o5aVarA = workDatabase.systemIdInfoDao().a(tubVarK);
                    if (o5aVarA != null) {
                        iY = o5aVarA.c;
                    } else {
                        tm1Var.getClass();
                        iY = fo4Var.y(tm1Var.j);
                    }
                    if (o5aVarA == null) {
                        ((pq) workDatabase.systemIdInfoDao()).g(mq5.Z(tubVarK, iY));
                    }
                    g(evbVar, iY);
                    workDatabase.setTransactionSuccessful();
                } else {
                    vy5.c().getClass();
                    workDatabase.setTransactionSuccessful();
                }
                workDatabase.endTransaction();
            } catch (Throwable th) {
                workDatabase.endTransaction();
                throw th;
            }
        }
    }

    @Override // defpackage.k69
    public final boolean b() {
        return true;
    }

    @Override // defpackage.k69
    public final void d(String str) {
        ArrayList arrayList;
        Context context = this.a;
        JobScheduler jobScheduler = this.b;
        ArrayList arrayListE = e(context, jobScheduler);
        int i2 = 0;
        if (arrayListE == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = arrayListE.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListE.get(i3);
                i3++;
                JobInfo jobInfo = (JobInfo) obj;
                tub tubVarF = f(jobInfo);
                if (tubVarF != null && str.equals(tubVarF.b())) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            c(jobScheduler, ((Integer) obj2).intValue());
        }
        pq pqVar = (pq) this.d.systemIdInfoDao();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) pqVar.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        q5a q5aVar = (q5a) pqVar.d;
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

    public final void g(evb evbVar, int i2) {
        String str = f;
        JobInfo jobInfoA = this.c.a(evbVar, i2);
        vy5.c().getClass();
        try {
            if (this.b.schedule(jobInfoA) == 0) {
                vy5.c().getClass();
                if (evbVar.q && evbVar.r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    evbVar.q = false;
                    vy5.c().getClass();
                    g(evbVar, i2);
                }
            }
        } catch (IllegalStateException e) {
            String str2 = ji5.a;
            Context context = this.a;
            context.getClass();
            WorkDatabase workDatabase = this.d;
            workDatabase.getClass();
            tm1 tm1Var = this.e;
            tm1Var.getClass();
            int i3 = Build.VERSION.SDK_INT;
            int i4 = i3 >= 31 ? 150 : 100;
            int size = ((jvb) workDatabase.workSpecDao()).f().size();
            String strU = "<faulty JobScheduler failed to getPendingJobs>";
            if (i3 >= 34) {
                JobScheduler jobSchedulerB = ji5.b(context);
                List listA = ji5.a(jobSchedulerB);
                if (listA != null) {
                    ArrayList arrayListE = e(context, jobSchedulerB);
                    int size2 = arrayListE != null ? listA.size() - arrayListE.size() : 0;
                    String strF = size2 == 0 ? null : dv9.f(size2, " of which are not owned by WorkManager");
                    Object systemService = context.getSystemService("jobscheduler");
                    systemService.getClass();
                    ArrayList arrayListE2 = e(context, (JobScheduler) systemService);
                    int size3 = arrayListE2 != null ? arrayListE2.size() : 0;
                    strU = CollectionsKt.U(oz.v(new String[]{listA.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", strF, size3 != 0 ? dv9.f(size3, " from WorkManager in the default namespace") : null}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListE3 = e(context, ji5.b(context));
                if (arrayListE3 != null) {
                    strU = arrayListE3.size() + " jobs from WorkManager";
                }
            }
            StringBuilder sbN = dv9.n(i4, "JobScheduler ", " job limit exceeded.\nIn JobScheduler there are ", strU, ".\nThere are ");
            sbN.append(size);
            sbN.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
            String strG = v10.g(sbN, tm1Var.l, '.');
            vy5.c().a(str, strG);
            l2c.q(strG, e);
        } catch (Throwable th) {
            vy5.c().b(str, "Unable to schedule " + evbVar, th);
        }
    }
}
