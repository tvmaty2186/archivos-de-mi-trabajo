package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdpg implements zzczb {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzipu zzd;
    private final zzdro zze;

    public zzdpg(Map map, Map map2, Map map3, zzipu zzipuVar, zzdro zzdroVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzipuVar;
        this.zze = zzdroVar;
    }

    @Override // com.google.android.gms.internal.ads.zzczb
    @Nullable
    public final zzend zza(int i2, String str) {
        zzend zzendVarZza;
        zzend zzendVar = (zzend) this.zza.get(str);
        if (zzendVar != null) {
            return zzendVar;
        }
        if (i2 != 1) {
            if (i2 != 4) {
                return null;
            }
            zzepj zzepjVar = (zzepj) this.zzc.get(str);
            if (zzepjVar != null) {
                return zzczg.zza(zzepjVar);
            }
            zzendVarZza = (zzend) this.zzb.get(str);
            if (zzendVarZza == null) {
                return null;
            }
        } else if (this.zze.zzd() == null || (zzendVarZza = ((zzczb) this.zzd.zzb()).zza(i2, str)) == null) {
            return null;
        }
        return zzczg.zzb(zzendVarZza);
    }
}
