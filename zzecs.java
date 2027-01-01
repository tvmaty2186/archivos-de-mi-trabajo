package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzecs extends zzcds {
    final /* synthetic */ zzecu zza;

    public zzecs(zzecu zzecuVar) {
        Objects.requireNonNull(zzecuVar);
        this.zza = zzecuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zze() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzk(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzf(int i2) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzl(zzecuVar.zzd(), i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzl(zzecuVar.zzd(), zzeVar.zza);
    }
}
