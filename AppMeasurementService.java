package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.b;
import defpackage.ara;
import defpackage.lgc;
import defpackage.odc;
import defpackage.oec;
import defpackage.pec;
import defpackage.qza;
import defpackage.y7a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMeasurementService extends Service implements lgc {
    public qza a;

    @Override // defpackage.lgc
    public final void a(Intent intent) {
        SparseArray sparseArray = WakefulBroadcastReceiver.a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = WakefulBroadcastReceiver.a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lgc
    public final void b(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final qza c() {
        if (this.a == null) {
            this.a = new qza((Service) this);
        }
        return this.a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        qza qzaVarC = c();
        if (intent == null) {
            qzaVarC.c().g.a("onBind called with null intent");
            return null;
        }
        qzaVarC.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new pec(b.d((Service) qzaVarC.a));
        }
        qzaVarC.c().j.b("onBind received unknown action", action);
        return null;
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

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        qza qzaVarC = c();
        Service service = (Service) qzaVarC.a;
        odc odcVar = oec.a(service, null, null).f3800i;
        oec.e(odcVar);
        if (intent == null) {
            odcVar.j.a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        odcVar.o.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i3), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        ara araVar = new ara();
        araVar.c = qzaVarC;
        araVar.b = i3;
        araVar.d = odcVar;
        araVar.e = intent;
        b bVarD = b.d(service);
        bVarD.zzl().R(new y7a(25, bVarD, araVar));
        return 2;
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
        return stopSelfResult(i2);
    }
}
