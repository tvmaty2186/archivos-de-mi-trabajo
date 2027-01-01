package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzv implements zzci {
    final /* synthetic */ zzan zza;

    public zzv(zzan zzanVar) {
        Objects.requireNonNull(zzanVar);
        this.zza = zzanVar;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzci
    public final void zza() {
        zzpl zzplVarZzg = zzpl.zzg(new zzj(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.WEB_VIEW_ERROR, "IMA WebView encountered an error."), new Object()));
        zzan zzanVar = this.zza;
        zzanVar.zzu(zzplVarZzg);
        zzanVar.zzn().zzd((AdErrorEvent) zzanVar.zzt().zzb());
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzci
    public final void zzb(String str) {
    }
}
