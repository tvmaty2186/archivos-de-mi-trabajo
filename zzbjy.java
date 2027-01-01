package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zzbjy {
    public static boolean zza(@Nullable zzbkg zzbkgVar, @Nullable zzbkd zzbkdVar, String... strArr) {
        if (zzbkdVar == null) {
            return false;
        }
        zzbkgVar.zzb(zzbkdVar, com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime(), strArr);
        return true;
    }
}
