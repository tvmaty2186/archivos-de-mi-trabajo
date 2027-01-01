package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import defpackage.vb7;
import defpackage.x7c;
import defpackage.zu5;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeom implements zzenj {
    private final Context zza;
    private final zzcxv zzb;
    private View zzc;
    private zzbwp zzd;

    public zzeom(Context context, zzcxv zzcxvVar) {
        this.zza = context;
        this.zzb = zzcxvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
                String str = zzflqVar.zzU;
                String string = zzflqVar.zzv.toString();
                zzfmj zzfmjVar = zzfmbVar.zza.zza;
                zzbyfVar.zzq(str, string, zzfmjVar.zzd, new vb7(this.zza), new zzeol(this, zzengVar, null), (zzbwm) zzengVar.zzc, zzfmjVar.zzf);
                return;
            }
            String str2 = zzflqVar.zzU;
            String string2 = zzflqVar.zzv.toString();
            zzfmj zzfmjVar2 = zzfmbVar.zza.zza;
            zzbyfVar.zzi(str2, string2, zzfmjVar2.zzd, new vb7(this.zza), new zzeol(this, zzengVar, null), (zzbwm) zzengVar.zzc, zzfmjVar2.zzf);
        } catch (RemoteException e) {
            x7c.p(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, final zzflq zzflqVar, final zzeng zzengVar) throws zzfmq, zzeqs {
        final View view;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
            try {
                view = (View) vb7.G(this.zzd.zze());
                boolean zZzf = this.zzd.zzf();
                if (view == null) {
                    throw new zzfmq(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        view = (View) zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeoj
                            @Override // com.google.android.gms.internal.ads.zzhdo
                            public final /* synthetic */ zu5 zza(Object obj) {
                                return this.zza.zzc(view, zzflqVar, obj);
                            }
                        }, zzcgv.zzf).get();
                    } catch (InterruptedException | ExecutionException e) {
                        x7c.p(e);
                        return null;
                    }
                }
            } catch (RemoteException e2) {
                x7c.p(e2);
                return null;
            }
        } else {
            view = this.zzc;
        }
        zzcwr zzcwrVarZzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzcwx(view, null, new zzcyw() { // from class: com.google.android.gms.internal.ads.zzeok
            @Override // com.google.android.gms.internal.ads.zzcyw
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza() throws zzfmq {
                try {
                    return ((zzbyf) zzengVar.zzb).zzh();
                } catch (RemoteException e3) {
                    x7c.p(e3);
                    return null;
                }
            }
        }, (zzflr) zzflqVar.zzu.get(0)));
        zzcwrVarZzf.zzk().zza(view);
        ((zzeos) zzengVar.zzc).zzb(zzcwrVarZzf.zzg());
        return zzcwrVarZzf.zzi();
    }

    public final /* synthetic */ zu5 zzc(View view, zzflq zzflqVar, Object obj) {
        return zzheh.zza(zzcyk.zza(this.zza, view, zzflqVar));
    }

    public final /* synthetic */ void zzd(View view) {
        this.zzc = view;
    }

    public final /* synthetic */ void zze(zzbwp zzbwpVar) {
        this.zzd = zzbwpVar;
    }
}
