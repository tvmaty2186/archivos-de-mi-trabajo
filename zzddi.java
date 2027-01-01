package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzddi implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;
    private final zzipo zzg;
    private final zzipo zzh;
    private final zzipo zzi;
    private final zzipo zzj;
    private final zzipo zzk;

    private zzddi(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar6;
        this.zzf = zzipoVar7;
        this.zzg = zzipoVar8;
        this.zzh = zzipoVar9;
        this.zzi = zzipoVar10;
        this.zzj = zzipoVar11;
        this.zzk = zzipoVar12;
    }

    public static zzddi zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10, zzipo zzipoVar11, zzipo zzipoVar12) {
        return new zzddi(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9, zzipoVar10, zzipoVar11, zzipoVar12);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzddh zzb() {
        return new zzddh((zzfqv) this.zza.zzb(), ((zzcpn) this.zzb).zza(), (ApplicationInfo) this.zzc.zzb(), ((zzegj) this.zzd).zzb(), zzezc.zzc(), (PackageInfo) this.zze.zzb(), zzipe.zzc(this.zzf), ((zzcor) this.zzg).zzb(), (String) this.zzh.zzb(), ((zzfdz) this.zzi).zzb(), ((zzddt) this.zzj).zza(), (zzdjv) this.zzk.zzb());
    }
}
