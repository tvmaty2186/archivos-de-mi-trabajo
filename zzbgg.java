package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbgg extends com.google.android.gms.ads.internal.client.zzck {
    private final AppEventListener zza;

    public zzbgg(AppEventListener appEventListener) {
        this.zza = appEventListener;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcl
    public final void zza(String str, String str2) {
        this.zza.onAppEvent(str, str2);
    }

    public final AppEventListener zzb() {
        return this.zza;
    }
}
