package com.google.ads.interactivemedia.v3.internal;

import android.view.View;
import com.google.ads.interactivemedia.v3.impl.JavaScriptMessage;
import com.google.ads.interactivemedia.v3.impl.data.GestureSignalData;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfx implements com.google.ads.interactivemedia.v3.impl.zzby {
    private final com.google.ads.interactivemedia.v3.impl.zzbz zza;
    private final zzga zzb;
    private final View zzc;
    private final zzdx zzd;

    public zzfx(com.google.ads.interactivemedia.v3.impl.zzbz zzbzVar, zzga zzgaVar, View view, zzdx zzdxVar) {
        this.zza = zzbzVar;
        this.zzb = zzgaVar;
        this.zzc = view;
        this.zzd = zzdxVar;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        JavaScriptMsgData javaScriptMsgData = (JavaScriptMsgData) javaScriptMessage.zzc();
        String strZzd = javaScriptMessage.zzd();
        String strZze = javaScriptMessage.zze();
        JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
        int iOrdinal = javaScriptMessage.zzb().ordinal();
        if (iOrdinal == 17) {
            String strZzc = this.zzb.zzc(javaScriptMsgData.clickString, this.zzc, this.zzd);
            GestureSignalData.Builder builder = GestureSignalData.builder();
            builder.gestureSignal(strZzc);
            this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.gestureSignal, JavaScriptMessage.MsgType.clickSignalResponse, strZzd, builder.build(), strZze));
            return;
        }
        if (iOrdinal != 92) {
            return;
        }
        String strZzd2 = this.zzb.zzd(this.zzc);
        GestureSignalData.Builder builder2 = GestureSignalData.builder();
        builder2.gestureSignal(strZzd2);
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.gestureSignal, JavaScriptMessage.MsgType.viewSignalResponse, strZzd, builder2.build(), strZze));
    }
}
