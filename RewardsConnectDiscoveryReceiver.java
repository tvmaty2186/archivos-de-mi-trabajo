package io.adjoe.sdk.connect.bridge;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import io.adjoe.core.net.jd;
import io.adjoe.core.net.kd;
import io.adjoe.core.net.z3;
import io.adjoe.utils.TimeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/adjoe/sdk/connect/bridge/RewardsConnectDiscoveryReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RewardsConnectDiscoveryReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (Intrinsics.b(intent.getAction(), "io.adjoe.sdk.connect.bridge.DISCOVER")) {
            String stringExtra = intent.getStringExtra("NONCE");
            Bundle resultExtras = getResultExtras(true);
            resultExtras.putString("NONCE", stringExtra);
            String stringExtra2 = intent.getStringExtra("PACKAGE_NAME");
            if (stringExtra2 == null) {
                resultExtras.putString("ERROR", "NO_PACKAGE_NAME_EXTRA");
                return;
            }
            jd jdVar = (jd) ((kd) z3.F.getValue());
            jdVar.getClass();
            ApplicationClickInfo applicationClickInfo = (ApplicationClickInfo) jdVar.c.get(stringExtra2);
            if (applicationClickInfo == null || TimeKt.now().minus(applicationClickInfo.a).compareTo(jd.d) > 0) {
                applicationClickInfo = null;
            }
            resultExtras.putBoolean("C", applicationClickInfo != null);
            if (applicationClickInfo != null) {
                resultExtras.putLong("CTM", applicationClickInfo.a.toMillis());
            }
            setResultCode(-1);
        }
    }
}
