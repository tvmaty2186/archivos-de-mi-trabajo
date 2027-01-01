package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzeoo implements zzdoz {
    final /* synthetic */ zzcha zza;
    final /* synthetic */ zzflq zzb;
    final /* synthetic */ zzeoq zzc;

    public zzeoo(zzeoq zzeoqVar, zzcha zzchaVar, zzflq zzflqVar) {
        this.zza = zzchaVar;
        this.zzb = zzflqVar;
        Objects.requireNonNull(zzeoqVar);
        this.zzc = zzeoqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    public final void zza(boolean z, Context context, @Nullable zzdep zzdepVar) {
        try {
            com.google.android.gms.ads.internal.zzt.zzb();
            com.google.android.gms.ads.internal.overlay.zzn.zza(context, (AdOverlayInfoParcel) this.zza.get(), true, this.zzc.zzd());
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdoz
    @Nullable
    public final zzflq zzb() {
        return this.zzb;
    }
}
