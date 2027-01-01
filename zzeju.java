package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeju implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;

    private zzeju(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar4;
        this.zzc = zzipoVar5;
        this.zzd = zzipoVar6;
        this.zze = zzipoVar8;
        this.zzf = zzipoVar9;
    }

    public static zzeju zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9) {
        return new zzeju(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzejt(((zzcox) this.zza).zza(), zzfpl.zzc(), zzcpx.zza(), ((zzcpj) this.zzb).zzb(), ((zzekc) this.zzc).zzb(), (ArrayDeque) this.zzd.zzb(), zzcpu.zza(), (zzfrw) this.zze.zzb(), (zzcol) this.zzf.zzb());
    }
}
