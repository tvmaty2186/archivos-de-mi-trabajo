package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.zu5;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdwi {
    private final com.google.android.gms.ads.internal.zza zzb;
    private final Context zzc;
    private final zzeaw zzd;
    private final Executor zze;
    private final zzbbo zzf;
    private final VersionInfoParcel zzg;
    private final zzelr zzi;
    private final zzftx zzj;
    private final zzemc zzk;
    private final zzfmn zzl;
    private final zzdct zzm;
    private zu5 zzn;
    private final zzdvw zza = new zzdvw();
    private final zzbrl zzh = new zzbrl();

    public zzdwi(zzdwg zzdwgVar) {
        this.zzc = zzdwgVar.zzb();
        this.zze = zzdwgVar.zze();
        this.zzf = zzdwgVar.zzf();
        this.zzg = zzdwgVar.zzg();
        this.zzb = zzdwgVar.zza();
        this.zzi = zzdwgVar.zzd();
        this.zzj = zzdwgVar.zzh();
        this.zzd = zzdwgVar.zzc();
        this.zzk = zzdwgVar.zzi();
        this.zzl = zzdwgVar.zzj();
        this.zzm = zzdwgVar.zzk();
    }

    public final synchronized void zza() {
        String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeT);
        zzbbo zzbboVar = this.zzf;
        com.google.android.gms.ads.internal.zza zzaVar = this.zzb;
        zzemc zzemcVar = this.zzk;
        zu5 zu5VarZzk = zzheh.zzk(zzcmo.zzb(this.zzc, this.zzg, str, zzbboVar, zzaVar, zzemcVar, this.zzl, this.zzd), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzdwf
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzcly zzclyVar = (zzcly) obj;
                this.zza.zzi(zzclyVar);
                return zzclyVar;
            }
        }, this.zze);
        this.zzn = zu5VarZzk;
        zzcgy.zza(zu5VarZzk, "NativeJavascriptExecutor.initializeEngine", zzcgv.zzh);
    }

    public final synchronized void zzb() {
        zu5 zu5Var = this.zzn;
        if (zu5Var == null) {
            return;
        }
        zzheh.zzs(zu5Var, new zzdvx(this), this.zze);
        this.zzn = null;
    }

    public final synchronized zu5 zzc(final String str, final JSONObject jSONObject) {
        zu5 zu5Var = this.zzn;
        if (zu5Var == null) {
            return zzheh.zza(null);
        }
        return zzheh.zzj(zu5Var, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdwe
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzj(str, jSONObject, (zzcly) obj);
            }
        }, this.zze);
    }

    public final synchronized void zzd(String str, zzbqs zzbqsVar) {
        zu5 zu5Var = this.zzn;
        if (zu5Var == null) {
            return;
        }
        zzheh.zzs(zu5Var, new zzdvy(this, str, zzbqsVar), this.zze);
    }

    public final synchronized void zze(String str, zzbqs zzbqsVar) {
        zu5 zu5Var = this.zzn;
        if (zu5Var == null) {
            return;
        }
        zzheh.zzs(zu5Var, new zzdvz(this, str, zzbqsVar), this.zze);
    }

    public final synchronized void zzf(String str, Map map) {
        zu5 zu5Var = this.zzn;
        if (zu5Var == null) {
            return;
        }
        zzheh.zzs(zu5Var, new zzdwa(this, "sendMessageToNativeJs", map), this.zze);
    }

    public final synchronized void zzg(zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar) {
        zu5 zu5Var = this.zzn;
        if (zu5Var == null) {
            return;
        }
        zzheh.zzs(zu5Var, new zzdwb(this, zzflqVar, zzfltVar, zzcuoVar), this.zze);
    }

    public final void zzh(WeakReference weakReference, String str, zzbqs zzbqsVar) {
        zzd(str, new zzdwh(this, weakReference, str, zzbqsVar, null));
    }

    public final /* synthetic */ zzcly zzi(zzcly zzclyVar) {
        zzclyVar.zzab("/result", this.zzh);
        zzcnx zzcnxVarZzP = zzclyVar.zzP();
        com.google.android.gms.ads.internal.zzb zzbVar = new com.google.android.gms.ads.internal.zzb(this.zzc, null, null);
        zzdct zzdctVar = this.zzm;
        zzelr zzelrVar = this.zzi;
        zzftx zzftxVar = this.zzj;
        zzeaw zzeawVar = this.zzd;
        zzdvw zzdvwVar = this.zza;
        zzcnxVarZzP.zzab(null, zzdvwVar, zzdvwVar, zzdvwVar, zzdvwVar, false, null, zzbVar, null, null, zzelrVar, zzftxVar, zzeawVar, null, null, null, null, null, null, null, null, null, zzdctVar);
        return zzclyVar;
    }

    public final /* synthetic */ zu5 zzj(String str, JSONObject jSONObject, zzcly zzclyVar) {
        return this.zzh.zzc(zzclyVar, str, jSONObject);
    }

    public final /* synthetic */ zzdvw zzk() {
        return this.zza;
    }

    public final /* synthetic */ zzeaw zzl() {
        return this.zzd;
    }

    public final /* synthetic */ zzelr zzm() {
        return this.zzi;
    }

    public final /* synthetic */ zzftx zzn() {
        return this.zzj;
    }
}
