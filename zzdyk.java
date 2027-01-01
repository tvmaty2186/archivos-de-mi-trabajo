package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdyk {
    private final Map zza = new HashMap();

    public final synchronized void zza(String str, zzfnh zzfnhVar) {
        zzbyu zzbyuVarZzB;
        if (this.zza.containsKey(str)) {
            return;
        }
        zzbyu zzbyuVarZzC = null;
        if (zzfnhVar == null) {
            zzbyuVarZzB = null;
        } else {
            try {
                zzbyuVarZzB = zzfnhVar.zzB();
            } catch (zzfmq unused) {
                zzbyuVarZzB = null;
            }
        }
        if (zzfnhVar != null) {
            try {
                zzbyuVarZzC = zzfnhVar.zzC();
            } catch (zzfmq unused2) {
            }
        }
        boolean z = true;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkZ)).booleanValue()) {
            if (zzfnhVar == null) {
                z = false;
            } else {
                try {
                    zzfnhVar.zzn();
                } catch (zzfmq unused3) {
                    z = false;
                }
            }
        }
        this.zza.put(str, new zzdyj(str, zzbyuVarZzB, zzbyuVarZzC, z));
    }

    public final synchronized void zzb(String str, zzbyf zzbyfVar) {
        if (this.zza.containsKey(str)) {
            return;
        }
        try {
            this.zza.put(str, new zzdyj(str, zzbyfVar.zzf(), zzbyfVar.zzg(), true));
        } catch (Throwable unused) {
        }
    }

    public final synchronized zzdyj zzc(String str) {
        return (zzdyj) this.zza.get(str);
    }

    public final String zzd(String str) {
        zzbyu zzbyuVar;
        zzdyj zzdyjVarZzc = zzc(str);
        return (zzdyjVarZzc == null || (zzbyuVar = zzdyjVarZzc.zzb) == null) ? "" : zzbyuVar.toString();
    }
}
