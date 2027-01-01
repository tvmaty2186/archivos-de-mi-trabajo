package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzqx;
import java.util.Objects;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbb implements zzci {
    final /* synthetic */ zzbv zza;
    final /* synthetic */ zzbg zzb;

    public zzbb(zzbg zzbgVar, zzbv zzbvVar) {
        this.zza = zzbvVar;
        Objects.requireNonNull(zzbgVar);
        this.zzb = zzbgVar;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzci
    public final void zza() {
        zzfc.zzd("IMA WebView encountered an error.");
        this.zzb.zzo(new zzj(new AdError(AdError.AdErrorType.PLAY, AdError.AdErrorCode.WEB_VIEW_ERROR, "IMA WebView encountered an error."), new Object()));
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzci
    public final void zzb(String str) {
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.webViewNavigationDetected, JavaScriptMessage.MsgType.webViewNavigationDetected, Marker.ANY_MARKER, zzqx.zzb("url", str), null));
    }
}
