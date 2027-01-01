package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.k5c;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeoz implements zzend {
    private final Context zza;
    private final zzdxt zzb;
    private final zzdor zzc;
    private final zzfmj zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbqv zzg;
    private final boolean zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkB)).booleanValue();
    private final zzemc zzi;
    private final zzear zzj;
    private final zzeaw zzk;

    public zzeoz(Context context, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar, Executor executor, zzdor zzdorVar, zzdxt zzdxtVar, zzbqv zzbqvVar, zzemc zzemcVar, zzear zzearVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzd = zzfmjVar;
        this.zzc = zzdorVar;
        this.zze = executor;
        this.zzf = versionInfoParcel;
        this.zzb = zzdxtVar;
        this.zzg = zzbqvVar;
        this.zzi = zzemcVar;
        this.zzj = zzearVar;
        this.zzk = zzeawVar;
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
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeow
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzflqVar, zzfmbVar, zzdxxVar, obj);
            }
        };
        Executor executor = this.zze;
        zu5 zu5VarZzj = zzheh.zzj(zu5VarZza, zzhdoVar, executor);
        zu5VarZzj.addListener(new Runnable(zzdxxVar) { // from class: com.google.android.gms.internal.ads.zzeoy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
            }
        }, executor);
        return zu5VarZzj;
    }

    public final /* synthetic */ zu5 zzc(final zzflq zzflqVar, zzfmb zzfmbVar, zzdxx zzdxxVar, Object obj) throws zzcmn {
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzj);
        }
        zzdxt zzdxtVar = this.zzb;
        zzfmj zzfmjVar = this.zzd;
        final zzcly zzclyVarZza = zzdxtVar.zza(zzfmjVar.zzf, zzflqVar, zzfmbVar.zzb.zzb);
        zzclyVarZza.zzaw(zzflqVar.zzW);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzj);
        }
        zzcha zzchaVar = new zzcha();
        zzdor zzdorVar = this.zzc;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, null);
        Context context = this.zza;
        VersionInfoParcel versionInfoParcel = this.zzf;
        boolean z = this.zzh;
        zzbqv zzbqvVar = this.zzg;
        final zzdnl zzdnlVarZzd = zzdorVar.zzd(zzczoVar, new zzdno(new zzeox(context, versionInfoParcel, zzchaVar, zzflqVar, zzclyVarZza, zzfmjVar, z, zzbqvVar, this.zzi, this.zzk), zzclyVarZza));
        zzchaVar.zzc(zzdnlVarZzd);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), this.zzj);
        }
        zzdnlVarZzd.zzd().zzq(new zzdew() { // from class: com.google.android.gms.internal.ads.zzeou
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
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzdnlVarZzd.zzl().zza(true)) {
            strZza = zzcnq.zza(strZza, zzcnq.zzb(zzflqVar));
        }
        zzdxs zzdxsVarZzk = zzdnlVarZzd.zzk();
        zzbqv zzbqvVar2 = true != z ? null : zzbqvVar;
        zzear zzearVar = this.zzj;
        zzdxsVarZzk.zzi(zzclyVarZza, true, zzbqvVar2, zzearVar);
        zzdnlVarZzd.zzk();
        return zzheh.zzk(zzdxs.zzj(zzclyVarZza, zzflvVar.zzb, strZza, zzearVar, zzdorVar.zzc()), new zzgvq(this) { // from class: com.google.android.gms.internal.ads.zzeov
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                zzcly zzclyVar = zzclyVarZza;
                if (zzflqVar.zzM) {
                    zzclyVar.zzav();
                }
                zzdnl zzdnlVar = zzdnlVarZzd;
                zzclyVar.zzJ();
                zzclyVar.onPause();
                return zzdnlVar.zzh();
            }
        }, this.zze);
    }
}
