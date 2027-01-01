package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import defpackage.zu5;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgjc implements zzgim {
    private final ExecutorService zza;
    private final zzioz zzb;
    private final zzioz zzc;
    private final zzgrp zzd;
    private final zzioz zze;
    private final zzipu zzf;
    private final zzgfx zzg;

    public zzgjc(ExecutorService executorService, zzioz zziozVar, zzioz zziozVar2, zzgrp zzgrpVar, zzioz zziozVar3, zzipu zzipuVar, zzgfx zzgfxVar) {
        this.zza = executorService;
        this.zzb = zziozVar;
        this.zzc = zziozVar2;
        this.zzd = zzgrpVar;
        this.zze = zziozVar3;
        this.zzf = zzipuVar;
        this.zzg = zzgfxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final String zza() {
        return "1.960507516";
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zzb() {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjb
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.zza.zzh();
                return null;
            }
        }, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zzc(Context context) {
        zzgjs zzgjsVarZzh = ((zzgjs) this.zzf.zzb()).zzh(context);
        zzgjsVarZzh.zzd(this.zzd.zzb());
        zzgjsVarZzh.zzc(zzazk.zzl());
        zzgjsVarZzh.zzb(zzggx.QUERY);
        return zzgjsVarZzh.zza().zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zzd(Context context, String str, View view, Activity activity) {
        zzgjs zzgjsVarZzh = ((zzgjs) this.zzf.zzb()).zzh(context);
        zzgjsVarZzh.zzg(view);
        zzgjsVarZzh.zzf(activity);
        zzgjsVarZzh.zze(true != this.zzg.zzh() ? "" : null);
        zzgjsVarZzh.zzd(this.zzd.zzc(context, view));
        zzgjsVarZzh.zzc(zzazk.zzl());
        zzgjsVarZzh.zzb(zzggx.VIEW);
        return zzgjsVarZzh.zza().zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final zu5 zze(Context context, String str, View view, Activity activity) {
        zzioz zziozVar = this.zze;
        Map mapZzd = this.zzd.zzd();
        ((zzgji) zziozVar.zzb()).zzb(mapZzd);
        zzgjs zzgjsVarZzh = ((zzgjs) this.zzf.zzb()).zzh(context);
        zzgjsVarZzh.zzg(view);
        zzgjsVarZzh.zzf(null);
        zzgjsVarZzh.zze(str);
        zzgjsVarZzh.zzd(mapZzd);
        zzgjsVarZzh.zzb(zzggx.CLICK);
        zzgjsVarZzh.zzc(zzazk.zzl());
        return zzgjsVarZzh.zza().zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final void zzf(InputEvent inputEvent) {
        ((zzgji) this.zze.zzb()).zza(inputEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final int zzg() {
        return 2;
    }

    public final /* synthetic */ Void zzh() {
        ((zzgjv) this.zzc.zzb()).zza();
        ((zzgko) this.zzb.zzb()).zza();
        return null;
    }
}
