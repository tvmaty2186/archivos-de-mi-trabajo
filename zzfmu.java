package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfmu {
    public static zzbqs zza(final zzelr zzelrVar, final zzftx zzftxVar, final zzcuo zzcuoVar, final zzdmj zzdmjVar) {
        return new zzbqs() { // from class: com.google.android.gms.internal.ads.zzfmt
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzcly zzclyVar = (zzcly) obj;
                zzbqr.zzc(map, zzdmjVar);
                String str = (String) map.get("u");
                if (str == null) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from click GMSG.");
                } else {
                    zzelr zzelrVar2 = zzelrVar;
                    zzftx zzftxVar2 = zzftxVar;
                    zzheh.zzs(zzbqr.zza(zzclyVar, str), new zzfmr(zzclyVar, zzcuoVar, zzftxVar2, zzelrVar2), zzcgv.zza);
                }
            }
        };
    }

    public static zzbqs zzb(final zzelr zzelrVar, final zzftx zzftxVar) {
        return new zzbqs() { // from class: com.google.android.gms.internal.ads.zzfms
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzclp zzclpVar = (zzclp) obj;
                String str = (String) map.get("u");
                if (str == null) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from httpTrack GMSG.");
                    return;
                }
                zzflq zzflqVarZzC = zzclpVar.zzC();
                if (zzflqVarZzC != null && !zzflqVarZzC.zzai) {
                    zzftxVar.zzb(str, zzflqVarZzC.zzax, null, null);
                    return;
                }
                zzflt zzfltVarZzaC = ((zzcng) zzclpVar).zzaC();
                if (zzfltVarZzaC != null) {
                    zzelrVar.zze(new zzelt(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis(), zzfltVarZzaC.zzb, str, 2));
                } else {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
                }
            }
        };
    }
}
