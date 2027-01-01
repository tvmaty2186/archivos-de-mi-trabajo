package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.impl.a;
import defpackage.fi;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.mu9;
import defpackage.py5;
import defpackage.rl7;
import defpackage.tl;
import defpackage.tub;
import defpackage.vd3;
import defpackage.vy5;
import defpackage.vz8;
import defpackage.w78;
import defpackage.yz0;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SystemJobService extends JobService implements vd3 {
    public static final String e = vy5.e("SystemJobService");
    public a a;
    public final HashMap b = new HashMap();
    public final vz8 c = new vz8(1);
    public py5 d;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        j2b.h(yz0.h("Cannot invoke ", str, " on a background thread"));
    }

    public static tub b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new tub(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.vd3
    public final void c(tub tubVar, boolean z) {
        a("onExecuted");
        vy5.c().getClass();
        JobParameters jobParameters = (JobParameters) this.b.remove(tubVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            a aVarB = a.b(getApplicationContext());
            this.a = aVarB;
            w78 w78Var = aVarB.f;
            this.d = new py5(w78Var, aVarB.d);
            w78Var.a(this);
        } catch (IllegalStateException e2) {
            if (Application.class.equals(getApplication().getClass())) {
                vy5.c().getClass();
            } else {
                l2c.q("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.a;
        if (aVar != null) {
            aVar.f.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        if (this.a == null) {
            vy5.c().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        tub tubVarB = b(jobParameters);
        if (tubVarB == null) {
            vy5.c().a(e, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.b;
        if (map.containsKey(tubVarB)) {
            vy5 vy5VarC = vy5.c();
            tubVarB.toString();
            vy5VarC.getClass();
            return false;
        }
        vy5 vy5VarC2 = vy5.c();
        tubVarB.toString();
        vy5VarC2.getClass();
        map.put(tubVarB, jobParameters);
        rl7 rl7Var = new rl7((byte) 0, 23);
        if (jobParameters.getTriggeredContentUris() != null) {
            rl7Var.c = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            rl7Var.b = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            rl7Var.d = fi.c(jobParameters);
        }
        this.d.K(this.c.c(tubVarB), rl7Var);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.a == null) {
            vy5.c().getClass();
            return true;
        }
        tub tubVarB = b(jobParameters);
        if (tubVarB == null) {
            vy5.c().a(e, "WorkSpec id not found!");
            return false;
        }
        vy5 vy5VarC = vy5.c();
        tubVarB.toString();
        vy5VarC.getClass();
        this.b.remove(tubVarB);
        mu9 mu9Var = (mu9) this.c.a.remove(tubVarB);
        if (mu9Var != null) {
            int iM = Build.VERSION.SDK_INT >= 31 ? tl.m(jobParameters) : -512;
            py5 py5Var = this.d;
            py5Var.getClass();
            py5Var.L(mu9Var, iM);
        }
        w78 w78Var = this.a.f;
        String str = tubVarB.a;
        synchronized (w78Var.k) {
            zContains = w78Var.f4464i.contains(str);
        }
        return !zContains;
    }
}
