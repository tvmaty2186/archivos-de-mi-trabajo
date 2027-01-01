package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.internal.zztp;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzx implements zztp {
    final /* synthetic */ StreamRequest zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzan zzc;

    public zzx(zzan zzanVar, StreamRequest streamRequest, String str) {
        this.zza = streamRequest;
        this.zzb = str;
        Objects.requireNonNull(zzanVar);
        this.zzc = zzanVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztp
    public final void zza(Throwable th) {
        this.zzc.zzn().zzd(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Error initializing the SDK")));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztp
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzan zzanVar = this.zzc;
        BaseDisplayContainer baseDisplayContainerZzr = zzanVar.zzr();
        zzanVar.zzd(this.zza, this.zzb, (StreamDisplayContainer) baseDisplayContainerZzr, (zzak) obj);
    }
}
