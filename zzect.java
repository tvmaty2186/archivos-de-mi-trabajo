package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzect extends zzcdo {
    final /* synthetic */ zzecu zza;

    public zzect(zzecu zzecuVar) {
        Objects.requireNonNull(zzecuVar);
        this.zza = zzecuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zze() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzm(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzf() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzo(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzg(zzcdj zzcdjVar) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzp(zzecuVar.zzd(), zzcdjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzh(int i2) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzn(zzecuVar.zzd(), i2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzi(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzn(zzecuVar.zzd(), zzeVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzj() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzq(zzecuVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzcdp
    public final void zzk() throws RemoteException {
        zzecu zzecuVar = this.zza;
        zzecuVar.zze().zzr(zzecuVar.zzd());
    }
}
