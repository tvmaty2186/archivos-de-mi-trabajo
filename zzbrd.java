package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbrd extends IHsdpServiceCallback.Stub {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbrg zzb;

    public zzbrd(zzbrg zzbrgVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzbrgVar);
        this.zzb = zzbrgVar;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback
    public final void onDismissed(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzb.zzg("hsdp_on_dismissed", this.zza, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback
    public final void onError(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzb.zzg("hsdp_on_error", this.zza, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback
    public final void onShown(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzb.zzg("hsdp_on_shown", this.zza, bundle);
        }
    }
}
