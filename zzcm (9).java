package com.google.ads.interactivemedia.v3.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcm extends BroadcastReceiver {
    final /* synthetic */ zzcn zza;

    public zzcm(zzcn zzcnVar) {
        Objects.requireNonNull(zzcnVar);
        this.zza = zzcnVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            zzcn zzcnVar = this.zza;
            zzcnVar.zzd(true, zzcnVar.zzf());
            zzcnVar.zze(true);
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            zzcn zzcnVar2 = this.zza;
            zzcnVar2.zzd(false, zzcnVar2.zzf());
            zzcnVar2.zze(false);
        }
    }
}
