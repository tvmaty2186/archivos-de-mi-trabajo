package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxs implements zzdew {

    @Nullable
    private final zzcly zza;
    private final zzeaw zzb;
    private final zzflq zzc;

    public zzcxs(@Nullable zzcly zzclyVar, zzeaw zzeawVar, zzflq zzflqVar) {
        this.zza = zzclyVar;
        this.zzb = zzeawVar;
        this.zzc = zzflqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final void zzds() {
        zzcly zzclyVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoX)).booleanValue() || (zzclyVar = this.zza) == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzab.zza(zzclyVar.zzE()) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1";
        zzeav zzeavVarZza = this.zzb.zza();
        zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "hcp");
        zzeavVarZza.zzc("hcp", str);
        zzeavVarZza.zzb(this.zzc);
        zzeavVarZza.zzd();
    }
}
