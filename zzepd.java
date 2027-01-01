package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepd implements zzenj {
    private final Context zza;
    private final zzdor zzb;
    private final VersionInfoParcel zzc;
    private final Executor zzd;

    public zzepd(Context context, VersionInfoParcel versionInfoParcel, zzdor zzdorVar, Executor executor) {
        this.zza = context;
        this.zzc = versionInfoParcel;
        this.zzb = zzdorVar;
        this.zzd = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String string = zzflqVar.zzv.toString();
        String strZzm = com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs);
        zzfnhVar.zzh(this.zza, zzfmjVar.zzd, string, strZzm, (zzbwm) zzengVar.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdnl zzdnlVarZzd = this.zzb.zzd(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(new zzepc(this, zzengVar, zzflqVar), null));
        zzdnlVarZzd.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzd);
        ((zzeos) zzengVar.zzc).zzb(zzdnlVarZzd.zzf());
        return zzdnlVarZzd.zzh();
    }

    public final /* synthetic */ VersionInfoParcel zzc() {
        return this.zzc;
    }
}
