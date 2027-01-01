package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;
import com.google.ads.interactivemedia.v3.impl.data.NetworkRequestData;
import com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzts;
import com.google.ads.interactivemedia.v3.internal.zzub;
import com.google.ads.interactivemedia.v3.internal.zzuh;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzct implements zzby {
    private final zzcr zza;
    private final zzbz zzb;
    private final zzub zzc;

    public zzct(Context context, zzpl zzplVar, boolean z, zzbz zzbzVar, ExecutorService executorService) {
        zzcr zzcsVar = ((Boolean) zzplVar.zzc(Boolean.FALSE)).booleanValue() ? new zzcs(context, z) : new zzcp(null);
        this.zzc = zzuh.zzb(executorService);
        this.zza = zzcsVar;
        this.zzb = zzbzVar;
    }

    public final /* synthetic */ NetworkResponseData zza(NetworkRequestData networkRequestData) {
        return this.zza.zza(networkRequestData);
    }

    public final /* synthetic */ zzbz zzb() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        JavaScriptMsgData javaScriptMsgData = (JavaScriptMsgData) javaScriptMessage.zzc();
        JavaScriptMessage.MsgType msgTypeZzb = javaScriptMessage.zzb();
        String strZzd = javaScriptMessage.zzd();
        final NetworkRequestData networkRequestData = javaScriptMsgData.networkRequest;
        JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
        if (msgTypeZzb.ordinal() != 38) {
            zzfc.zza("Unexpected network request of type".concat(String.valueOf(msgTypeZzb)));
        } else {
            zzub zzubVar = this.zzc;
            zzts.zzi(zzubVar.submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.impl.zzcq
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zza(networkRequestData);
                }
            }), new zzco(this, strZzd), zzubVar);
        }
    }
}
