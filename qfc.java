package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.PersistableBundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgf;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qfc extends ucc {
    public JobScheduler d;

    @Override // defpackage.ucc
    public final boolean M() {
        return true;
    }

    public final void P(long j) {
        oec oecVar = (oec) this.b;
        N();
        I();
        JobScheduler jobScheduler = this.d;
        if (jobScheduler != null) {
            if (jobScheduler.getPendingJob(("measurement-client" + oecVar.a.getPackageName()).hashCode()) != null) {
                zzj().o.a("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
        }
        zzgf.zzo.zza zzaVarQ = Q();
        if (zzaVarQ != zzgf.zzo.zza.CLIENT_UPLOAD_ELIGIBLE) {
            zzj().o.b("[sgtm] Not eligible for Scion upload", zzaVarQ.name());
            return;
        }
        zzj().o.b("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j));
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(HandleInvocationsFromAdViewer.KEY_ACTION, "com.google.android.gms.measurement.SCION_UPLOAD");
        String packageName = oecVar.a.getPackageName();
        StringBuilder sb = new StringBuilder("measurement-client");
        sb.append(packageName);
        zzj().o.b("[sgtm] Scion upload job scheduled with result", ((JobScheduler) Preconditions.checkNotNull(this.d)).schedule(new JobInfo.Builder(sb.toString().hashCode(), new ComponentName(oecVar.a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j << 1).setExtras(persistableBundle).build()) == 1 ? "SUCCESS" : "FAILURE");
    }

    public final zzgf.zzo.zza Q() {
        ServiceInfo serviceInfo;
        N();
        I();
        oec oecVar = (oec) this.b;
        fac facVar = oecVar.g;
        fac facVar2 = oecVar.g;
        if (!facVar.R(null, vbc.L0)) {
            return zzgf.zzo.zza.CLIENT_FLAG_OFF;
        }
        if (this.d == null) {
            return zzgf.zzo.zza.MISSING_JOB_SCHEDULER;
        }
        Boolean boolQ = facVar2.Q("google_analytics_sgtm_upload_enabled");
        if (!(boolQ == null ? false : boolQ.booleanValue())) {
            return zzgf.zzo.zza.NOT_ENABLED_IN_MANIFEST;
        }
        if (!facVar2.R(null, vbc.N0)) {
            return zzgf.zzo.zza.SDK_TOO_OLD;
        }
        Context context = oecVar.a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) != null && serviceInfo.enabled) {
                return !oecVar.n().X() ? zzgf.zzo.zza.NON_PLAY_MODE : zzgf.zzo.zza.CLIENT_UPLOAD_ELIGIBLE;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return zzgf.zzo.zza.MEASUREMENT_SERVICE_NOT_ENABLED;
    }
}
