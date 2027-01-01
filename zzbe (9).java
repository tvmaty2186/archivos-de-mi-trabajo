package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbe implements zzby {
    final /* synthetic */ zzbg zza;

    public zzbe(zzbg zzbgVar) {
        Objects.requireNonNull(zzbgVar);
        this.zza = zzbgVar;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        JavaScriptMessage.MsgType msgTypeZzb = javaScriptMessage.zzb();
        JavaScriptMsgData javaScriptMsgData = (JavaScriptMsgData) javaScriptMessage.zzc();
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
        JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
        int iOrdinal = msgTypeZzb.ordinal();
        if (iOrdinal == 30) {
            this.zza.zzs().zza(javaScriptMsgData);
            return;
        }
        if (iOrdinal == 31) {
            this.zza.zzt().zza(javaScriptMsgData);
            return;
        }
        if (iOrdinal == 42) {
            this.zza.zzt().zzb(javaScriptMsgData);
            return;
        }
        if (iOrdinal != 70) {
            if (iOrdinal != 71) {
                return;
            }
            this.zza.zzr().zze();
        } else {
            zzbg zzbgVar = this.zza;
            zzbgVar.zzr().zzc(javaScriptMsgData.resizeAndPositionVideo);
        }
    }
}
