package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzed;
import com.google.android.gms.measurement.internal.b;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ky0;
import defpackage.lgc;
import defpackage.odc;
import defpackage.oec;
import defpackage.qza;
import defpackage.vbc;
import defpackage.y7a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements lgc {
    public qza a;

    @Override // defpackage.lgc
    public final void b(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final qza c() {
        if (this.a == null) {
            this.a = new qza((Service) this);
        }
        return this.a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        odc odcVar = oec.a((Service) c().a, null, null).f3800i;
        oec.e(odcVar);
        odcVar.o.a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        odc odcVar = oec.a((Service) c().a, null, null).f3800i;
        oec.e(odcVar);
        odcVar.o.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        qza qzaVarC = c();
        if (intent == null) {
            qzaVarC.c().g.a("onRebind called with null intent");
            return;
        }
        qzaVarC.getClass();
        qzaVarC.c().o.b("onRebind called. action", intent.getAction());
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        qza qzaVarC = c();
        Service service = (Service) qzaVarC.a;
        String string = jobParameters.getExtras().getString(HandleInvocationsFromAdViewer.KEY_ACTION);
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) Preconditions.checkNotNull(string);
            b bVarD = b.d(service);
            odc odcVarZzj = bVarD.zzj();
            odcVarZzj.o.b("Local AppMeasurementJobService called. action", str);
            ky0 ky0Var = new ky0(28);
            ky0Var.b = qzaVarC;
            ky0Var.c = odcVarZzj;
            ky0Var.d = jobParameters;
            bVarD.zzl().R(new y7a(25, bVarD, ky0Var));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        zzed zzedVarZza = zzed.zza(service);
        if (!((Boolean) vbc.N0.a(null)).booleanValue()) {
            return true;
        }
        y7a y7aVar = new y7a(24);
        y7aVar.b = qzaVarC;
        y7aVar.c = jobParameters;
        zzedVarZza.zza(y7aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        qza qzaVarC = c();
        if (intent == null) {
            qzaVarC.c().g.a("onUnbind called with null intent");
            return true;
        }
        qzaVarC.getClass();
        qzaVarC.c().o.b("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    @Override // defpackage.lgc
    public final boolean zza(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lgc
    public final void a(Intent intent) {
    }
}
