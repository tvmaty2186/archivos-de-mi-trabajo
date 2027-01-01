package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdcz extends IHsdpPrewarmServiceCallback.Stub {
    final /* synthetic */ String zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzdda zzc;

    public zzdcz(zzdda zzddaVar, String str, long j) {
        this.zza = str;
        this.zzb = j;
        Objects.requireNonNull(zzddaVar);
        this.zzc = zzddaVar;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback
    public final void onError(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzc.zzd(this.zza, this.zzb, MBridgeConstans.ENDCARD_URL_TYPE_PL, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback
    public final void onPrewarmCompleted(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzc.zzd(this.zza, this.zzb, "1", bundle);
        }
    }
}
