package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdyw implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzdyw(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
    }

    public static zzdyw zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        return new zzdyw(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context contextZza = ((zzcox) this.zza).zza();
        final String strZzb = ((zzegj) this.zzb).zzb();
        VersionInfoParcel versionInfoParcelZza = ((zzcpn) this.zzc).zza();
        final zzbiw.zza.EnumC0158zza enumC0158zza = (zzbiw.zza.EnumC0158zza) this.zzd.zzb();
        final String str = (String) this.zze.zzb();
        zzbiq zzbiqVar = new zzbiq(new zzbiv(contextZza));
        zzbiw.zzar.zza zzaVarZzs = zzbiw.zzar.zzs();
        zzaVarZzs.zzc(versionInfoParcelZza.buddyApkVersion);
        zzaVarZzs.zzg(versionInfoParcelZza.clientJarVersion);
        zzaVarZzs.zzk(true != versionInfoParcelZza.isClientJar ? 2 : 0);
        final zzbiw.zzar zzarVarZzbu = zzaVarZzs.zzbu();
        zzbiqVar.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzdyv
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzbiw.zza.zzb zzbVarZzcd = zzaVar.zzY().zzcd();
                zzbVarZzcd.zzc(enumC0158zza);
                zzaVar.zzaa(zzbVarZzcd);
                zzbiw.zzm.zza zzaVarZzcd = zzaVar.zzG().zzcd();
                zzaVarZzcd.zzd(strZzb);
                zzaVarZzcd.zzs(zzarVarZzbu);
                zzaVar.zzI(zzaVarZzcd);
                zzaVar.zzh(str);
            }
        });
        return zzbiqVar;
    }
}
