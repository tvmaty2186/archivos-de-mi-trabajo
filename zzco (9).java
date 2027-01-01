package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zztp;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzco implements zztp {
    final /* synthetic */ String zza;
    final /* synthetic */ zzct zzb;

    public zzco(zzct zzctVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzctVar);
        this.zzb = zzctVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztp
    public final void zza(Throwable th) {
        zzfc.zzc("Failure to make Native-layer network request", th);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztp
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zzb().zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.nativeXhr, JavaScriptMessage.MsgType.nativeResponse, this.zza, (NetworkResponseData) obj, null));
    }
}
