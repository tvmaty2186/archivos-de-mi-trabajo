package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeoe implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;
    private final zzipo zzg;

    private zzeoe(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
        this.zzg = zzipoVar7;
    }

    public static zzeoe zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7) {
        return new zzeoe(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeod zzb() {
        return new zzeod((zzcxv) this.zza.zzb(), (Context) this.zzb.zzb(), (Executor) this.zzc.zzb(), (zzdxt) this.zzd.zzb(), ((zzddt) this.zze).zza(), (zzgvq) this.zzf.zzb(), (zzear) this.zzg.zzb());
    }
}
