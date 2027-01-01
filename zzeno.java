package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.k5c;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeno implements zzend {
    private final zzcwe zza;
    private final zzdxt zzb;
    private final zzfmj zzc;
    private final Executor zzd;
    private final VersionInfoParcel zze;
    private final zzbqv zzf;
    private final boolean zzg = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkB)).booleanValue();
    private final zzemc zzh;
    private final zzear zzi;
    private final zzeaw zzj;

    public zzeno(zzcwe zzcweVar, Context context, Executor executor, zzdxt zzdxtVar, zzfmj zzfmjVar, VersionInfoParcel versionInfoParcel, zzbqv zzbqvVar, zzemc zzemcVar, zzear zzearVar, zzeaw zzeawVar) {
        this.zza = zzcweVar;
        this.zzd = executor;
        this.zzb = zzdxtVar;
        this.zzc = zzfmjVar;
        this.zze = versionInfoParcel;
        this.zzf = zzbqvVar;
        this.zzh = zzemcVar;
        this.zzi = zzearVar;
        this.zzj = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar = zzflqVar.zzs;
        return (zzflvVar == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        final zzdxx zzdxxVar = new zzdxx();
        zu5 zu5VarZza = zzheh.zza(null);
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzenm
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzflqVar, zzfmbVar, zzdxxVar, obj);
            }
        };
        Executor executor = this.zzd;
        zu5 zu5VarZzj = zzheh.zzj(zu5VarZza, zzhdoVar, executor);
        zu5VarZzj.addListener(new Runnable(zzdxxVar) { // from class: com.google.android.gms.internal.ads.zzenn
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        }, executor);
        return zu5VarZzj;
    }

    public final /* synthetic */ zu5 zzc(final zzflq zzflqVar, zzfmb zzfmbVar, zzdxx zzdxxVar, Object obj) throws zzcmn {
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzi);
        }
        zzdxt zzdxtVar = this.zzb;
        zzfmj zzfmjVar = this.zzc;
        final zzcly zzclyVarZza = zzdxtVar.zza(zzfmjVar.zzf, zzflqVar, zzfmbVar.zzb.zzb);
        zzclyVarZza.zzaw(zzflqVar.zzW);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzi);
        }
        zzcha zzchaVar = new zzcha();
        zzcwe zzcweVar = this.zza;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, null);
        VersionInfoParcel versionInfoParcel = this.zze;
        boolean z = this.zzg;
        zzbqv zzbqvVar = this.zzf;
        final zzcwb zzcwbVarZzf = zzcweVar.zzf(zzczoVar, new zzdno(new zzenq(versionInfoParcel, zzchaVar, zzflqVar, zzclyVarZza, zzfmjVar, z, zzbqvVar, this.zzh, this.zzj), zzclyVarZza), new zzcwc(zzflqVar.zzaa));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), this.zzi);
        }
        zzdxs zzdxsVarZzi = zzcwbVarZzf.zzi();
        zzbqv zzbqvVar2 = true == z ? zzbqvVar : null;
        zzear zzearVar = this.zzi;
        zzdxsVarZzi.zzi(zzclyVarZza, false, zzbqvVar2, zzearVar);
        zzchaVar.zzc(zzcwbVarZzf);
        zzcwbVarZzf.zzd().zzq(new zzdew() { // from class: com.google.android.gms.internal.ads.zzenk
            @Override // com.google.android.gms.internal.ads.zzdew
            public final /* synthetic */ void zzds() {
                zzcly zzclyVar = zzclyVarZza;
                if (zzclyVar.zzP() != null) {
                    zzclyVar.zzP().zzq();
                }
            }
        }, zzcgv.zzh);
        zzflv zzflvVar = zzflqVar.zzs;
        String strZza = zzflvVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzcwbVarZzf.zzk().zza(true)) {
            strZza = zzcnq.zza(strZza, zzcnq.zzb(zzflqVar));
        }
        zzcwbVarZzf.zzi();
        return zzheh.zzk(zzdxs.zzj(zzclyVarZza, zzflvVar.zzb, strZza, zzearVar, zzcweVar.zzd()), new zzgvq(this) { // from class: com.google.android.gms.internal.ads.zzenl
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                zzcly zzclyVar = zzclyVarZza;
                if (zzflqVar.zzM) {
                    zzclyVar.zzav();
                }
                zzcwb zzcwbVar = zzcwbVarZzf;
                zzclyVar.zzJ();
                zzclyVar.onPause();
                return zzcwbVar.zzh();
            }
        }, this.zzd);
    }
}
