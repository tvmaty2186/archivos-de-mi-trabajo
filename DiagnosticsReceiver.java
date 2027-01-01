package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.a;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.hf7;
import defpackage.if7;
import defpackage.vy5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = vy5.e("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        vy5.c().getClass();
        try {
            context.getClass();
            a aVarB = a.b(context);
            aVarB.getClass();
            aVarB.a((if7) new hf7(DiagnosticsWorker.class).c());
        } catch (IllegalStateException e) {
            vy5.c().b(a, "WorkManager is not initialized", e);
        }
    }
}
