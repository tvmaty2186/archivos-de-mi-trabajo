package com.google.ads.interactivemedia.v3.internal;

import android.os.Build;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfa {
    private final zzafo zzb;
    private final int zzc;
    private zzafx zze;
    private final Map zza = new ConcurrentHashMap();
    private int zzd = 0;

    public zzfa(int i2) {
        this.zzc = i2;
        zzafo zzafoVarZza = zzafp.zza();
        zzafoVarZza.zzc(Build.MODEL);
        zzafoVarZza.zzb(Build.MANUFACTURER);
        zzafoVarZza.zza(Build.VERSION.RELEASE);
        this.zzb = zzafoVarZza;
        this.zze = zzafy.zzb();
    }

    public final zzafx zza() {
        return this.zze;
    }

    public final void zzb(zzafx zzafxVar) {
        this.zze = zzafxVar;
    }

    public final zzafx zzc(String str) {
        Map map = this.zza;
        if (!map.containsKey(str)) {
            int i2 = this.zzd;
            this.zzd = i2 + 1;
            map.put(str, new zzez(i2));
        }
        return ((zzez) map.get(str)).zza;
    }

    public final zzpl zzd(String str) {
        Map map = this.zza;
        if (!map.containsKey(str)) {
            return zzpl.zzf();
        }
        zzafx zzafxVar = ((zzez) map.get(str)).zza;
        int i2 = this.zzc;
        zzaft zzaftVarZza = zzafu.zza();
        zzaftVarZza.zzd(i2);
        zzaftVarZza.zzb(((zzez) map.get(str)).zzb);
        zzaftVarZza.zza(this.zzb);
        zzafxVar.zzam((zzafy) this.zze.zzal());
        zzaftVarZza.zzc(zzafxVar);
        return zzpl.zzg((zzafu) zzaftVarZza.zzal());
    }

    public final void zze() {
        this.zza.clear();
        this.zzd = 0;
    }

    public final void zzf(String str) {
        this.zza.remove(str);
    }
}
