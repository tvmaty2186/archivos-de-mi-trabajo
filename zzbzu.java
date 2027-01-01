package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbzu extends zzboq {
    private final NativeAd.OnNativeAdLoadedListener zza;

    public zzbzu(NativeAd.OnNativeAdLoadedListener onNativeAdLoadedListener) {
        this.zza = onNativeAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.ads.zzbor
    public final void zze(zzbox zzboxVar) {
        this.zza.onNativeAdLoaded(new zzbzp(zzboxVar));
    }
}
