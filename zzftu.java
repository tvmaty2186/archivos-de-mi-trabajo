package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzftu implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;
    private final zzipo zzg;
    private final zzipo zzh;
    private final zzipo zzi;

    private zzftu(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
        this.zzg = zzipoVar7;
        this.zzh = zzipoVar8;
        this.zzi = zzipoVar9;
    }

    public static zzftu zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9) {
        return new zzftu(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzftt((zzeqo) this.zza.zzb(), ((zzcpn) this.zzb).zza(), ((zzddr) this.zzc).zzb(), (String) this.zzd.zzb(), ((zzcox) this.zze).zza(), ((zzdds) this.zzf).zza(), (zzfmd) this.zzg.zzb(), (Clock) this.zzh.zzb(), (zzbbo) this.zzi.zzb());
    }
}
