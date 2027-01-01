package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzcfe {
    static zzcfe zzi;

    public static synchronized zzcfe zzb(Context context) {
        try {
            zzcfe zzcfeVar = zzi;
            if (zzcfeVar != null) {
                return zzcfeVar;
            }
            Context applicationContext = context.getApplicationContext();
            zzbjr.zza(applicationContext);
            com.google.android.gms.ads.internal.util.zzg zzgVarZzp = com.google.android.gms.ads.internal.zzt.zzh().zzp();
            zzgVarZzp.zza(applicationContext);
            zzcey zzceyVar = new zzcey(null);
            zzceyVar.zza(applicationContext);
            zzceyVar.zzb(com.google.android.gms.ads.internal.zzt.zzk());
            zzceyVar.zzc(zzgVarZzp);
            zzceyVar.zzd(com.google.android.gms.ads.internal.zzt.zzD());
            zzcfe zzcfeVarZze = zzceyVar.zze();
            zzi = zzcfeVarZze;
            ((zzces) ((zzcez) zzcfeVarZze).zzc.zzb()).zza();
            final zzcfj zzcfjVar = (zzcfj) ((zzcez) zzi).zzh.zzb();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbm)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.zzc();
                final Map mapZzx = com.google.android.gms.ads.internal.util.zzs.zzx((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbn));
                Iterator it = mapZzx.keySet().iterator();
                while (it.hasNext()) {
                    zzcfjVar.zzb((String) it.next());
                }
                zzcfjVar.zza(new zzcfh() { // from class: com.google.android.gms.internal.ads.zzcfi
                    @Override // com.google.android.gms.internal.ads.zzcfh
                    public final /* synthetic */ void zza(SharedPreferences sharedPreferences, String str, String str2) {
                        zzcfjVar.zzc(mapZzx, sharedPreferences, str, str2);
                    }
                });
            }
            return zzi;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract zzcew zza();
}
