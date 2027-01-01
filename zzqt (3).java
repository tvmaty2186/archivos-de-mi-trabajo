package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzqt extends BroadcastReceiver {
    final /* synthetic */ zzqv zza;

    public /* synthetic */ zzqt(zzqv zzqvVar, byte[] bArr) {
        Objects.requireNonNull(zzqvVar);
        this.zza = zzqvVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (isInitialStickyBroadcast()) {
            return;
        }
        zzqv zzqvVar = this.zza;
        zzqvVar.zzh(zzqp.zzb(context, intent, zzqvVar.zzl(), zzqvVar.zzj(), zzqvVar.zzg()));
    }
}
