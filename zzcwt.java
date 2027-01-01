package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import defpackage.vb7;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcwt extends zzcwq {
    private final Context zzc;
    private final View zzd;

    @Nullable
    private final zzcly zze;
    private final zzflr zzf;
    private final zzcyw zzg;
    private final zzdro zzh;
    private final zzdml zzi;
    private final zzioz zzj;
    private final Executor zzk;
    private com.google.android.gms.ads.internal.client.zzr zzl;

    public zzcwt(zzcyx zzcyxVar, Context context, zzflr zzflrVar, View view, @Nullable zzcly zzclyVar, zzcyw zzcywVar, zzdro zzdroVar, zzdml zzdmlVar, zzioz zziozVar, Executor executor) {
        super(zzcyxVar);
        this.zzc = context;
        this.zzd = view;
        this.zze = zzclyVar;
        this.zzf = zzflrVar;
        this.zzg = zzcywVar;
        this.zzh = zzdroVar;
        this.zzi = zzdmlVar;
        this.zzj = zziozVar;
        this.zzk = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final View zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final void zzb(ViewGroup viewGroup, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        zzcly zzclyVar;
        if (viewGroup == null || (zzclyVar = this.zze) == null) {
            return;
        }
        zzclyVar.zzaf(zzcoj.zza(zzrVar));
        viewGroup.setMinimumHeight(zzrVar.zzc);
        viewGroup.setMinimumWidth(zzrVar.zzf);
        this.zzl = zzrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzea zzc() {
        try {
            return this.zzg.zza();
        } catch (zzfmq unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final zzflr zze() {
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.zzl;
        if (zzrVar != null) {
            return zzfmp.zzb(zzrVar);
        }
        zzflq zzflqVar = this.zzb;
        if (zzflqVar.zzac) {
            for (String str : zzflqVar.zza) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            View view = this.zzd;
            return new zzflr(view.getWidth(), view.getHeight(), false);
        }
        return (zzflr) zzflqVar.zzr.get(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final zzflr zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final int zzg() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && this.zzb.zzag) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjn)).booleanValue()) {
                return 0;
            }
        }
        return this.zza.zzb.zzb.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final int zzh() {
        return this.zza.zzb.zzb.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final void zzi() {
        this.zzi.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final void zzj() {
        this.zzk.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcws
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzk();
            }
        });
        super.zzj();
    }

    public final void zzk() {
        zzboo zzbooVarZzd = this.zzh.zzd();
        if (zzbooVarZzd == null) {
            return;
        }
        try {
            zzbooVarZzd.zze((com.google.android.gms.ads.internal.client.zzbu) this.zzj.zzb(), new vb7(this.zzc));
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("RemoteException when notifyAdLoad is called", e);
        }
    }
}
