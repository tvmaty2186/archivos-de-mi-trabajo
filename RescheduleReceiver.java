package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.a;
import defpackage.vy5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = vy5.e("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        vy5 vy5VarC = vy5.c();
        Objects.toString(intent);
        vy5VarC.getClass();
        try {
            a aVarB = a.b(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            aVarB.getClass();
            synchronized (a.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = aVarB.f282i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    aVarB.f282i = pendingResultGoAsync;
                    if (aVarB.f281h) {
                        pendingResultGoAsync.finish();
                        aVarB.f282i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e) {
            vy5.c().b(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
