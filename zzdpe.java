package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdpe implements zzdec, zzdlo {
    private final zzcfa zza;
    private final Context zzb;
    private final zzcfd zzc;

    @Nullable
    private final View zzd;
    private String zze;
    private final zzbiw.zza.EnumC0158zza zzf;
    private final zzflq zzg;

    public zzdpe(zzcfa zzcfaVar, Context context, zzcfd zzcfdVar, @Nullable View view, zzbiw.zza.EnumC0158zza enumC0158zza, zzflq zzflqVar) {
        this.zza = zzcfaVar;
        this.zzb = context;
        this.zzc = zzcfdVar;
        this.zzd = view;
        this.zzf = enumC0158zza;
        this.zzg = zzflqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzd(zzcct zzcctVar, String str, String str2) {
        zzcfd zzcfdVar = this.zzc;
        Context context = this.zzb;
        if (zzcfdVar.zzb(context) && this.zzg.zzaI) {
            try {
                zzcfdVar.zzp(context, zzcfdVar.zzk(context), this.zza.zzb(), zzcctVar.zza(), zzcctVar.zzb());
            } catch (RemoteException e) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Remote Exception to get reward item.", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdt() {
        if (this.zzg.zzaI) {
            this.zza.zza(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdu() {
        if (this.zzg.zzaI) {
            View view = this.zzd;
            if (view != null && this.zze != null) {
                this.zzc.zzh(view.getContext(), this.zze);
            }
            this.zza.zza(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdlo
    public final void zzh() {
        zzbiw.zza.EnumC0158zza enumC0158zza = this.zzf;
        if (enumC0158zza != zzbiw.zza.EnumC0158zza.APP_OPEN && this.zzg.zzaI) {
            String strZzg = this.zzc.zzg(this.zzb);
            this.zze = strZzg;
            this.zze = String.valueOf(strZzg).concat(enumC0158zza == zzbiw.zza.EnumC0158zza.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzdL() {
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzdec
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzdlo
    public final void zzg() {
    }
}
