package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.background.systemjob.SystemJobService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s5a {
    public final ComponentName a;
    public final ta1 b;
    public final boolean c;

    static {
        vy5.e("SystemJobInfoConverter");
    }

    public s5a(Context context, b4a b4aVar, boolean z) {
        this.b = b4aVar;
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JobInfo a(evb evbVar, int i2) {
        int i3;
        String strH;
        oo1 oo1Var = evbVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", evbVar.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", evbVar.c());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", evbVar.j());
        JobInfo.Builder extras = new JobInfo.Builder(i2, this.a).setRequiresCharging(oo1Var.i()).setRequiresDeviceIdle(oo1Var.j()).setExtras(persistableBundle);
        NetworkRequest networkRequestD = oo1Var.d();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 28 || networkRequestD == null) {
            NetworkType networkTypeF = oo1Var.f();
            if (i4 < 30 || networkTypeF != NetworkType.TEMPORARILY_UNMETERED) {
                int i5 = r5a.a[networkTypeF.ordinal()];
                if (i5 != 1) {
                    i3 = 2;
                    if (i5 == 2) {
                        i3 = 1;
                    } else if (i5 != 3) {
                        i3 = 4;
                        if (i5 == 4) {
                            i3 = 3;
                        } else if (i5 != 5 || i4 < 26) {
                            vy5 vy5VarC = vy5.c();
                            networkTypeF.toString();
                            vy5VarC.getClass();
                            i3 = 1;
                        }
                    }
                } else {
                    i3 = 0;
                }
                extras.setRequiredNetworkType(i3);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            fi.h(extras, networkRequestD);
        }
        if (!oo1Var.j()) {
            extras.setBackoffCriteria(evbVar.m, evbVar.l == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jA = evbVar.a();
        ((b4a) this.b).getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (i4 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!evbVar.q && this.c) {
            extras.setImportantWhileForeground(true);
        }
        if (oo1Var.g()) {
            for (no1 no1Var : oo1Var.c()) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(no1Var.a(), no1Var.b() ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(oo1Var.b());
            extras.setTriggerContentMaxDelay(oo1Var.a());
        }
        extras.setPersisted(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            extras.setRequiresBatteryNotLow(oo1Var.h());
            extras.setRequiresStorageNotLow(oo1Var.k());
        }
        Object[] objArr = evbVar.k > 0;
        boolean z = jMax > 0;
        if (i6 >= 31 && evbVar.q && objArr == false && !z) {
            extras.setExpedited(true);
        }
        if (i6 >= 35 && (strH = evbVar.h()) != null) {
            extras.setTraceTag(strH);
        }
        return extras.build();
    }
}
