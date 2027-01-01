package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.vb7;
import defpackage.x7c;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepu implements zzenj {
    private final Context zza;
    private final zzdpn zzb;
    private zzbwv zzc;
    private final VersionInfoParcel zzd;

    public zzepu(Context context, zzdpn zzdpnVar, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = zzdpnVar;
        this.zzd = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            int i2 = this.zzd.clientJarVersion;
            int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcA)).intValue();
            String str = zzflqVar.zzU;
            if (i2 < iIntValue) {
                zzbyfVar.zzn(str, zzflqVar.zzv.toString(), zzfmbVar.zza.zza.zzd, new vb7(this.zza), new zzept(this, zzengVar, null), (zzbwm) zzengVar.zzc);
                return;
            }
            String string = zzflqVar.zzv.toString();
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            zzbyfVar.zzr(str, string, zzfmjVar.zzd, new vb7(this.zza), new zzept(this, zzengVar, null), (zzbwm) zzengVar.zzc, zzfmjVar.zzj);
        } catch (RemoteException e) {
            x7c.p(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        ArrayList arrayList = zzfmbVar.zza.zza.zzh;
        if (!arrayList.contains(Integer.toString(6))) {
            throw new zzeqs(2, "Unified must be used for RTB.");
        }
        zzdre zzdreVarZzaf = zzdre.zzaf(this.zzc);
        if (!arrayList.contains(Integer.toString(zzdreVarZzaf.zzx()))) {
            throw new zzeqs(1, "No corresponding native ad listener");
        }
        zzdrg zzdrgVarZze = this.zzb.zze(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdrp(zzdreVarZzaf), new zzdti(null, null, this.zzc));
        ((zzeos) zzengVar.zzc).zzb(zzdrgVarZze.zzg());
        return zzdrgVarZze.zzh();
    }

    public final /* synthetic */ void zzc(zzbwv zzbwvVar) {
        this.zzc = zzbwvVar;
    }
}
