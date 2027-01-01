package com.unity3d.coherence;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends BroadcastReceiver {
    public final /* synthetic */ Coherence a;

    public a(Coherence coherence) {
        this.a = coherence;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.batteryIntent = intent;
    }
}
