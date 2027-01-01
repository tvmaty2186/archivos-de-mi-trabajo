package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzdw {
    private final zzmr zza;
    private final zzet zzb;

    public zzdw(Context context, zzet zzetVar) {
        this.zza = new zzmy(context);
        this.zzb = zzetVar;
    }

    public final String zza(@Nullable com.google.ads.interactivemedia.v3.impl.zzbr zzbrVar, String str, zzpl zzplVar) {
        if (!zzplVar.zza() || ((Integer) zzplVar.zzb()).intValue() <= 0) {
            zzfc.zza("AdsIdentityTokenLoader: invalid parameter for gksTimeoutMs");
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Bundle bundle = new Bundle();
            if (zzbrVar != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("x-afma-token-requester-type", zzbrVar.toString());
                bundle.putBundle("extra_headers", bundle2);
            }
            return (String) Tasks.await(this.zza.zza(bundle), ((Integer) zzplVar.zzb()).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e = e;
            zzet zzetVar = this.zzb;
            zzetVar.zzh(InstrumentationData.Component.ADS_IDENTITY_TOKEN_LOADER, InstrumentationData.Method.GET_ADSIDENTITY_TOKEN, e);
            zzetVar.zzc(str).zzn(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            return "";
        } catch (ExecutionException e2) {
            e = e2;
            zzet zzetVar2 = this.zzb;
            zzetVar2.zzh(InstrumentationData.Component.ADS_IDENTITY_TOKEN_LOADER, InstrumentationData.Method.GET_ADSIDENTITY_TOKEN, e);
            zzetVar2.zzc(str).zzn(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            return "";
        } catch (TimeoutException e3) {
            e = e3;
            zzet zzetVar3 = this.zzb;
            zzetVar3.zzh(InstrumentationData.Component.ADS_IDENTITY_TOKEN_LOADER, InstrumentationData.Method.GET_ADSIDENTITY_TOKEN, e);
            zzetVar3.zzc(str).zzn(zzet.zzd(jCurrentTimeMillis, System.currentTimeMillis()));
            return "";
        }
    }
}
