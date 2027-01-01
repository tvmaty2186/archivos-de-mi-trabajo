package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzepb implements zzdoz {
    private final zzflq zza;
    private final zzbyf zzb;
    private final AdFormat zzc;

    @Nullable
    private zzdeu zzd = null;

    public zzepb(zzflq zzflqVar, zzbyf zzbyfVar, AdFormat adFormat) {
        this.zza = zzflqVar;
        this.zzb = zzbyfVar;
        this.zzc = adFormat;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, @Nullable zzdep zzdepVar) throws zzdoy {
        boolean zZzk;
        try {
            AdFormat adFormat = AdFormat.BANNER;
            int iOrdinal = this.zzc.ordinal();
            if (iOrdinal == 1) {
                zZzk = this.zzb.zzk(new vb7(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 5) {
                        zZzk = this.zzb.zzt(new vb7(context));
                    }
                    throw new zzdoy("Adapter failed to show.");
                }
                zZzk = this.zzb.zzm(new vb7(context));
            }
            if (zZzk) {
                zzdeu zzdeuVar = this.zzd;
                if (zzdeuVar == null) {
                    return;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcp)).booleanValue() || this.zza.zzY != 2) {
                    return;
                }
                zzdeuVar.zza();
                return;
            }
            throw new zzdoy("Adapter failed to show.");
        } catch (Throwable th) {
            throw new zzdoy(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    @Nullable
    public final zzflq zzb() {
        return this.zza;
    }

    public final void zzc(zzdeu zzdeuVar) {
        this.zzd = zzdeuVar;
    }
}
