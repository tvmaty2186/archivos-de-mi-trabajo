package defpackage;

import android.app.AlarmManager;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.internal.measurement.zzcy;
import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rgc extends ugc {
    public final AlarmManager e;
    public pgc f;
    public Integer g;

    public rgc(b bVar) {
        super(bVar);
        this.e = (AlarmManager) ((oec) this.b).a.getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    @Override // defpackage.ugc
    public final boolean O() {
        oec oecVar = (oec) this.b;
        AlarmManager alarmManager = this.e;
        if (alarmManager != null) {
            Context context = oecVar.a;
            alarmManager.cancel(zzcy.zza(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzcy.zza));
        }
        JobScheduler jobScheduler = (JobScheduler) oecVar.a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(Q());
        }
        return false;
    }

    public final void P() {
        oec oecVar = (oec) this.b;
        M();
        zzj().o.a("Unscheduling upload");
        AlarmManager alarmManager = this.e;
        if (alarmManager != null) {
            Context context = oecVar.a;
            alarmManager.cancel(zzcy.zza(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzcy.zza));
        }
        R().a();
        JobScheduler jobScheduler = (JobScheduler) oecVar.a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(Q());
        }
    }

    public final int Q() {
        if (this.g == null) {
            this.g = Integer.valueOf(("measurement" + ((oec) this.b).a.getPackageName()).hashCode());
        }
        return this.g.intValue();
    }

    public final ibc R() {
        if (this.f == null) {
            this.f = new pgc(this, this.c.l, 1);
        }
        return this.f;
    }
}
