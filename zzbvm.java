package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbvm {
    static final com.google.android.gms.ads.internal.util.zzbc zza = new zzbvk();
    static final com.google.android.gms.ads.internal.util.zzbc zzb = new zzbvl();
    private final zzbuy zzc;

    public zzbvm(Context context, VersionInfoParcel versionInfoParcel, String str, zzfrw zzfrwVar) {
        this.zzc = new zzbuy(context, versionInfoParcel, str, zza, zzb, zzfrwVar);
    }

    public final zzbvc zza(String str, zzbvf zzbvfVar, zzbve zzbveVar) {
        return new zzbvq(this.zzc, str, zzbvfVar, zzbveVar);
    }

    public final zzbvv zzb() {
        return new zzbvv(this.zzc);
    }

    public final void zzc() {
        this.zzc.zzc();
    }
}
