package com.google.ads.interactivemedia.v3.internal;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzip implements zzop {
    private final zznh zza;
    private final zznt zzb;
    private final zzjc zzc;
    private final zzio zzd;
    private final zzhy zze;
    private final zzje zzf;
    private final zziw zzg;
    private final zzin zzh;

    public zzip(@NonNull zznh zznhVar, @NonNull zznt zzntVar, @NonNull zzjc zzjcVar, @NonNull zzio zzioVar, @Nullable zzhy zzhyVar, @Nullable zzje zzjeVar, @Nullable zziw zziwVar, @Nullable zzin zzinVar) {
        this.zza = zznhVar;
        this.zzb = zzntVar;
        this.zzc = zzjcVar;
        this.zzd = zzioVar;
        this.zze = zzhyVar;
        this.zzf = zzjeVar;
        this.zzg = zziwVar;
        this.zzh = zzinVar;
    }

    private final Map zze() {
        HashMap map = new HashMap();
        zznh zznhVar = this.zza;
        zzba zzbaVarZzb = this.zzb.zzb();
        map.put("v", zznhVar.zza());
        map.put("gms", Boolean.valueOf(zznhVar.zzc()));
        map.put("gv", Long.valueOf(zzbaVarZzb.zzc()));
        map.put("int", zzbaVarZzb.zzb());
        map.put("attts", Long.valueOf(zzbaVarZzb.zze().zzb()));
        map.put("att", zzbaVarZzb.zze().zzd());
        map.put("attkid", zzbaVarZzb.zze().zzc());
        map.put("up", Boolean.valueOf(this.zzd.zza()));
        map.put("t", new Throwable());
        zziw zziwVar = this.zzg;
        if (zziwVar != null) {
            map.put("tcq", Long.valueOf(zziwVar.zze()));
            map.put("tpq", Long.valueOf(zziwVar.zzd()));
            map.put("tcv", Long.valueOf(zziwVar.zzf()));
            map.put("tpv", Long.valueOf(zziwVar.zzg()));
            map.put("tchv", Long.valueOf(zziwVar.zzi()));
            map.put("tphv", Long.valueOf(zziwVar.zzh()));
            map.put("tcc", Long.valueOf(zziwVar.zzj()));
            map.put("tpc", Long.valueOf(zziwVar.zzk()));
            zzhy zzhyVar = this.zze;
            if (zzhyVar != null) {
                map.put("nt", Long.valueOf(zzhyVar.zzc()));
            }
            zzje zzjeVar = this.zzf;
            if (zzjeVar != null) {
                map.put("vs", Long.valueOf(zzjeVar.zzc()));
                map.put("vf", Long.valueOf(zzjeVar.zzd()));
            }
        }
        return map;
    }

    public final void zza(View view) {
        this.zzc.zza(view);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzop
    public final Map zzb() {
        return zze();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzop
    public final Map zzc() {
        zzin zzinVar = this.zzh;
        Map mapZze = zze();
        if (zzinVar != null) {
            mapZze.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST, zzinVar.zza());
        }
        return mapZze;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzop
    public final Map zzd() {
        zzjc zzjcVar = this.zzc;
        Map mapZze = zze();
        mapZze.put("lts", Long.valueOf(zzjcVar.zzc()));
        return mapZze;
    }
}
