package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeiv implements zzehh {
    final /* synthetic */ zzeiy zza;

    public zzeiv(zzeiy zzeiyVar) {
        Objects.requireNonNull(zzeiyVar);
        this.zza = zzeiyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzehh
    public final void zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqf)).booleanValue()) {
            zzeav zzeavVarZza = this.zza.zzd().zza();
            zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "ptard");
            zzeavVarZza.zzc("ptard", "r");
            zzeavVarZza.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzehh
    public final void zzb(RemoteException remoteException) {
        this.zza.zzc();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqg)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(remoteException, "Preconnect Remote");
        }
    }
}
