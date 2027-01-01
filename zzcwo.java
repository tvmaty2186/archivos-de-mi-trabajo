package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcwo implements zzipf {
    private final zzcwn zza;

    private zzcwo(zzcwn zzcwnVar) {
        this.zza = zzcwnVar;
    }

    public static zzcwo zzc(zzcwn zzcwnVar) {
        return new zzcwo(zzcwnVar);
    }

    @Nullable
    public final ViewGroup zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zza();
    }
}
