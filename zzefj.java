package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzefj {
    zzcbe zza;
    zzcbe zzb;
    private final Context zzc;
    private final zzefg zzd;
    private final zzeaw zze;
    private final com.google.android.gms.ads.internal.util.zzg zzf;

    public zzefj(zzefg zzefgVar, zzeaw zzeawVar, Context context, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zzd = zzefgVar;
        this.zze = zzeawVar;
        this.zzc = context;
        this.zzf = zzgVar;
    }

    public final void zza() {
        try {
            if (this.zzf.zzP()) {
                return;
            }
            zzefg zzefgVar = this.zzd;
            zzefgVar.zza();
            zzefgVar.zzb(new zzefi(this));
        } catch (Exception e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgg)).booleanValue()) {
                if (this.zzb == null) {
                    this.zzb = zzcbc.zzc(this.zzc);
                }
                this.zzb.zzh(e, "InstallReferrerUnsampled.initializeAndReport");
            } else {
                if (this.zza == null) {
                    this.zza = zzcbc.zza(this.zzc);
                }
                this.zza.zzh(e, "InstallReferrer.initializeAndReport");
            }
        }
    }

    public final /* synthetic */ Context zzb() {
        return this.zzc;
    }

    public final /* synthetic */ zzefg zzc() {
        return this.zzd;
    }

    public final /* synthetic */ zzeaw zzd() {
        return this.zze;
    }

    public final /* synthetic */ com.google.android.gms.ads.internal.util.zzg zze() {
        return this.zzf;
    }
}
