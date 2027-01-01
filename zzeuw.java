package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeuw implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;
    private final zzipo zzg;
    private final zzipo zzh;
    private final zzipo zzi;

    private zzeuw(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9) {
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

    public static zzeuw zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9) {
        return new zzeuw(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeuv((Context) this.zza.zzb(), (com.google.android.gms.ads.internal.client.zzr) this.zzb.zzb(), (String) this.zzc.zzb(), (zzfjt) this.zzd.zzb(), (zzeun) this.zze.zzb(), (zzfku) this.zzf.zzb(), ((zzcpn) this.zzg).zza(), (zzbbo) this.zzh.zzb(), (zzeaw) this.zzi.zzb());
    }
}
