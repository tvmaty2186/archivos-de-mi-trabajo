package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import defpackage.ij6;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdvv implements zzbqs {

    @Nullable
    private final zzboh zza;
    private final zzdwi zzb;
    private final zzioz zzc;

    public zzdvv(zzdro zzdroVar, zzdre zzdreVar, zzdwi zzdwiVar, zzioz zziozVar) {
        this.zza = zzdroVar.zzg(zzdreVar.zzS());
        this.zzb = zzdwiVar;
        this.zzc = zziozVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("asset");
        try {
            this.zza.zze((zzbnx) this.zzc.zzb(), str);
        } catch (RemoteException e) {
            String strQ = ij6.q(new StringBuilder(String.valueOf(str).length() + 40), "Failed to call onCustomClick for asset ", str, ".");
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strQ, e);
        }
    }

    public final void zzb() {
        if (this.zza == null) {
            return;
        }
        this.zzb.zzd("/nativeAdCustomClick", this);
    }
}
