package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.bidmachine.iab.vast.activity.VastView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sza extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (tza.class) {
            tza.e = "android.intent.action.SCREEN_ON".equals(intent.getAction());
        }
        WeakHashMap weakHashMap = tza.a;
        synchronized (weakHashMap) {
            try {
                for (d0b d0bVar : weakHashMap.values()) {
                    WeakHashMap weakHashMap2 = tza.a;
                    VastView vastView = d0bVar.a;
                    int i2 = VastView.i0;
                    vastView.M();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
