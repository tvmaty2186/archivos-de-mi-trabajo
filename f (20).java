package io.adjoe.core.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f extends BroadcastReceiver {
    public final /* synthetic */ AdjoeActivity a;

    public f(AdjoeActivity adjoeActivity) {
        this.a = adjoeActivity;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.runOnUiThread(new e(this, intent.getIntExtra("total", 0), intent.getIntExtra("progress", 0), context));
    }
}
