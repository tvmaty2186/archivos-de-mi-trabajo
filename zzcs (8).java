package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import com.google.ads.interactivemedia.v3.impl.data.NetworkRequestData;
import com.google.ads.interactivemedia.v3.impl.data.NetworkResponseData;
import com.google.ads.interactivemedia.v3.internal.zzmr;
import com.google.ads.interactivemedia.v3.internal.zzms;
import com.google.ads.interactivemedia.v3.internal.zzmy;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcs implements zzcr {
    private final zzmr zza;
    private final boolean zzb;

    public zzcs(Context context, boolean z) {
        this.zza = new zzmy(context);
        this.zzb = z;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcr
    public final NetworkResponseData zza(NetworkRequestData networkRequestData) {
        try {
            NetworkRequestData.RequestType requestType = networkRequestData.requestType();
            NetworkRequestData.RequestType requestType2 = NetworkRequestData.RequestType.GET;
            int i2 = requestType == requestType2 ? 0 : 1;
            String strUrl = networkRequestData.url();
            String strContent = networkRequestData.content();
            if (strUrl != null && (requestType == requestType2 || strContent != null)) {
                return NetworkResponseData.forResponse(networkRequestData.id(), (String) Tasks.await(this.zza.zzb(strUrl, i2, strContent, this.zzb), networkRequestData.connectionTimeoutMs() + networkRequestData.readTimeoutMs(), TimeUnit.MILLISECONDS));
            }
            return NetworkResponseData.forError(networkRequestData.id(), 100);
        } catch (InterruptedException | TimeoutException unused) {
            return NetworkResponseData.forError(networkRequestData.id(), 101);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof zzms) {
                return NetworkResponseData.forError(networkRequestData.id(), ((zzms) cause).zza());
            }
            return cause instanceof ApiException ? NetworkResponseData.forError(networkRequestData.id(), 102) : NetworkResponseData.forError(networkRequestData.id(), 100);
        }
    }
}
