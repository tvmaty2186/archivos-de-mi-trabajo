package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import defpackage.k5c;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeod implements zzend {
    private final zzcxv zza;
    private final Context zzb;
    private final zzdxt zzc;
    private final zzfmj zzd;
    private final Executor zze;
    private final zzgvq zzf;
    private final zzear zzg;

    public zzeod(zzcxv zzcxvVar, Context context, Executor executor, zzdxt zzdxtVar, zzfmj zzfmjVar, zzgvq zzgvqVar, zzear zzearVar) {
        this.zzb = context;
        this.zza = zzcxvVar;
        this.zze = executor;
        this.zzc = zzdxtVar;
        this.zzd = zzfmjVar;
        this.zzf = zzgvqVar;
        this.zzg = zzearVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar = zzflqVar.zzs;
        return (zzflvVar == null || zzflvVar.zza == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        return zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeoc
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzfmbVar, zzflqVar, obj);
            }
        }, this.zze);
    }

    public final /* synthetic */ zu5 zzc(zzfmb zzfmbVar, zzflq zzflqVar, Object obj) throws zzcmn {
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzg);
        }
        Context context = this.zzb;
        com.google.android.gms.ads.internal.client.zzr zzrVarZza = zzfmp.zza(context, zzflqVar.zzu);
        final zzcly zzclyVarZza = this.zzc.zza(zzrVarZza, zzflqVar, zzfmbVar.zzb.zzb);
        zzclyVarZza.zzaw(zzflqVar.zzW);
        View viewZza = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) ? zzcyk.zza(context, zzclyVarZza.zzE(), zzflqVar) : new zzdxw(context, zzclyVarZza.zzE(), (com.google.android.gms.ads.internal.util.zzat) this.zzf.apply(zzflqVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzg);
        }
        zzcxv zzcxvVar = this.zza;
        final zzcwr zzcwrVarZzf = zzcxvVar.zzf(new zzczo(zzfmbVar, zzflqVar, null), new zzcwx(viewZza, zzclyVarZza, new zzcyw() { // from class: com.google.android.gms.internal.ads.zzeny
            @Override // com.google.android.gms.internal.ads.zzcyw
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza() {
                return zzclyVarZza.zzh();
            }
        }, zzfmp.zzb(zzrVarZza)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), this.zzg);
        }
        zzdxs zzdxsVarZzj = zzcwrVarZzf.zzj();
        zzear zzearVar = this.zzg;
        zzdxsVarZzj.zzi(zzclyVarZza, false, null, zzearVar);
        zzdeu zzdeuVarZzd = zzcwrVarZzf.zzd();
        zzdew zzdewVar = new zzdew() { // from class: com.google.android.gms.internal.ads.zzenz
            @Override // com.google.android.gms.internal.ads.zzdew
            public final /* synthetic */ void zzds() {
                zzcly zzclyVar = zzclyVarZza;
                if (zzclyVar.zzP() != null) {
                    zzclyVar.zzP().zzq();
                }
            }
        };
        zzher zzherVar = zzcgv.zzh;
        zzdeuVarZzd.zzq(zzdewVar, zzherVar);
        zzflv zzflvVar = zzflqVar.zzs;
        String strZza = zzflvVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgA)).booleanValue() && zzcwrVarZzf.zzm().zza(true)) {
            strZza = zzcnq.zza(strZza, zzcnq.zzb(zzflqVar));
        }
        zzcwrVarZzf.zzj();
        zu5 zu5VarZzj = zzdxs.zzj(zzclyVarZza, zzflvVar.zzb, strZza, zzearVar, zzcxvVar.zze());
        if (zzflqVar.zzM) {
            zu5VarZzj.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzenx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzclyVarZza.zzav();
                }
            }, this.zze);
        }
        zu5VarZzj.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeoa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzd(zzclyVarZza);
            }
        }, this.zze);
        return zzheh.zzk(zu5VarZzj, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzeob
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj2) {
                return zzcwrVarZzf.zzi();
            }
        }, zzherVar);
    }

    public final /* synthetic */ void zzd(zzcly zzclyVar) {
        zzclyVar.zzJ();
        zzfmj zzfmjVar = this.zzd;
        zzcnf zzcnfVarZzh = zzclyVar.zzh();
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzfmjVar.zza;
        if (zzfwVar != null && zzcnfVarZzh != null) {
            zzcnfVarZzh.zzb(zzfwVar);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcc)).booleanValue() || zzclyVar.isAttachedToWindow()) {
            return;
        }
        zzclyVar.onPause();
        zzclyVar.zzaG(true);
    }
}
