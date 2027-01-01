package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbcl implements zzgbs {
    private final zzfzz zza;
    private final zzgan zzb;
    private final zzbcy zzc;
    private final zzbck zzd;
    private final zzbbu zze;
    private final zzbda zzf;
    private final zzbcs zzg;
    private final zzbcj zzh;

    public zzbcl(@NonNull zzfzz zzfzzVar, @NonNull zzgan zzganVar, @NonNull zzbcy zzbcyVar, @NonNull zzbck zzbckVar, @Nullable zzbbu zzbbuVar, @Nullable zzbda zzbdaVar, @Nullable zzbcs zzbcsVar, @Nullable zzbcj zzbcjVar) {
        this.zza = zzfzzVar;
        this.zzb = zzganVar;
        this.zzc = zzbcyVar;
        this.zzd = zzbckVar;
        this.zze = zzbbuVar;
        this.zzf = zzbdaVar;
        this.zzg = zzbcsVar;
        this.zzh = zzbcjVar;
    }

    private final Map zzf() {
        HashMap map = new HashMap();
        zzfzz zzfzzVar = this.zza;
        zzazk zzazkVarZzb = this.zzb.zzb();
        map.put("v", zzfzzVar.zza());
        map.put("gms", Boolean.valueOf(zzfzzVar.zzc()));
        map.put("gv", Long.valueOf(zzazkVarZzb.zzg()));
        map.put("int", zzazkVarZzb.zzd());
        map.put("attts", Long.valueOf(zzazkVarZzb.zzj().zzb()));
        map.put("att", zzazkVarZzb.zzj().zzg());
        map.put("attkid", zzazkVarZzb.zzj().zzd());
        map.put("up", Boolean.valueOf(this.zzd.zza()));
        map.put("t", new Throwable());
        zzbcs zzbcsVar = this.zzg;
        map.put("tcq", Long.valueOf(zzbcsVar.zze()));
        map.put("tpq", Long.valueOf(zzbcsVar.zzd()));
        map.put("tcv", Long.valueOf(zzbcsVar.zzf()));
        map.put("tpv", Long.valueOf(zzbcsVar.zzg()));
        map.put("tchv", Long.valueOf(zzbcsVar.zzi()));
        map.put("tphv", Long.valueOf(zzbcsVar.zzh()));
        map.put("tcc", Long.valueOf(zzbcsVar.zzj()));
        map.put("tpc", Long.valueOf(zzbcsVar.zzk()));
        zzbbu zzbbuVar = this.zze;
        if (zzbbuVar != null) {
            map.put("nt", Long.valueOf(zzbbuVar.zzc()));
        }
        zzbda zzbdaVar = this.zzf;
        map.put("vs", Long.valueOf(zzbdaVar.zzc()));
        map.put("vf", Long.valueOf(zzbdaVar.zzd()));
        return map;
    }

    public final void zza(View view) {
        this.zzc.zza(view);
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzb() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzc() {
        Map mapZzf = zzf();
        mapZzf.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST, this.zzh.zzb());
        return mapZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzd() {
        zzbcy zzbcyVar = this.zzc;
        Map mapZzf = zzf();
        mapZzf.put("lts", Long.valueOf(zzbcyVar.zzc()));
        return mapZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zze() {
        HashMap map = new HashMap();
        map.put("t", new Throwable());
        return map;
    }
}
