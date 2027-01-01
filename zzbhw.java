package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbhw implements BaseGmsClient.BaseConnectionCallbacks {
    final /* synthetic */ zzbhy zza;

    public zzbhw(zzbhy zzbhyVar) {
        Objects.requireNonNull(zzbhyVar);
        this.zza = zzbhyVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(@Nullable Bundle bundle) {
        zzbhy zzbhyVar = this.zza;
        synchronized (zzbhyVar.zzh()) {
            try {
                if (zzbhyVar.zzi() != null) {
                    zzbhyVar.zzk(zzbhyVar.zzi().zzv());
                }
            } catch (DeadObjectException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to obtain a cache service instance.", e);
                this.zza.zzg();
            }
            this.zza.zzh().notifyAll();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i2) {
        zzbhy zzbhyVar = this.zza;
        synchronized (zzbhyVar.zzh()) {
            zzbhyVar.zzk(null);
            zzbhyVar.zzh().notifyAll();
        }
    }
}
