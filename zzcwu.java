package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcwu implements zzipf {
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

    private zzcwu(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
        this.zzg = zzipoVar7;
        this.zzh = zzipoVar8;
        this.zzi = zzipoVar9;
        this.zzj = zzipoVar10;
    }

    public static zzcwu zzc(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6, zzipo zzipoVar7, zzipo zzipoVar8, zzipo zzipoVar9, zzipo zzipoVar10) {
        return new zzcwu(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6, zzipoVar7, zzipoVar8, zzipoVar9, zzipoVar10);
    }

    public static zzcwt zzd(zzcyx zzcyxVar, Context context, zzflr zzflrVar, View view, @Nullable zzcly zzclyVar, zzcyw zzcywVar, zzdro zzdroVar, zzdml zzdmlVar, zzioz zziozVar, Executor executor) {
        return new zzcwt(zzcyxVar, context, zzflrVar, view, zzclyVar, zzcywVar, zzdroVar, zzdmlVar, zziozVar, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcwt zzb() {
        return new zzcwt(((zzdbf) this.zza).zzb(), (Context) this.zzb.zzb(), ((zzcxa) this.zzc).zza(), ((zzcwz) this.zzd).zza(), ((zzcxo) this.zze).zza(), ((zzcxb) this.zzf).zza(), ((zzdpl) this.zzg).zza(), (zzdml) this.zzh.zzb(), zzipe.zzc(this.zzi), (Executor) this.zzj.zzb());
    }
}
