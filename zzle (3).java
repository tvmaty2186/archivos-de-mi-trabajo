package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzle<K, V> {
    public static <K, V> int zza(zzlh<K, V> zzlhVar, K k, V v) {
        return zzjw.zza(zzlhVar.zza, 1, k) + zzjw.zza(zzlhVar.zzc, 2, v);
    }

    public static <K, V> void zza(zzjn zzjnVar, zzlh<K, V> zzlhVar, K k, V v) throws IOException {
        zzjw.zza(zzjnVar, zzlhVar.zza, 1, k);
        zzjw.zza(zzjnVar, zzlhVar.zzc, 2, v);
    }
}
