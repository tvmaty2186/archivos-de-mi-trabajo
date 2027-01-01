package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgju implements zzipf {
    private final zzipo zza;

    private zzgju(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzgju zza(zzipo zzipoVar) {
        return new zzgju(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        DisplayMetrics displayMetrics = ((Context) this.zza.zzb()).getResources().getDisplayMetrics();
        zzipn.zzb(displayMetrics);
        return displayMetrics;
    }
}
