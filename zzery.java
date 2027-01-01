package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzery implements zzenf {
    private final zzetc zza;
    private final zzdyn zzb;

    public zzery(zzetc zzetcVar, zzdyn zzdynVar) {
        this.zza = zzetcVar;
        this.zzb = zzdynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenf
    @Nullable
    public final zzeng zza(String str, JSONObject jSONObject) throws zzfmq {
        zzbyf zzbyfVarZzb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcx)).booleanValue()) {
            try {
                zzbyfVarZzb = this.zzb.zzb(str);
            } catch (RemoteException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Coundn't create RTB adapter: ", e);
                zzbyfVarZzb = null;
            }
        } else {
            zzbyfVarZzb = this.zza.zzb(str);
        }
        if (zzbyfVarZzb == null) {
            return null;
        }
        return new zzeng(zzbyfVarZzb, new zzeos(), str);
    }
}
